package steve6472.nebula.component.propertytype;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public class ARGB
{
    public int value;

    public ARGB()
    {

    }

    public ARGB(int argb)
    {
        this.value = argb;
    }

    @Override
    public String toString()
    {
        return "ARGB{" + "value=" + Integer.toHexString(value) + '}';
    }
}
