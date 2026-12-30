package steve6472.nebula;

import steve6472.core.util.JarExport;
import steve6472.flare.core.Setup;
import steve6472.nebula.component.impl.Screen;
import steve6472.nebula.registry.NebulaRegistries;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * Created by steve6472
 * Date: 12/23/2026
 * Project: Nebula <br>
 *
 */
public class Nebula
{
    /*
     *
     * Property: TODO: some "OverrideMode" with NONE, STYLE, TEMPLATE?
     *
     * make styles and templates, then binding, then saving
     */

    /// Should be called before Flare.start()
    public static void init() throws IOException, URISyntaxException
    {
        JarExport.exportFolder("nebula/module", NebulaConstants.NEBULA_MODULE);
    }

    public static void setup(Setup setup)
    {
        setup.createRegistries().addListener(_ -> NebulaRegistries.bootstrap());
    }

    @Deprecated
    public static Screen SCREEN = new Screen();
}