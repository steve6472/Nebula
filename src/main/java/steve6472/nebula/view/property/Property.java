package steve6472.nebula.view.property;

import steve6472.core.log.Log;
import steve6472.nebula.view.ChangeListener;
import steve6472.nebula.view.DependencyChecker;
import steve6472.nebula.view.exp.ConstantProperty;
import steve6472.nebula.view.exp.Exp;
import steve6472.nebula.view.exp.Expression;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.logging.Logger;

/**
 * Created by steve6472
 * Date: 7/23/2025
 * Project: MoonDust <br>
 */
public class Property<T>
{
    // TODO: some "OverrideMode" with NONE, STYLE, TEMPLATE?

    private static final Logger LOGGER = Log.getLogger(Property.class);

    private static final Property<?> EMPTY = new Property<>() {
        @Override
        public void set(Object newValue)
        {
            Log.warningOnce(LOGGER, "Setting to empty property");
        }

        @Override
        protected void setInternal(Object newValue)
        {
            Log.warningOnce(LOGGER, "Setting to empty property");
        }
    };

    private final List<ChangeListener<T>> changeListeners = new ArrayList<>();
    private String debugName = UUID.randomUUID().toString();

    // Used when clearing
    private final List<ChangeListener<T>> binderListeners = new ArrayList<>();
    private Expression<T> binder;
    private T value;

    public Property()
    {
    }

    public Property(T value)
    {
        set(value);
    }

    public void addListener(ChangeListener<T> listener)
    {
        this.changeListeners.add(listener);
    }

    public void callChangeListeners(T oldValue, T newValue)
    {
        if (Objects.equals(oldValue, newValue))
            return;

        changeListeners.forEach(l -> l.changed(this, oldValue, newValue));
    }

    public T get()
    {
        return value;
    }

    public T orElseGet(Supplier<? extends T> supplier)
    {
        return value != null ? value : supplier.get();
    }

    public T orElse(T other)
    {
        return value != null ? value : other;
    }

    public static <T> Property<T> empty()
    {
        @SuppressWarnings("unchecked")
        Property<T> empty = (Property<T>) EMPTY;
        return empty;
    }

    public void set(T newValue)
    {
        if (isBound())
            throw new IllegalStateException("A bound property can not be set");
        setInternal(newValue);
    }

    protected void setInternal(T newValue)
    {
        T oldValue = value;
        setDirect(newValue);
        callChangeListeners(oldValue, newValue);
    }

    /// This method should NOT be used anywhere besides in [FinalProperty]
    protected void setDirect(T value)
    {
        this.value = value;
    }

    public void setDebugName(String debugName)
    {
        this.debugName = debugName;
    }

    public String getDebugName()
    {
        return debugName;
    }

    public boolean isBound()
    {
        return binder != null;
    }

    public Expression<T> getBinder()
    {
        return binder;
    }

    public void bind(Exp<T> exp, Property<?>... dependencies)
    {
        if (dependencies == null || dependencies.length == 0)
            throw new RuntimeException("At least one dependency must exist!");
        bind(new Expression<>(exp, dependencies));
    }

    public void bind(Expression<T> binder)
    {
        if (isBound())
            throw new IllegalStateException("Property can not be rebound");

        this.binder = binder;
        Property<?>[] dependencies = this.binder.getDependencies();
        for (Property<?> dependency : dependencies)
        {
            if (dependency instanceof ConstantProperty<?>)
                continue;

            //noinspection rawtypes
            ChangeListener changeListener = (_, _, _) ->
            {
                T calculated = binder.getExp().calculate();
                setInternal(calculated);
            };
            //noinspection unchecked
            binderListeners.add(changeListener);
            //noinspection unchecked
            dependency.addListener(changeListener);
        }

        DependencyChecker dependencyChecker = new DependencyChecker();
        dependencyChecker.check(this);

        setInternal(binder.getExp().calculate());
    }

    public void clear()
    {
        if (binder == null)
            return;

        for (Property<?> dependency : this.binder.getDependencies())
        {
            for (ChangeListener<T> binderListener : binderListeners)
            {
                dependency.changeListeners.remove(binderListener);
            }
        }
        binderListeners.clear();
        binder = null;
    }

//    @Override
//    public String toString()
//    {
//        return getClass().getSimpleName() + "{" + "debugName='" + debugName + '\'' + '}';
//    }


    @Override
    public String toString()
    {
        return "" + value;
    }
}