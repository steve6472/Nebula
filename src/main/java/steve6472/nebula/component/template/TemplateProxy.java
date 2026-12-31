package steve6472.nebula.component.template;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.HiddenComponent;
import steve6472.nebula.component.impl.Control;

public class TemplateProxy
{
    private final Control parent;
    private ComponentBase root;

    public TemplateProxy(Control control)
    {
        this.parent = control;
    }
    
    public void setRoot(ComponentBase component)
    {
        if (root != null)
            throw new IllegalStateException("Root can only be set once");
        // Create real root - hidden component (so children don't show in explorer)
        root = new HiddenComponent();
        parent.addComponentFirst(root);

        // Then add the "root" to the real root
        root.addComponent(component);
    }

    public ComponentBase getRoot()
    {
        return root;
    }
}