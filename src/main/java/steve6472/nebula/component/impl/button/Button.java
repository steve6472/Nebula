package steve6472.nebula.component.impl.button;

import steve6472.nebula.component.impl.Control;
import steve6472.nebula.component.template.ButtonTemplate;

/**
 * Created by steve6472
 * Date: 12/31/2026
 * Project: Nebula <br>
 *
 */
public class Button extends Control
{
    public Button()
    {
        super();
        setTemplate(new ButtonTemplate());
    }
}
