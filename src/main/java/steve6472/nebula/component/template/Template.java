package steve6472.nebula.component.template;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.impl.Control;
import steve6472.nebula.view.binding.Binding;

import java.util.List;

/**
 * Created by steve6472
 * Date: 12/31/2026
 * Project: Nebula <br>
 *
 */
public class Template
{
    public void applyTo(TemplateProxy proxy)
    {
    }

    public void definePropertiesForTemplateOwner(Control parent)
    {
        // TODO: this should be wrapper objects that do the job, so they can be removed
    }

    public List<Binding> getBindings()
    {
        return List.of();
    }
}
