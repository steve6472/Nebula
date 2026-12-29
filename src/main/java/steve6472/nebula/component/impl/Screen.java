package steve6472.nebula.component.impl;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.Dimension;
import steve6472.nebula.component.propertytype.Scale;
import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class Screen extends ComponentBase
{
    public Screen()
    {
        super();
        getProperty(Properties.Appearance.SCALE).set(new Scale(false, 1d));
    }

    @Override
    public void updateDimensions()
    {
        if (getParent() != null)
        {
            throw new IllegalStateException("Screen can not have a parent");
        }

        // TODO: maybe margin
        Property<Dimension> width = getProperty(Properties.Layout.WIDTH);
        Property<Dimension> height = getProperty(Properties.Layout.HEIGHT);
        Property<Scale> scale = getProperty(Properties.Appearance.SCALE);

        actualX = 0;
        actualY = 0;
        actualWidth = width.get().value();
        actualHeight = height.get().value();
        actualScale = scale.get().value();

        super.updateDimensions();
    }
}
