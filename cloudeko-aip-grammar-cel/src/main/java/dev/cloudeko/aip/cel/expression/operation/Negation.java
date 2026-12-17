package dev.cloudeko.aip.cel.expression.operation;

import dev.cloudeko.aip.cel.expression.Call;
import dev.cloudeko.aip.cel.expression.Expression;
import dev.cloudeko.aip.cel.expression.Expression.Not;
import dev.cloudeko.aip.cel.expression.Next;
import dev.cloudeko.aip.cel.expression.Operation;
import dev.cloudeko.aip.cel.expression.Overload;
import java.util.List;

/** {@code !a}: the condition must be false. */
public final class Negation implements Operation {

  @Override
  public String function() {
    return "!_";
  }

  @Override
  public List<Overload> overloads() {
    return List.of();
  }

  @Override
  public Expression translate(Call call, Next next) {
    return new Not(call.argument(0), call.position());
  }
}
