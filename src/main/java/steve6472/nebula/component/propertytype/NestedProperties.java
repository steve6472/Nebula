package steve6472.nebula.component.propertytype;

import steve6472.nebula.view.property.Property;

import java.util.Map;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public interface NestedProperties
{
    Map<String, Property<?>> getNestedProperties();
}
