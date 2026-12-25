package steve6472.nebula.component.propertytype;

import steve6472.nebula.TypedKey;
import steve6472.nebula.component.Properties;

import java.util.List;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public record GridDimension(boolean isAuto, boolean isStar, int value, TypedKey<List<GridDimension>> type)
{
    public static GridDimension column(boolean isAuto, boolean isStar, int value)
    {
        return new GridDimension(isAuto, isStar, value, Properties.Grid.COLUMN_DEFINITIONS);
    }

    public static GridDimension row(boolean isAuto, boolean isStar, int value)
    {
        return new GridDimension(isAuto, isStar, value, Properties.Grid.ROW_DEFINITIONS);
    }

    public GridDimension
    {
        validate();
    }

    public boolean isAbsolute()
    {
        return !isAuto && !isStar;
    }

    private void validate()
    {
        if (isAuto)
            throw new UnsupportedOperationException("auto for Grid Layout is not implemented");

        if (isAuto && isStar)
            throw new IllegalStateException("Grid Dimension can not be both 'auto' and 'star'");
    }
}
