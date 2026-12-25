package steve6472.nebula.component.action;

import com.mojang.serialization.MapCodec;
import steve6472.nebula.view.exp.Expression;
import steve6472.nebula.view.property.Property;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public record ChangePropertyAction<T>(Property<T> property, Expression<T> value) implements Action
{
    @Override
    public MapCodec<? extends Action> codec()
    {
        return null;
    }
}
