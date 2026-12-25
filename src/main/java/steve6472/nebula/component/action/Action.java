package steve6472.nebula.component.action;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import steve6472.core.registry.Registry;
import steve6472.core.registry.Typed;
import steve6472.nebula.registry.NebulaRegistries;

import java.util.function.Function;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public interface Action extends Typed<Action>
{
    Codec<Action> CODEC = NebulaRegistries.ACTION.byKeyCodec().dispatch(Action::codec, Function.identity());

    static void bootstrap(Registry<MapCodec<? extends Action>> registry)
    {
//        Registry.register(registry, "change_property", ChangePropertyAction.CODEC);
    }
}
