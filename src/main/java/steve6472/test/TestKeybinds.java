package steve6472.test;

import org.lwjgl.glfw.GLFW;
import steve6472.core.registry.Registry;
import steve6472.flare.FlareConstants;
import steve6472.flare.input.Keybind;
import steve6472.flare.input.KeybindType;

/**
 * Created by steve6472
 * Date: 12/23/2026
 * Project: Nebula <br>
 *
 */
class TestKeybinds
{
    public static final Keybind RELOAD = register(Keybind.key(FlareConstants.key("reload"), KeybindType.ONCE, GLFW.GLFW_KEY_O));
    public static final Keybind RELOAD_PAGE = register(Keybind.key(FlareConstants.key("reload_page"), KeybindType.ONCE, GLFW.GLFW_KEY_P));

    private static Keybind register(Keybind keybind)
    {
        return Registry.register(TestBuiltInRegistries.KEYBIND, keybind.key(), keybind);
    }

    static void bootstrap(Registry<Keybind> ignored)
    {
    }
}
