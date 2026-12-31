package steve6472.test;

import org.lwjgl.system.MemoryStack;
import steve6472.core.registry.Key;
import steve6472.flare.Camera;
import steve6472.flare.core.Flare;
import steve6472.flare.core.FlareApp;
import steve6472.flare.core.FrameInfo;
import steve6472.flare.core.Setup;
import steve6472.flare.input.KeybindUpdater;
import steve6472.flare.render.UIFontRender;
import steve6472.flare.render.UILineRender;
import steve6472.nebula.ImGuiDebug;
import steve6472.nebula.Nebula;
import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.NebulaUIFontRender;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.impl.Screen;
import steve6472.nebula.component.propertytype.Dimension;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * Created by steve6472
 * Date: 12/22/2026
 * Project: Nebula <br>
 *
 */
class TestApp extends FlareApp
{
    private static final String NAMESPACE = "test";
    private PageTest pageTest = new PageTest();

    @Override
    protected void setup(Setup events)
    {
        events.setWindowTitle("Nebula Test");
        Nebula.setup(events);
        events.createRegistries().addListener(_ -> TestBuiltInRegistries.bootstrap());
    }

    @Override
    protected Camera setupCamera()
    {
        return new Camera();
    }

    @Override
    protected void createRenderSystems()
    {
        addRenderSystem(new NebulaRenderSystem(masterRenderer()));
        addRenderSystem(new UIFontRender(masterRenderer(), new NebulaUIFontRender()));
        addRenderSystem(new UILineRender(masterRenderer(), new DebugUILines()));
    }

    @Override
    public void postInit()
    {
        KeybindUpdater.updateKeybinds(TestBuiltInRegistries.KEYBIND, input());
        pageTest.setupPage(Nebula.SCREEN);
    }

    @Override
    public void render(FrameInfo frameInfo, MemoryStack stack)
    {
        boolean reloadPage = false;

        if (TestKeybinds.RELOAD_PAGE.isActive())
        {
            Nebula.SCREEN = new Screen();
            reloadPage = true;
        }

        Nebula.SCREEN.getProperty(Properties.Layout.WIDTH).set(Dimension.width(false, masterRenderer().getWindow().getWidth()));
        Nebula.SCREEN.getProperty(Properties.Layout.HEIGHT).set(Dimension.height(false, masterRenderer().getWindow().getHeight()));

        if (reloadPage)
        {
            pageTest.setupPage(Nebula.SCREEN);
            ImGuiDebug.reload();
        }

        Nebula.SCREEN.updateDimensions();

        ImGuiDebug.render();

        if (TestKeybinds.RELOAD.isActive())
        {
            reload();
        }
    }

    @Override
    public void saveSettings()
    {

    }

    @Override
    public void cleanup()
    {

    }

    public static Key key(String key)
    {
        return Key.withNamespace(NAMESPACE, key);
    }

    static void main() throws IOException, URISyntaxException
    {
        System.setProperty("joml.format", "false");

        Nebula.init();
        Flare.start(new TestApp());
    }
}
