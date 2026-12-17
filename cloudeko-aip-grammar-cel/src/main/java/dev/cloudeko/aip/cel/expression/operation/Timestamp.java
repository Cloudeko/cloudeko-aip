package dev.cloudeko.aip.cel.expression.operation;

import dev.cloudeko.aip.aip160.Args;
import dev.cloudeko.aip.aip160.InvalidFilterException;
import dev.cloudeko.aip.cel.Type;
import dev.cloudeko.aip.cel.expression.Call;
import dev.cloudeko.aip.cel.expression.Expression;
import dev.cloudeko.aip.cel.expression.Expression.Literal;
import dev.cloudeko.aip.cel.expression.Next;
import dev.cloudeko.aip.cel.expression.Operation;
import dev.cloudeko.aip.cel.expression.Overload;
import java.util.List;

/** {@code timestamp('2012-04-21T11:30:00Z')}: a constant instant, in RFC 3339. */
public final class Timestamp implements Operation {

  @Override
  public String function() {
    return "timestamp";
  }

  @Override
  public List<Overload> overloads() {
    return List.of();
  }

  @Override
  public Expression translate(Call call, Next next) {
    if (!(call.argument(0) instanceof Literal(var _, String text, var _))) {
      throw call.refuse(0, "expected a string constant in timestamp(), as in timestamp(\"2012-04-21T11:30:00Z\")");
    }
    try {
      return new Literal(Type.Scalar.TIMESTAMP, Args.parseTimestamp(text).toInstant(), call.position());
    } catch (InvalidFilterException invalid) {
      throw call.refuse(0, "%s", invalid.getMessage());
    }
  }
}
