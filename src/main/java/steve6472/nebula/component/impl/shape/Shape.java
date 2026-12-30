package steve6472.nebula.component.impl.shape;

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

        render.renderRectangle(actualX, actualY, actualWidth, actualHeight, fill.get().value);

        if (thickness.orElse(0) > 0)
        {
            int thicc = (int) (thickness.get() * actualScale);

            // Top
            render.renderRectangle(actualX, actualY, actualWidth, thicc, stroke.get().value);
            // Left
            render.renderRectangle(actualX, actualY, thicc, actualHeight, stroke.get().value);
            // Right
            render.renderRectangle(actualX + actualWidth - thicc, actualY, thicc, actualHeight, stroke.get().value);
            // Bottom
            render.renderRectangle(actualX, actualY + actualHeight - thicc, actualWidth, thicc, stroke.get().value);
        }

        super.render(render);
    }
}
