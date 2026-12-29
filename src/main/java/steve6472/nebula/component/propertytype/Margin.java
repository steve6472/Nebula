package steve6472.nebula.component.propertytype;

import steve6472.nebula.component.NestedPropertyBuilder;
import steve6472.nebula.view.property.ChildProperty;
import steve6472.nebula.view.property.Property;

import java.util.Map;
import java.util.Objects;

/**
 * Created by steve6472
 * Date: 12/25/2026
 * Project: Nebula <br>
 *
 */
public final class Margin implements NestedProperties
{
    private final Property<Integer> left;
    private final Property<Integer> right;
    private final Property<Integer> top;
    private final Property<Integer> bottom;
    private Ratio ratio;

    public Margin()
    {
        this.left = new ChildProperty<>(0);
        this.right = new ChildProperty<>(0);
        this.top = new ChildProperty<>(0);
        this.bottom = new ChildProperty<>(0);
        this.ratio = Ratio.UNIFORM;
    }

    public void set(int left, int right, int top, int bottom, Ratio ratio)
    {
        this.left.set(left);
        this.right.set(right);
        this.top.set(top);
        this.bottom.set(bottom);
        this.ratio = ratio;
    }

    public void setIndividual(int left, int right, int top, int bottom)
    {
        set(left, right, top, bottom, Ratio.INDIVIDUAL);
    }

    public void setUniform(int uniform)
    {
        set(uniform, uniform, uniform, uniform, Ratio.UNIFORM);
    }

    public void setTwoSided(int leftRight, int topBottom)
    {
        set(leftRight, leftRight, topBottom, topBottom, Ratio.TWO_SIDED);
    }

    @Override
    public Map<String, Property<?>> getNestedProperties()
    {
        return NestedPropertyBuilder.create()
            .add("left", left)
            .add("right", right)
            .add("top", top)
            .add("bottom", bottom)
            .build();
    }

    public Property<Integer> left()
    {
        return left;
    }

    public Property<Integer> right()
    {
        return right;
    }

    public Property<Integer> top()
    {
        return top;
    }

    public Property<Integer> bottom()
    {
        return bottom;
    }

    public Ratio ratio()
    {
        return ratio;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (obj == this)
            return true;
        if (obj == null || obj.getClass() != this.getClass())
            return false;
        var that = (Margin) obj;
        return Objects.equals(this.left, that.left) && Objects.equals(this.right, that.right) && Objects.equals(this.top, that.top) && Objects.equals(this.bottom, that.bottom) && Objects.equals(this.ratio, that.ratio);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(left, right, top, bottom, ratio);
    }

    @Override
    public String toString()
    {
        return "Margin[" + "left=" + left + ", " + "right=" + right + ", " + "top=" + top + ", " + "bottom=" + bottom + ", " + "ratio=" + ratio + ']';
    }

    // This exists basically only for the editor
    public enum Ratio
    {
        UNIFORM, TWO_SIDED, INDIVIDUAL
    }
}
