package steve6472.nebula.component.impl;

import steve6472.core.registry.Key;
import steve6472.flare.registry.BuiltInFlareRegistries;
import steve6472.flare.ui.font.UnknownCharacter;
import steve6472.flare.ui.font.render.*;
import steve6472.flare.ui.font.style.FontStyleEntry;
import steve6472.nebula.NebulaConstants;
import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.NebulaUIFontRender;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.view.property.Property;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by steve6472
 * Date: 12/29/2026
 * Project: Nebula <br>
 *
 */
public class TextComponent extends ComponentBase
{
    @Override
    protected void defineProperties()
    {
        super.defineProperties();

        getPropertyGroup(Properties.Text.KEY)
            .register(Properties.Text.TEXT, new Text(
                new ArrayList<>(
                    List.of(
                        new TextPart("Text", findStyle(NebulaConstants.key("tiny_pixie2")))
                    )
                ),
                12f,
                200f,
                200f,
                Anchor2D.MIDDLE_CENTER,
                Align.CENTER,
                0,
                false,
                VerticalAnchorMode.TEXT_HEIGHT
                )
            );
    }

    public static FontStyleEntry findStyle(Key key)
    {
        // TODO: use optionals
        FontStyleEntry fontStyleEntry = BuiltInFlareRegistries.FONT_STYLE.get(key).orElseThrow().value();
        if (fontStyleEntry == null)
        {
            return BuiltInFlareRegistries.FONT_STYLE.get(UnknownCharacter.STYLE_KEY).orElseThrow().value();
        }
        return fontStyleEntry;
    }

    @Override
    public void render(NebulaRenderSystem render)
    {
        super.render(render);

        Property<Text> textProperty = getProperty(Properties.Text.TEXT);
        Text text = textProperty.get();

        Text temp = new Text(
            text.parts(),
            (float) (text.textSize() * actualScale),
            actualWidth,
            actualHeight,
            text.anchor(),
            text.align(),
            text.lineGapOffset(),
            text.forceSingleLine(),
            text.verticalAnchor()
        );

        NebulaUIFontRender.texts.add(new NebulaUIFontRender.PositionedText(temp, actualX + actualWidth / 2f, actualY + actualHeight / 2f));
    }
}
