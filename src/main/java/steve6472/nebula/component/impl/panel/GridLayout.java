package steve6472.nebula.component.impl.panel;

import org.joml.Vector3f;
import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.propertytype.*;
import steve6472.nebula.view.property.Property;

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
            .register(Properties.Grid.COLUMN_DEFINITIONS, new GridDimensionsList(List.of(GridDimension.column(false, true, 1))))
            .register(Properties.Grid.ROW_DEFINITIONS, new GridDimensionsList(List.of(GridDimension.row(false, true, 1))));
    }

    @Override
    protected void definePropertiesForChild(ComponentBase child)
    {
        super.definePropertiesForChild(child);

        child.getPropertyGroup(Properties.Layout.KEY)
            .register(Properties.Layout.COLUMN, 0)
            .register(Properties.Layout.ROW, 0);
    }

    @Override
    protected void updateChildDimensions(ComponentBase child)
    {
        Property<Dimension> width = child.getProperty(Properties.Layout.WIDTH);
        Property<Dimension> height = child.getProperty(Properties.Layout.HEIGHT);

        Property<GridDimensionsList> parentColumns = getProperty(Properties.Grid.COLUMN_DEFINITIONS);
        Property<GridDimensionsList> parentRows = getProperty(Properties.Grid.ROW_DEFINITIONS);

        Property<HorizontalAlignment> horizontalAlignment = child.getProperty(Properties.Layout.HORIZONTAL_ALIGNMENT);
        Property<VerticalAlignment> verticalAlignment = child.getProperty(Properties.Layout.VERTICAL_ALIGNMENT);

        Property<Integer> column = child.getProperty(Properties.Layout.COLUMN);
        Property<Integer> row = child.getProperty(Properties.Layout.ROW);

        Property<Margin> margin = child.getProperty(Properties.Layout.MARGIN);

        int marginLeft = (int) (margin.get().left().get() * child.actualScale);
        int marginRight = (int) (margin.get().right().get() * child.actualScale);
        int marginTop = (int) (margin.get().top().get() * child.actualScale);
        int marginBottom = (int) (margin.get().bottom().get() * child.actualScale);

        // Sizes in pixels, scaled with scale
        int[] actualColums = actualGridSizes(parentColumns, actualWidth);
        int[] actualRows = actualGridSizes(parentRows, actualHeight);

        int columsIndex = Math.clamp(column.get(), 0, actualColums.length - 1);
        int rowsIndex = Math.clamp(row.get(), 0, actualRows.length - 1);

        int columnOffset = getGridOffset(actualColums, columsIndex);
        int rowOffset = getGridOffset(actualRows, rowsIndex);

        if (width.get().isAuto())
        {
            child.actualWidth = actualColums[columsIndex] - (marginLeft + marginRight);
        } else
        {
            child.actualWidth = (int) (width.get().value() * child.actualScale);
        }

        if (height.get().isAuto())
        {
            child.actualHeight = actualRows[rowsIndex] - (marginTop + marginBottom);
        } else
        {
            child.actualHeight = (int) (height.get().value() * child.actualScale);
        }

        child.actualX = actualX + (switch (horizontalAlignment.get())
        {
            case LEFT -> columnOffset + marginLeft;
            case CENTER, STRETCH -> columnOffset + marginLeft - marginRight + (actualColums[columsIndex] - child.actualWidth) / 2;
            case RIGHT -> columnOffset - marginRight + actualColums[columsIndex] - child.actualWidth;
        });

        child.actualY = actualY + (switch (verticalAlignment.get())
        {
            case TOP -> rowOffset + marginTop;
            case CENTER, STRETCH -> rowOffset + marginTop - marginBottom + (actualRows[rowsIndex] - child.actualHeight) / 2;
            case BOTTOM -> rowOffset - marginBottom + actualRows[rowsIndex] - child.actualHeight;
        });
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

    protected int[] actualGridSizes(Property<GridDimensionsList> parent, int budget)
    {
        int[] actual = new int[parent.get().list().size()];
        int starBudget = budget;
        int stars = 0;

        for (int i = 0; i < parent.get().list().size(); i++)
        {
            GridDimension gridDimension = parent.get().list().get(i);
            if (gridDimension.isAbsolute())
            {
                actual[i] = (int) (gridDimension.value() * actualScale);
                starBudget -= (int) (gridDimension.value() * actualScale);
            } else if (gridDimension.isStar())
            {
                stars += gridDimension.value();
            }
        }

        for (int i = 0; i < parent.get().list().size(); i++)
        {
            GridDimension gridDimension = parent.get().list().get(i);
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
