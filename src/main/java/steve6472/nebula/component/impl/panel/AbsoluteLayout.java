package steve6472.nebula.component.impl.panel;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.Dimension;
import steve6472.nebula.component.propertytype.Margin;
import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class AbsoluteLayout extends Panel
{
    @Override
    protected void definePropertiesForChild(ComponentBase child)
    {
        super.definePropertiesForChild(child);
        child.getPropertyGroup(Properties.Layout.KEY)
            .register(Properties.Layout.LEFT, 0)
            .register(Properties.Layout.TOP, 0);
    }

    @Override
    protected void updateChildDimensions(ComponentBase child)
    {
        Property<Integer> top = child.getProperty(Properties.Layout.TOP);
        Property<Integer> left = child.getProperty(Properties.Layout.LEFT);
        Property<Margin> margin = child.getProperty(Properties.Layout.MARGIN);
        Property<Dimension> width = child.getProperty(Properties.Layout.WIDTH);
        Property<Dimension> height = child.getProperty(Properties.Layout.HEIGHT);

        child.actualX = actualX + (int) ((left.get() + margin.get().left().get()) * child.actualScale);
        child.actualY = actualY + (int) ((top.get() + margin.get().top().get()) * child.actualScale);
        child.actualWidth = width.get().isAuto() ? actualWidth : width.get().value();
        child.actualHeight = height.get().isAuto() ? actualHeight : height.get().value();

        child.actualWidth = (int) (child.actualWidth * child.actualScale);
        child.actualHeight = (int) (child.actualHeight * child.actualScale);
    }
}
