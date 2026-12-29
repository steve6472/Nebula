package steve6472.nebula.component.propertytype;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by steve6472
 * Date: 12/28/2026
 * Project: Nebula <br>
 *
 */
public record GridDimensionsList(List<GridDimension> list)
{
    public GridDimensionsList
    {
        // Force the list to be mutable
        list = new ArrayList<>(list);
    }
}
