package steve6472.nebula.component.impl.panel;

import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.ARGB;
import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class Panel extends ComponentBase
{
    @Override
    protected void defineProperties()
    {
        super.defineProperties();
        getPropertyGroup(Properties.Appearance.KEY)
            .register(Properties.Appearance.BACKGROUND, new ARGB());
    }

    @Override
    public void render(NebulaRenderSystem render)
    {
        Property<ARGB> background = getProperty(Properties.Appearance.BACKGROUND);

        ARGB backgroundInt = background.orElse(new ARGB());

        render.renderRectangle(actualX, actualY, actualWidth, actualHeight, backgroundInt.value);

        super.render(render);
    }
}
