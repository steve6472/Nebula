package steve6472.nebula.component.impl;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.template.EmptyTemplate;
import steve6472.nebula.component.template.Template;
import steve6472.nebula.component.template.TemplateProxy;
import steve6472.nebula.view.binding.Binding;
import steve6472.nebula.view.binding.RelativeBinding;

import java.util.List;

/**
 * Created by steve6472
 * Date: 12/31/2026
 * Project: Nebula <br>
 *
 */
public class Control extends ComponentBase
{
    private Template template = EmptyTemplate.INSTANCE;
    private ComponentBase templateRoot;

    public void setTemplate(Template template)
    {
        if (templateRoot != null)
        {
            // TODO remove old bindings
            getChildren().remove(templateRoot);
        }

        this.template = template;

        TemplateProxy proxy = new TemplateProxy(this);
        template.applyTo(proxy);
        templateRoot = proxy.getRoot();

        if (templateRoot != null)
        {
            template.definePropertiesForTemplateOwner(this);
            List<Binding> bindings = template.getBindings();
            for (Binding binding : bindings)
            {
                if (binding instanceof RelativeBinding rb)
                    rb.apply(this);
            }
        }
    }

    public void addComponentFirst(ComponentBase component)
    {
        getChildren().addFirst(component);
        definePropertiesForChild(component);
        component.setParent(this);
    }

    public Template getTemplate()
    {
        return template;
    }
}
