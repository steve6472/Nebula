package steve6472.nebula.component;

import steve6472.core.registry.Key;
import steve6472.nebula.TypedKey;
import steve6472.nebula.component.propertytype.*;

import static steve6472.nebula.NebulaConstants.key;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public interface Properties
{
    interface ContentPresenter
    {
        Key KEY = key("content_presenter");

        TypedKey<String> CONTENT = new TypedKey<>(key("content"));
    }

    interface Layout
    {
        Key KEY = key("layout");

        TypedKey<Dimension> WIDTH = new TypedKey<>(key("width"));
        TypedKey<Dimension> HEIGHT = new TypedKey<>(key("height"));

        TypedKey<Integer> LEFT = new TypedKey<>(key("left"));
        TypedKey<Integer> TOP = new TypedKey<>(key("top"));

        /// X
        TypedKey<Integer> COLUMN = new TypedKey<>(key("column"));
        /// Y
        TypedKey<Integer> ROW = new TypedKey<>(key("row"));

        TypedKey<Margin> MARGIN = new TypedKey<>(key("margin"));
        TypedKey<Integer> MARGIN_LEFT = MARGIN.nested("left");
        TypedKey<Integer> MARGIN_RIGHT = MARGIN.nested("right");
        TypedKey<Integer> MARGIN_TOP = MARGIN.nested("top");
        TypedKey<Integer> MARGIN_BOTTOM = MARGIN.nested("bottom");

        TypedKey<HorizontalAlignment> HORIZONTAL_ALIGNMENT = new TypedKey<>(key("horizontal_alignment"));
        TypedKey<VerticalAlignment> VERTICAL_ALIGNMENT = new TypedKey<>(key("vertical_alignment"));
    }

    interface Appearance
    {
        Key KEY = key("appearance");

        TypedKey<Visibility> VISIBILITY = new TypedKey<>(key("visibility"));
        TypedKey<ARGB> BACKGROUND = new TypedKey<>(key("background"));
        TypedKey<Scale> SCALE = new TypedKey<>(key("scale"));

        TypedKey<ARGB> FILL = new TypedKey<>(key("fill"));
        TypedKey<ARGB> STROKE = new TypedKey<>(key("stroke"));
        TypedKey<Integer> THICKNESS = new TypedKey<>(key("thickness"));
    }

    interface Grid
    {
        Key KEY = key("grid");

        TypedKey<GridDimensionsList> COLUMN_DEFINITIONS = new TypedKey<>(key("column_definitions"));
        TypedKey<GridDimensionsList> ROW_DEFINITIONS = new TypedKey<>(key("row_definitions"));
    }

    interface Common
    {
        Key KEY = key("common");

        TypedKey<String> NAME = new TypedKey<>(key("name"));
    }

    interface Text
    {
        Key KEY = key("text");

        TypedKey<steve6472.flare.ui.font.render.Text> TEXT = new TypedKey<>(key("text"));
    }
}
