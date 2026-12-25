package steve6472.nebula.component.trigger;

import steve6472.nebula.component.action.Action;
import steve6472.nebula.view.exp.Expression;

/**
 * Created by steve6472
 * Date: 12/24/2026
 * Project: Nebula <br>
 *
 */
public record Trigger(Event event, Expression<Boolean> condition, Action action)
{
}
