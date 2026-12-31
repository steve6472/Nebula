package steve6472.nebula.view.binding;

import steve6472.core.registry.Key;
import steve6472.nebula.TypedKey;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.impl.Control;
import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/31/2026
 * Project: Nebula <br>
 *
 */
public class RelativeBinding implements Binding
{
    public RelativeMode mode;
    public Key sourceProperty;

    public ComponentBase target;
    public Key targetProperty;

    public void apply(Control component)
    {
        Property<Object> targetProperty = target.getProperty(new TypedKey<>(this.targetProperty));
        Property<Object> sourceProperty = component.getProperty(new TypedKey<>(this.sourceProperty));

        targetProperty.bind(sourceProperty::get, sourceProperty);
    }
}
