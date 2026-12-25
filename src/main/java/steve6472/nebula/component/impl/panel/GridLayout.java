package steve6472.nebula.component.impl.panel;

import org.joml.Vector3f;
import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.*;
import steve6472.nebula.view.property.Property;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public class GridLayout extends Panel
{
    @Override
    protected void defineProperties()
    {
        super.defineProperties();
        getPropertyGroup(Properties.Grid.KEY)
            .register(Properties.Grid.COLUMN_DEFINITIONS, new ArrayList<>(List.of(GridDimension.column(false, true, 1))))
            .register(Properties.Grid.ROW_DEFINITIONS, new ArrayList<>(List.of(GridDimension.row(false, true, 1))));
    }

    @Override
    protected void definePropertiesForChild(ComponentBase component)
    {
        super.definePropertiesForChild(component);

        component.getPropertyGroup(Properties.Layout.KEY)
            .register(Properties.Layout.COLUMN, 0)
            .register(Properties.Layout.ROW, 0);
    }

    @Override
    protected void updateChildDimensions(ComponentBase child)
    {
        Property<Dimension> width = child.getProperty(Properties.Layout.WIDTH);
        Property<Dimension> height = child.getProperty(Properties.Layout.HEIGHT);

        Property<List<GridDimension>> parentColumns = getProperty(Properties.Grid.COLUMN_DEFINITIONS);
        Property<List<GridDimension>> parentRows = getProperty(Properties.Grid.ROW_DEFINITIONS);

        Property<HorizontalAlignment> horizontalAlignment = child.getProperty(Properties.Layout.HORIZONTAL_ALIGNMENT);
        Property<VerticalAlignment> verticalAlignment = child.getProperty(Properties.Layout.VERTICAL_ALIGNMENT);

        Property<Integer> column = child.getProperty(Properties.Layout.COLUMN);
        Property<Integer> row = child.getProperty(Properties.Layout.ROW);

        Property<Margin> margin = child.getProperty(Properties.Layout.MARGIN);

        // Sizes in pixels
        int[] actualColums = actualGridSizes(parentColumns, actualWidth);
        int[] actualRows = actualGridSizes(parentRows, actualHeight);

        int columsIndex = Math.clamp(column.get(), 0, actualColums.length);
        int rowsIndex = Math.clamp(row.get(), 0, actualRows.length);

        int columnOffset = getGridOffset(actualColums, columsIndex);
        int rowOffset = getGridOffset(actualRows, rowsIndex);

        if (width.get().isAuto())
        {
            child.actualWidth = actualColums[columsIndex] - (margin.get().left().get() + margin.get().right().get());
        } else
        {
            child.actualWidth = width.get().value();
        }

        if (height.get().isAuto())
        {
            child.actualHeight = actualRows[rowsIndex] - (margin.get().top().get() + margin.get().bottom().get());
        } else
        {
            child.actualHeight = height.get().value();
        }

        child.actualX = switch (horizontalAlignment.get())
        {
            case LEFT -> columnOffset + margin.get().left().get();
            case CENTER, STRETCH -> columnOffset + margin.get().left().get() - margin.get().right().get() + (actualColums[columsIndex] - child.actualWidth) / 2;
            case RIGHT -> columnOffset - margin.get().right().get() + actualColums[columsIndex] - child.actualWidth;
        };

        child.actualY = switch (verticalAlignment.get())
        {
            case TOP -> rowOffset + margin.get().top().get();
            case CENTER, STRETCH -> rowOffset + margin.get().top().get() - margin.get().bottom().get() + (actualRows[rowsIndex] - child.actualHeight) / 2;
            case BOTTOM -> rowOffset - margin.get().bottom().get() + actualRows[rowsIndex] - child.actualHeight;
        };
    }

    private int getGridOffset(int[] actual, int index)
    {
        int offset = 0;
        for (int i = 0; i < index; i++)
        {
            offset += actual[i];
        }

        return offset;
    }

    protected int[] actualGridSizes(Property<List<GridDimension>> parent, int budget)
    {
        int[] actual = new int[parent.get().size()];
        int starBudget = budget;
        int stars = 0;

        for (int i = 0; i < parent.get().size(); i++)
        {
            GridDimension gridDimension = parent.get().get(i);
            if (gridDimension.isAbsolute())
            {
                actual[i] = gridDimension.value();
                starBudget -= gridDimension.value();
            } else if (gridDimension.isStar())
            {
                stars += gridDimension.value();
            }
        }

        for (int i = 0; i < parent.get().size(); i++)
        {
            GridDimension gridDimension = parent.get().get(i);
            if (gridDimension.isStar())
            {
                double star = (double) gridDimension.value() / stars;
                actual[i] = (int) (star * starBudget);
            }
        }

        return actual;
    }

    @Override
    public void render(NebulaRenderSystem render)
    {
        super.render(render);

        Vector3f strokeTint = new Vector3f(0, 0, 0);

        int[] actualColumns = actualGridSizes(getProperty(Properties.Grid.COLUMN_DEFINITIONS), actualWidth);
        int[] actualRows = actualGridSizes(getProperty(Properties.Grid.ROW_DEFINITIONS), actualHeight);

        int thicc = 1;

        int columnCounter = 0;
        for (int actualColumn : actualColumns)
        {
            int rowCounter = 0;
            for (int actualRow : actualRows)
            {
                // Top
                render.renderRectangle(actualX + columnCounter, actualY + rowCounter, actualColumn, thicc, strokeTint);
                // Left
                render.renderRectangle(actualX + columnCounter, actualY + rowCounter, thicc, actualRow, strokeTint);
                // Right
                render.renderRectangle(actualX + actualColumn - thicc + columnCounter, actualY + rowCounter, thicc, actualRow, strokeTint);
                // Bottom
                render.renderRectangle(actualX + columnCounter, actualY + actualRow - thicc + rowCounter, actualColumn, thicc, strokeTint);
                rowCounter += actualRow;
            }
            columnCounter += actualColumn;
        }
    }
}
