package steve6472.nebula.view.exp;

import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
@FunctionalInterface
public interface Logic extends Exp<Boolean>
{
    static Logic not(Property<Boolean> prop) { return () -> !prop.get(); }
}
