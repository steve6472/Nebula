package steve6472.test;

import steve6472.core.log.Log;
import steve6472.core.registry.Key;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.Visibility;
import steve6472.nebula.component.action.ChangePropertyAction;
import steve6472.nebula.component.trigger.Event;
import steve6472.nebula.component.trigger.Trigger;
import steve6472.nebula.view.Command;
import steve6472.nebula.view.exp.Expression;
import steve6472.nebula.view.property.Property;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.logging.Logger;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
class BindingSimulator
{
    private static final Logger LOGGER = Log.getLogger(BindingSimulator.class);

    private final Map<Key, Consumer<Object>> commandListeners = new HashMap<>();

    static void main()
    {
        new BindingSimulator().start();
    }

    private void start()
    {
        ComponentBase componentBase = new ComponentBase();

        Property<Visibility> visibilityProperty = componentBase.getProperty(Properties.Appearance.VISIBILITY);
        ChangePropertyAction<Visibility> action = new ChangePropertyAction<>(visibilityProperty,
            new Expression<>(() -> visibilityProperty.get() == Visibility.VISIBLE ? Visibility.HIDDEN : Visibility.VISIBLE, visibilityProperty)
        );

        Trigger trigger = new Trigger(Event.CLICK, new Expression<>(() -> true), action);



        //        addCommandListener(TestApp.key("click"), _ -> {
//
//        });
    }

    private void addCommandListener(Key key, Consumer<Object> listener)
    {
        Consumer<Object> put = commandListeners.put(key, listener);
        if (put != null)
            LOGGER.warning("Command Listener for '%s' was replaced".formatted(key));
    }

    public void sendCommand(Command command)
    {
        Key key = command.key();
        Consumer<Object> objectConsumer = commandListeners.get(key);
        if (objectConsumer == null)
        {
            LOGGER.warning("Recieved unknown Command '%s' (no command listener exists)".formatted(key));
            return;
        }
        LOGGER.finer("Command '%s' recieved%s".formatted(key, command.value() == null ? "" : " with input: " + command.value()));
        objectConsumer.accept(command.value());
    }
}
