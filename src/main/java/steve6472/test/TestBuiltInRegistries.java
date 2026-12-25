package steve6472.test;

import steve6472.core.registry.Registry;
import steve6472.core.registry.RegistryCore;
import steve6472.flare.input.Keybind;

class TestBuiltInRegistries
{
    static final Registry<Keybind> KEYBIND = RegistryCore.createRegistry(TestRegistries.KEYBIND, TestKeybinds::bootstrap);

    public static void bootstrap() {}
}
