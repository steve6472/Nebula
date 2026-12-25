package steve6472.nebula.registry;

import com.mojang.serialization.MapCodec;
import steve6472.core.registry.Registry;
import steve6472.core.registry.ResourceKey;
import steve6472.nebula.NebulaConstants;
import steve6472.nebula.component.action.Action;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public interface NebulaRegistryKeys
{
    ResourceKey<Registry<MapCodec<? extends Action>>> ACTION = ResourceKey.createRegistryKey(NebulaConstants.key("action"));
}
