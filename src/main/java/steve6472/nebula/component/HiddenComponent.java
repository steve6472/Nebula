package steve6472.nebula.component;

/**
 * Created by steve6472
 * Date: 12/31/2026
 * Project: Nebula <br>
 *
 */
public class HiddenComponent extends ComponentBase
{
    @Override
    protected void updateChildScale(ComponentBase child)
    {
        child.actualScale = actualScale;
    }

    @Override
    protected void updateChildDimensions(ComponentBase child)
    {
        child.actualX = actualX;
        child.actualY = actualY;
        child.actualWidth = actualWidth;
        child.actualHeight = actualHeight;
    }
}
