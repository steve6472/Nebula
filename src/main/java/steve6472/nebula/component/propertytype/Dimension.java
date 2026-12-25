package steve6472.nebula.component.propertytype;

import steve6472.nebula.TypedKey;
import steve6472.nebula.component.Properties;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public record Dimension(boolean isAuto, int value, TypedKey<Dimension> type)
{
    public static Dimension width(boolean isAuto, int value)
    {
        return new Dimension(isAuto, value, Properties.Layout.WIDTH);
    }

    public static Dimension height(boolean isAuto, int value)
    {
        return new Dimension(isAuto, value, Properties.Layout.HEIGHT);
    }
}
