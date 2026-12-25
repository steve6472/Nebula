package steve6472.nebula.registry;

import com.mojang.serialization.MapCodec;
import steve6472.core.registry.Registry;
import steve6472.core.registry.RegistryCore;
import steve6472.nebula.component.action.Action;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public interface NebulaRegistries
{
    Registry<MapCodec<? extends Action>> ACTION = RegistryCore.createRegistry(NebulaRegistryKeys.ACTION, Action::bootstrap);

    static void bootstrap() {}
}
