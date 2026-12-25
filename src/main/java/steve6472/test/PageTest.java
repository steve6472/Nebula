package steve6472.test;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.impl.panel.GridLayout;
import steve6472.nebula.component.impl.shape.Rectangle;
import steve6472.nebula.component.propertytype.*;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class PageTest
{
    public ComponentBase setupPage(ComponentBase screen)
    {
        ComponentBase page = new GridLayout();
        screen.addComponent(page);
        page.getProperty(Properties.Grid.COLUMN_DEFINITIONS).get().add(GridDimension.column(false, true, 1));
        page.getProperty(Properties.Grid.COLUMN_DEFINITIONS).get().add(GridDimension.column(false, true, 2));
        page.getProperty(Properties.Grid.ROW_DEFINITIONS).get().addFirst(GridDimension.column(false, false, 50));
        page.getProperty(Properties.Appearance.BACKGROUND).set(new ARGB(0xff506070));

        Rectangle rectangle = new Rectangle();
        page.addComponent(rectangle);
//        rectangle.getProperty(Properties.Layout.TOP).set(10);
//        rectangle.getProperty(Properties.Layout.LEFT).set(10);
        rectangle.getProperty(Properties.Layout.WIDTH).set(Dimension.width(false, 50));
        rectangle.getProperty(Properties.Layout.HEIGHT).set(Dimension.height(false, 50));
        rectangle.getProperty(Properties.Appearance.THICKNESS).set(4);
        rectangle.getProperty(Properties.Layout.COLUMN).set(1);
        rectangle.getProperty(Properties.Layout.ROW).set(1);
        rectangle.getProperty(Properties.Layout.HORIZONTAL_ALIGNMENT).set(HorizontalAlignment.LEFT);
        rectangle.getProperty(Properties.Layout.VERTICAL_ALIGNMENT).set(VerticalAlignment.BOTTOM);
        rectangle.getProperty(Properties.Layout.MARGIN).get().setUniform(10);
        System.out.println(rectangle);

        /*
         * Test all alignments in the first column, second row
         */

        Rectangle testStretchTangle = new Rectangle();
        page.addComponent(testStretchTangle);

        testStretchTangle.getProperty(Properties.Appearance.THICKNESS).set(2);
        testStretchTangle.getProperty(Properties.Layout.COLUMN).set(0);
        testStretchTangle.getProperty(Properties.Layout.ROW).set(1);
        testStretchTangle.getProperty(Properties.Appearance.FILL).set(new ARGB(0xff80f080));
        testStretchTangle.getProperty(Properties.Layout.MARGIN).get().setUniform(30);

        for (HorizontalAlignment horizontalAlignment : HorizontalAlignment.values())
        {
            for (VerticalAlignment verticalAlignment : VerticalAlignment.values())
            {
                Rectangle testTangle = new Rectangle();
                page.addComponent(testTangle);

                testTangle.getProperty(Properties.Layout.WIDTH).set(Dimension.width(false, 20));
                testTangle.getProperty(Properties.Layout.HEIGHT).set(Dimension.height(false, 20));
                testTangle.getProperty(Properties.Appearance.THICKNESS).set(2);
                testTangle.getProperty(Properties.Layout.COLUMN).set(0);
                testTangle.getProperty(Properties.Layout.ROW).set(1);

                testTangle.getProperty(Properties.Layout.HORIZONTAL_ALIGNMENT).set(horizontalAlignment);
                testTangle.getProperty(Properties.Layout.VERTICAL_ALIGNMENT).set(verticalAlignment);
                testTangle.getProperty(Properties.Layout.MARGIN).get().setUniform(5);
            }
        }

        return page;
    }
}
