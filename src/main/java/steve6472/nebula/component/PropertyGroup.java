package steve6472.nebula.component;

import steve6472.nebula.TypedKey;
import steve6472.nebula.component.propertytype.NestedProperties;
import steve6472.nebula.view.property.ChildProperty;
import steve6472.nebula.view.property.FinalProperty;
import steve6472.nebula.view.property.Property;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class PropertyGroup
{
    private final Map<TypedKey<?>, Property<?>> propertyMap = new LinkedHashMap<>();

    private final ComponentBase component;

    public PropertyGroup(ComponentBase component)
    {
        this.component = component;
    }

    public <T> PropertyGroup register(TypedKey<T> key, Property<T> property)
    {
        propertyMap.put(key, property);
        component.registerProperty(key, property);

        if (property.get() instanceof NestedProperties np)
        {
            Map<String, Property<?>> nestedProperties = np.getNestedProperties();
            nestedProperties.forEach((name, nestedProperty) ->
            {
                if (!(nestedProperty instanceof ChildProperty<?>))
                    throw new IllegalArgumentException("Nested properties need to have the child properties of ChildProperty type");

                TypedKey<Object> nestedKey = key.nested(name);
                propertyMap.put(nestedKey, nestedProperty);
                //noinspection unchecked
                component.registerProperty(nestedKey, (Property<Object>) nestedProperty);
            });
        }
        return this;
    }

    public <T> PropertyGroup register(TypedKey<T> key, T propertyValue)
    {
        Property<T> property;
        if (propertyValue instanceof NestedProperties)
        {
            property = new FinalProperty<>(propertyValue);
        } else
        {
            property = new Property<>(propertyValue);
        }
        return register(key, property);
    }

    public <T> Property<T> getProperty(TypedKey<T> key)
    {
        //noinspection unchecked
        return (Property<T>) propertyMap.get(key);
    }

    /// Returns an immutable copy of properties.
    /// The properties themselves can still be edited.
    public Map<TypedKey<?>, Property<?>> getProperties()
    {
        return Collections.unmodifiableMap(propertyMap);
    }
}
