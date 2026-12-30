package steve6472.nebula;

import steve6472.flare.ShaderSPIRVUtils;
import steve6472.flare.pipeline.builder.PipelineBuilder;
import steve6472.flare.pipeline.builder.PipelineConstructor;
import steve6472.flare.struct.def.Vertex;
import steve6472.flare.struct.type.StructVertex;

import static org.lwjgl.vulkan.VK10.*;
import static steve6472.flare.struct.Struct.builder;
import static steve6472.flare.struct.def.MemberType.*;

/**
 * Created by steve6472
 * Date: 12/30/2026
 * Project: Nebula <br>
 *
 */
public interface NebulaPipelines
{
    StructVertex NEBUA_UI_FORMAT = builder()
        .addMember(VEC_3F)  // position
        .addMember(INT)  // tint
        .addMember(VEC_3F)  // data
        .build(StructVertex::new);

    PipelineConstructor NEBULA_UI = (device, extent, renderPass, setLayouts) -> PipelineBuilder
        .create(device)
        .shaders()
            .addShader(ShaderSPIRVUtils.ShaderKind.VERTEX_SHADER, "nebula/shaders/ui_texture.vert", VK_SHADER_STAGE_VERTEX_BIT)
            .addShader(ShaderSPIRVUtils.ShaderKind.FRAGMENT_SHADER, "nebula/shaders/ui_texture.frag", VK_SHADER_STAGE_FRAGMENT_BIT)
            .done()
        .vertexInputInfo(NEBUA_UI_FORMAT)
        .inputAssembly(VK_PRIMITIVE_TOPOLOGY_TRIANGLE_LIST, false)
        .viewport()
            .viewportBounds(0.0f, extent.height(), extent.width(), -extent.height())
            .viewportDepths(0.0f, 1.0f)
            .scissorOffset(0, 0)
            .scissorExtent(extent)
            .done()
        .rasterization()
            .flags(false, false, false)
            .lineWidth(1.0f)
            .polygonInfo(VK_POLYGON_MODE_FILL, VK_CULL_MODE_BACK_BIT, VK_FRONT_FACE_COUNTER_CLOCKWISE)
            .done()
        .multisampling()
            .sampleShading(false)
            .rasterizationSamples(VK_SAMPLE_COUNT_1_BIT)
            .done()
        .depthStencil()
            .depthEnableFlags(false, false)
            .depthCompareOp(VK_COMPARE_OP_LESS_OR_EQUAL)
            .bounds(0.0f, 1.0f, false)
            .stencilTestEnable(false)
            .done()
        .colorBlend(true, VK_LOGIC_OP_COPY, 0f, 0f, 0f, 0f)
            .attachment(VK_COLOR_COMPONENT_R_BIT | VK_COLOR_COMPONENT_G_BIT | VK_COLOR_COMPONENT_B_BIT | VK_COLOR_COMPONENT_A_BIT, true)
            .done()
        .pushConstants()
            .done()
        .dynamicStates(VK_DYNAMIC_STATE_SCISSOR)
        .build(renderPass, setLayouts);
}
