package steve6472.nebula.component;

import steve6472.nebula.view.property.Property;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public class NestedPropertyBuilder
{
    private final Map<String, Property<?>> map = new LinkedHashMap<>();

    private NestedPropertyBuilder() {}

    public static NestedPropertyBuilder create()
    {
        return new NestedPropertyBuilder();
    }

    public NestedPropertyBuilder add(String name, Property<?> property)
    {
        Property<?> put = map.put(name, property);
        if (put != null)
            throw new IllegalStateException("Nested property '" + name + "' already exists!");
        return this;
    }

    public Map<String, Property<?>> build()
    {
        return map;
    }
}
