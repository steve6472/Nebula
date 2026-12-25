package steve6472.nebula.view.property;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public class FinalProperty<T> extends Property<T>
{
    public FinalProperty(T object)
    {
        setDirect(object);
    }

    @Override
    public void set(Object newValue)
    {
        throw new UnsupportedOperationException();
    }

    @Override
    protected void setInternal(Object newValue)
    {
        throw new UnsupportedOperationException();
    }
}
