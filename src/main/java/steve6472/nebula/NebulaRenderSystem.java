package steve6472.nebula;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VkRect2D;
import steve6472.core.log.Log;
import steve6472.core.registry.Key;
import steve6472.flare.Camera;
import steve6472.flare.FlareConstants;
import steve6472.flare.MasterRenderer;
import steve6472.flare.core.FrameInfo;
import steve6472.flare.registry.BuiltInFlareRegistries;
import steve6472.flare.render.common.CommonBuilder;
import steve6472.flare.render.common.CommonRenderSystem;
import steve6472.flare.render.common.FlightFrame;
import steve6472.flare.struct.Struct;
import steve6472.flare.struct.def.SBO;
import steve6472.flare.struct.def.UBO;
import steve6472.flare.ui.textures.SpriteEntry;

import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import static org.lwjgl.vulkan.VK10.*;

/**
 * Created by steve6472
 * Date: 12/23/2026
 * Project: Nebula <br>
 *
 */
public class NebulaRenderSystem extends CommonRenderSystem
{
    private static final Logger LOGGER = Log.getLogger(NebulaRenderSystem.class);

    private static final int SPRITE_ENTRIES_INDEX = 1;
    private static final int VERTEX_BUFFER_INDEX = 2;
    private final List<Struct> structList = new ArrayList<>(512);

    public NebulaRenderSystem(MasterRenderer masterRenderer)
    {
        super(masterRenderer,
            NebulaPipelines.NEBULA_UI,
            CommonBuilder.create()
                .entryImage(BuiltInFlareRegistries.ATLAS.get(FlareConstants.ATLAS_UI).orElseThrow().value().getSampler())
                .entrySBO(SBO.SPRITE_ENTRIES.sizeof(), VK_MEMORY_PROPERTY_HOST_VISIBLE_BIT, VK_SHADER_STAGE_FRAGMENT_BIT)
                .vertexBuffer(NebulaPipelines.NEBUA_UI_FORMAT.sizeof(), 32768 * 4, VK_MEMORY_PROPERTY_HOST_VISIBLE_BIT | VK_MEMORY_PROPERTY_HOST_COHERENT_BIT)
                .postCreation(ff -> ff.getBuffer(SPRITE_ENTRIES_INDEX).writeToBuffer(SBO.SPRITE_ENTRIES::memcpy, updateUITextures())));
    }

    @Override
    protected void render(FlightFrame flightFrame, FrameInfo frameInfo, MemoryStack stack)
    {
        if (Nebula.SCREEN != null)
            Nebula.SCREEN.render(this);

        flightFrame.getBuffer(VERTEX_BUFFER_INDEX).writeToBuffer(vertex()::memcpy, structList);
        int windowWidth = getMasterRenderer().getWindow().getWidth();
        int windowHeight = getMasterRenderer().getWindow().getHeight();

        VkRect2D.Buffer scissor = VkRect2D.calloc(1, stack);
        scissor.offset().set(0, 0);
        scissor.extent().set(windowWidth, windowHeight);
        vkCmdSetScissor(frameInfo.commandBuffer(), 0, scissor);

        LongBuffer vertexBuffers = stack.longs(flightFrame.getBuffer(VERTEX_BUFFER_INDEX).getBuffer());
        LongBuffer offsets = stack.longs(0);
        vkCmdBindVertexBuffers(frameInfo.commandBuffer(), 0, vertexBuffers, offsets);
        vkCmdDraw(frameInfo.commandBuffer(), structList.size(), 1, 0, 0);

        structList.clear();
    }

    @Override
    protected void setupCameraUbo(FlightFrame flightFrame, Camera camera)
    {
        int windowWidth = getMasterRenderer().getWindow().getWidth();
        int windowHeight = getMasterRenderer().getWindow().getHeight();

        Struct globalUBO = UBO.GLOBAL_CAMERA_UBO.create(new Matrix4f().ortho(0, windowWidth, windowHeight, 0, 1, 0), new Matrix4f());
        int singleInstanceSize = UBO.GLOBAL_CAMERA_UBO.sizeof() / UBO.GLOBAL_CAMERA_MAX_COUNT;

        flightFrame.cameraUbo.writeToBuffer(UBO.GLOBAL_CAMERA_UBO::memcpy, List.of(globalUBO), singleInstanceSize, singleInstanceSize * camera.cameraIndex);
        flightFrame.cameraUbo.flush(singleInstanceSize, (long) singleInstanceSize * camera.cameraIndex);
    }

    @Override
    protected void onReload(FlightFrame frame)
    {
        super.onReload(frame);
        frame.getBuffer(SPRITE_ENTRIES_INDEX).writeToBuffer(SBO.SPRITE_ENTRIES::memcpy, updateUITextures());
    }

    @Override
    protected void updateData(FlightFrame flightFrame, FrameInfo frameInfo)
    {

    }

    public final SpriteEntry getTextureEntry(Key textureKey)
    {
        SpriteEntry uiTextureEntry = BuiltInFlareRegistries.ATLAS.get(FlareConstants.ATLAS_UI).orElseThrow().value().getSprite(textureKey);
        if (uiTextureEntry.key().equals(FlareConstants.ERROR_TEXTURE))
        {
            Log.warningOnce(LOGGER, "Missing UI Texture for " + textureKey);
        }
        return uiTextureEntry;
    }

    public final void renderSprite(
        int x, int y,
        int width, int height,
        int pixelWidth, int pixelHeight,
        int tint,
        SpriteEntry texture)
    {
        int index;
        if (texture == null)
        {
            index = 0;
        } else
        {
            index = texture.index();
        }


        // Define base vertices
        Vector3f vtl = new Vector3f(x, y , 0);
        Vector3f vbl = new Vector3f(x, y + height, 0);
        Vector3f vbr = new Vector3f(x + width, y + height, 0);
        Vector3f vtr = new Vector3f(x + width, y, 0);
        //noinspection SuspiciousNameCombination
        Vector3f vertexData = new Vector3f(index, pixelWidth, pixelHeight);

        vertex(vtl, tint, vertexData);
        vertex(vbl, tint, vertexData);
        vertex(vbr, tint, vertexData);

        vertex(vbr, tint, vertexData);
        vertex(vtr, tint, vertexData);
        vertex(vtl, tint, vertexData);
    }

    public final void renderSprite(
        int x, int y,
        int width, int height,
        int tint,
        Key texture)
    {
        renderSprite(x, y, width, height, width, height, tint, getTextureEntry(texture));
    }

    public final void renderRectangle(
        int x, int y,
        int width, int height,
        int tint)
    {
        renderSprite(x, y, width, height, width, height, tint, getTextureEntry(NebulaConstants.PIXEL));
    }

    public final void vertex(Vector3f position, int tint, Vector3f data)
    {
        structList.add(NebulaPipelines.NEBUA_UI_FORMAT.create(position, tint, data));
    }

    private static Struct updateUITextures()
    {
        Struct[] textureSettings = BuiltInFlareRegistries.ATLAS.get(FlareConstants.ATLAS_UI).orElseThrow().value().createTextureSettings();
        return SBO.SPRITE_ENTRIES.create((Object) textureSettings);
    }
}