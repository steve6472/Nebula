package steve6472.nebula.component;

import steve6472.core.registry.Key;
import steve6472.nebula.NebulaRenderSystem;
import steve6472.nebula.TypedKey;
import steve6472.nebula.component.propertytype.*;
import steve6472.nebula.view.property.FinalProperty;
import steve6472.nebula.view.property.Property;

import java.util.*;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public class ComponentBase
{
    /// Made for pretty view in the editor
    private final Map<Key, PropertyGroup> propertyGroups = new LinkedHashMap<>();
    private final Map<TypedKey<?>, Property<?>> properties = new LinkedHashMap<>();
    private final List<ComponentBase> children = new ArrayList<>();

    /// Parent is null ONLY in [steve6472.nebula.component.impl.Screen]
    private ComponentBase parent;

    public int actualX, actualY, actualWidth, actualHeight;

    public ComponentBase()
    {
        defineProperties();
    }

    public void addComponent(ComponentBase component)
    {
        children.add(component);
        definePropertiesForChild(component);
        component.parent = this;
    }

    public ComponentBase getParent()
    {
        return parent;
    }

    public List<ComponentBase> getChildren()
    {
        return children;
    }

    /*
     * Dimensions update
     */

    protected void updateChildDimensions(ComponentBase child)
    {
        Property<Dimension> width = child.getProperty(Properties.Layout.WIDTH);
        Property<Dimension> height = child.getProperty(Properties.Layout.HEIGHT);

        child.actualWidth = width.get().isAuto() ? actualWidth : width.get().value();
        child.actualHeight = height.get().isAuto() ? actualHeight : height.get().value();

        updateChildrenDimensions(child);
    }

    public void updateDimensions()
    {
        updateChildrenDimensions(this);
        for (ComponentBase child : getChildren())
        {
            updateChildrenDimensions(child);
        }
    }

    private void updateChildrenDimensions(ComponentBase childrenOf)
    {
        for (ComponentBase childChild : childrenOf.getChildren())
        {
            childrenOf.updateChildDimensions(childChild);
        }
    }

    /*
     * Shitty temp (surely...) rendering
     */

    @Deprecated
    public void render(NebulaRenderSystem render)
    {
        renderChildren(render);
    }

    protected void renderChildren(NebulaRenderSystem render)
    {
        children.forEach(child -> child.render(render));
    }

    //                  //
    // Properties stuff //
    //                  //

    protected void defineProperties()
    {
        getPropertyGroup(Properties.Layout.KEY)
            .register(Properties.Layout.WIDTH, Dimension.width(true, 16 * 70))
            .register(Properties.Layout.HEIGHT, Dimension.height(true, 9 * 70))
            .register(Properties.Layout.MARGIN, new FinalProperty<>(new Margin()))
            .register(Properties.Layout.HORIZONTAL_ALIGNMENT, HorizontalAlignment.STRETCH)
            .register(Properties.Layout.VERTICAL_ALIGNMENT, VerticalAlignment.STRETCH);

        getPropertyGroup(Properties.Appearance.KEY)
            .register(Properties.Appearance.VISIBILITY, Visibility.VISIBLE);
    }

    protected void definePropertiesForChild(ComponentBase component)
    {

    }

    /// Gets existing or creates new property group with given key
    public PropertyGroup getPropertyGroup(Key key)
    {
        return propertyGroups.computeIfAbsent(key, _ -> new PropertyGroup(this));
    }

    public <T> Property<T> getProperty(TypedKey<T> key)
    {
        Property<?> property = properties.get(key);
        if (property == null)
            return Property.empty();
        //noinspection unchecked
        return (Property<T>) property;
    }

    /// Gets called from [PropertyGroup#register(TypedKey, Property)]
    <T> void registerProperty(TypedKey<T> key, Property<T> property)
    {
        Property<?> put = properties.put(key, property);
        if (put != null)
            throw new IllegalStateException("Property '" + key + "' already exists in this property group");
    }

    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        Set<Map.Entry<TypedKey<?>, Property<?>>> entries = properties.entrySet();
        sb.append(getClass().getSimpleName()).append("{");
        entries.forEach(entry -> sb.append("\n\t").append(entry.getKey()).append("=").append(entry.getValue()));
        sb.append("\n}");
        return sb.toString();
    }
}
