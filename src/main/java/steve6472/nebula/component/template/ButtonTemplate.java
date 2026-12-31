package steve6472.nebula.component.template;

import steve6472.nebula.component.ComponentBase;
import steve6472.nebula.component.Properties;
import steve6472.nebula.component.impl.Control;
import steve6472.nebula.component.impl.TextComponent;
import steve6472.nebula.component.impl.panel.GridLayout;
import steve6472.nebula.component.propertytype.ARGB;
import steve6472.nebula.view.binding.Binding;
import steve6472.nebula.view.binding.RelativeBinding;
import steve6472.nebula.view.binding.RelativeMode;

import java.util.List;

/**
 * Created by steve6472
 * Date: 12/31/2026
 * Project: Nebula <br>
 *
 */
public class ButtonTemplate extends Template
{
    private RelativeBinding backgroundBinding;

    @Override
    public void applyTo(TemplateProxy proxy)
    {
        GridLayout grid = new GridLayout();
        proxy.setRoot(grid);

        backgroundBinding = new RelativeBinding();
        backgroundBinding.mode = RelativeMode.TEMPLATE_PARENT;
        backgroundBinding.sourceProperty = Properties.Appearance.BACKGROUND.value();
        backgroundBinding.targetProperty = Properties.Appearance.BACKGROUND.value();
        backgroundBinding.target = grid;

        TextComponent text = new TextComponent();
        grid.addComponent(text);
    }

    @Override
    public void definePropertiesForTemplateOwner(Control parent)
    {
        parent.getPropertyGroup(Properties.Appearance.KEY)
            .register(Properties.Appearance.BACKGROUND, new ARGB());
    }

    @Override
    public List<Binding> getBindings()
    {
        return List.of(backgroundBinding);
    }
}
