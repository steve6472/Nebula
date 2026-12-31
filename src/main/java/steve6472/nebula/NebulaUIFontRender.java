package steve6472.nebula;

import org.joml.Matrix4f;
import steve6472.flare.render.impl.UIFontRenderImpl;
import steve6472.flare.ui.font.render.*;

import java.util.ArrayList;
import java.util.List;

public class NebulaUIFontRender extends UIFontRenderImpl
{
    public record PositionedText(Text text, float x, float y) {}

    public static List<PositionedText> texts = new ArrayList<>();

    public NebulaUIFontRender()
    {
        super(256f);
    }

    @Override
    public void render()
    {
        for (PositionedText text : texts)
        {
            renderText(text.text, new Matrix4f().translate(text.x, text.y, 0));
        }

        texts.clear();
    }
}
