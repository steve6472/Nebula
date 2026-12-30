#version 450
#extension GL_ARB_separate_shader_objects: enable

layout (location = 0) in vec3 inPosition;
layout (location = 1) in int inColor;
layout (location = 2) in vec3 inData;

layout (location = 0) out vec2 uv;
layout (location = 1) out vec4 color;
layout (location = 2) out vec3 data;

layout(set = 0, binding = 0) uniform GlobalUbo {
    mat4 projection;
    mat4 view;
} camera;

const vec2 uvCoords[6] = vec2[](
    vec2(0.0, 0.0),
    vec2(0.0, 1.0),
    vec2(1.0, 1.0),
    vec2(1.0, 1.0),
    vec2(1.0, 0.0),
    vec2(0.0, 0.0)
);

vec4 unpack(int packedColor) {
    float a = float((packedColor >> 24) & 0xff) / 255.0;
    float r = float((packedColor >> 16) & 0xff) / 255.0;
    float g = float((packedColor >> 8) & 0xff) / 255.0;
    float b = float((packedColor) & 0xff) / 255.0;
    return vec4(r, g, b, a);
}

void main() {
    gl_Position = camera.projection * vec4(inPosition.xy, 0.0, 1.0);
    uv = uvCoords[gl_VertexIndex % 6];
    color = unpack(inColor);
    data = inData;
}