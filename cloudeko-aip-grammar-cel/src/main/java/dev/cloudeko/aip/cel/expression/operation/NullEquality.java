package dev.cloudeko.aip.cel.expression.operation;

import dev.cloudeko.aip.cel.expression.Call;
import dev.cloudeko.aip.cel.expression.Expression;
import dev.cloudeko.aip.cel.expression.Expression.Not;
import dev.cloudeko.aip.cel.expression.Next;
import dev.cloudeko.aip.cel.expression.Operation;
import dev.cloudeko.aip.cel.expression.Overload;
import java.util.List;

/**
 * {@code value == null}: the value is not set, which is the negation of its {@link Expression.Presence}. Only a
 * field that can be unset, a member that is optional or a key of a map can be compared with {@code null}.
 */
public final class NullEquality implements Operation {

  @Override
  public String function() {
    return "_==_";
  }

  @Override
  public List<Overload> overloads() {
    return NullOperand.OVERLOADS;
  }

  @Override
  public Expression translate(Call call, Next next) {
    NullOperand operand = new NullOperand(call);
    return operand.comparesNull() ? new Not(operand.presence(), call.position()) : next.translate(call);
  }
}
