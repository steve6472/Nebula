package steve6472.test;

import steve6472.core.registry.Registry;
import steve6472.core.registry.ResourceKey;
import steve6472.flare.input.Keybind;

class TestRegistries
{
    static final ResourceKey<Registry<Keybind>> KEYBIND = ResourceKey.createRegistryKey(TestApp.key("keybind"));
}
