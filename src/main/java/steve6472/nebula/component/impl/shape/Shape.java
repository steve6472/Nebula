package steve6472.nebula.component.impl.shape;

import org.joml.Vector2i;
import org.joml.Vector3f;
import org.joml.Vector4i;
import steve6472.core.util.ColorUtil;
import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.ARGB;
import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public class Shape extends ComponentBase
{
    @Override
    protected void defineProperties()
    {
        super.defineProperties();
        getPropertyGroup(Properties.Appearance.KEY)
            .register(Properties.Appearance.FILL, new ARGB(0xfff4f4f4))
            .register(Properties.Appearance.STROKE, new ARGB(0xff000000))
            .register(Properties.Appearance.THICKNESS, 1);
    }

    @Override
    public void render(NebulaRenderSystem render)
    {
        Property<ARGB> fill = getProperty(Properties.Appearance.FILL);
        Property<ARGB> stroke = getProperty(Properties.Appearance.STROKE);
        Property<Integer> thickness = getProperty(Properties.Appearance.THICKNESS);

        Vector3f fillTint = new Vector3f(ColorUtil.getRed(fill.get().value) / 255f, ColorUtil.getGreen(fill.get().value) / 255f, ColorUtil.getBlue(fill.get().value) / 255f);

        render.renderRectangle(actualX, actualY, actualWidth, actualHeight, fillTint);

        if (thickness.orElse(0) > 0)
        {
            Vector3f strokeTint = new Vector3f(ColorUtil.getRed(stroke.get().value) / 255f, ColorUtil.getGreen(stroke.get().value) / 255f, ColorUtil.getBlue(stroke.get().value) / 255f);

            int thicc = (int) (thickness.get() * actualScale);

            // Top
            render.renderRectangle(actualX, actualY, actualWidth, thicc, strokeTint);
            // Left
            render.renderRectangle(actualX, actualY, thicc, actualHeight, strokeTint);
            // Right
            render.renderRectangle(actualX + actualWidth - thicc, actualY, thicc, actualHeight, strokeTint);
            // Bottom
            render.renderRectangle(actualX, actualY + actualHeight - thicc, actualWidth, thicc, strokeTint);
        }

        super.render(render);
    }
}
