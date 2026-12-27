package steve6472.nebula;

import org.jetbrains.annotations.NotNull;
import steve6472.core.registry.Key;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public record TypedKey<T>(Key value)
{
    public <O> TypedKey<O> nested(String name)
    {
        return new TypedKey<>(Key.withNamespace(value().namespace(), value().id() + "/" + name));
    }

    public @NotNull String toString()
    {
        return value.toString();
    }
}
