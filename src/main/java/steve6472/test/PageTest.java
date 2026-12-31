package steve6472.test;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.impl.TextComponent;
import steve6472.nebula.component.impl.button.Button;
import steve6472.nebula.component.impl.panel.AbsoluteLayout;
import steve6472.nebula.component.impl.panel.GridLayout;
import steve6472.nebula.component.impl.shape.Rectangle;
import steve6472.nebula.component.propertytype.*;
import steve6472.nebula.component.template.ButtonTemplate;
import steve6472.nebula.component.template.EmptyTemplate;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class PageTest
{
    public void setupPage(ComponentBase screen)
    {
        screen.getProperty(Properties.Appearance.SCALE).set(new Scale(false, 1d));

        ComponentBase page = new GridLayout();
        screen.addComponent(page);
        page.getProperty(Properties.Grid.COLUMN_DEFINITIONS).get().list().add(GridDimension.column(false, true, 1));
        page.getProperty(Properties.Grid.COLUMN_DEFINITIONS).get().list().add(GridDimension.column(false, true, 2));
        page.getProperty(Properties.Grid.ROW_DEFINITIONS).get().list().addFirst(GridDimension.column(false, false, 50));
        page.getProperty(Properties.Grid.ROW_DEFINITIONS).get().list().add(GridDimension.column(false, false, 50));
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
//        rectangle.getProperty(Properties.Appearance.SCALE).set(new Scale(false, 0.5));

        /*
         * Test all alignments in the first column, second row
         */

        Rectangle testStretchTangle = new Rectangle();
        page.addComponent(testStretchTangle);

        testStretchTangle.getProperty(Properties.Appearance.THICKNESS).set(2);
        testStretchTangle.getProperty(Properties.Layout.COLUMN).set(0);
        testStretchTangle.getProperty(Properties.Layout.ROW).set(1);
        testStretchTangle.getProperty(Properties.Appearance.FILL).set(new ARGB(0xff4e4e4e));
        testStretchTangle.getProperty(Properties.Layout.MARGIN).get().setUniform(30);

        for (HorizontalAlignment horizontalAlignment : HorizontalAlignment.values())
        {
            for (VerticalAlignment verticalAlignment : VerticalAlignment.values())
            {
                if (horizontalAlignment == HorizontalAlignment.STRETCH || verticalAlignment == VerticalAlignment.STRETCH)
                    continue;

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

        AbsoluteLayout absoluteLayout = new AbsoluteLayout();
        page.addComponent(absoluteLayout);

        absoluteLayout.getProperty(Properties.Layout.COLUMN).set(2);
        absoluteLayout.getProperty(Properties.Layout.ROW).set(1);
        absoluteLayout.getProperty(Properties.Appearance.BACKGROUND).set(new ARGB(0xff606060));
        absoluteLayout.getProperty(Properties.Appearance.SCALE).set(new Scale(false, 1d));

        Rectangle scaledRectangle = new Rectangle();
        absoluteLayout.addComponent(scaledRectangle);

//        scaledRectangle.getProperty(Properties.Appearance.SCALE).set(new Scale(false, 0.5d));
        scaledRectangle.getProperty(Properties.Layout.WIDTH).set(Dimension.width(false, 50));
        scaledRectangle.getProperty(Properties.Layout.HEIGHT).set(Dimension.height(false, 20));
        scaledRectangle.getProperty(Properties.Appearance.THICKNESS).set(2);
        scaledRectangle.getProperty(Properties.Layout.LEFT).set(250);
        scaledRectangle.getProperty(Properties.Layout.TOP).set(6);

        AbsoluteLayout nestedLayout = new AbsoluteLayout();
        absoluteLayout.addComponent(nestedLayout);

        nestedLayout.getProperty(Properties.Layout.WIDTH).set(Dimension.width(false, 100));
        nestedLayout.getProperty(Properties.Layout.HEIGHT).set(Dimension.height(false, 100));
        nestedLayout.getProperty(Properties.Layout.LEFT).set(100);
        nestedLayout.getProperty(Properties.Layout.TOP).set(20);
        nestedLayout.getProperty(Properties.Appearance.BACKGROUND).set(new ARGB(0xff303030));

        TextComponent text = new TextComponent();
        nestedLayout.addComponent(text);

        Button button = new Button();
        absoluteLayout.addComponent(button);

        button.getProperty(Properties.Layout.WIDTH).set(Dimension.width(false, 50));
        button.getProperty(Properties.Layout.HEIGHT).set(Dimension.height(false, 20));
    }
}
