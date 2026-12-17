package dev.cloudeko.aip.cel.expression.operation;

import dev.cloudeko.aip.cel.expression.Call;
import dev.cloudeko.aip.cel.expression.Expression;
import dev.cloudeko.aip.cel.expression.Expression.IndexAccess;
import dev.cloudeko.aip.cel.expression.Next;
import dev.cloudeko.aip.cel.expression.Operation;
import dev.cloudeko.aip.cel.expression.Overload;
import java.util.List;

/** {@code value[key]}: an element of a list field or the value of a key of a map field, by a constant key. */
public final class Indexing implements Operation {

  @Override
  public String function() {
    return "_[_]";
  }

  @Override
  public List<Overload> overloads() {
    return List.of();
  }

  @Override
  public Expression translate(Call call, Next next) {
    Expression key = call.argument(1);
    if (!key.constant()) {
      throw call.refuse(1, "an index or a key must be a constant or a parameter");
    }
    return call.argument(0).inside(operand -> {
      if (!operand.json()) {
        throw call.refuse("only a list or a map field can be indexed");
      }
      return new IndexAccess(operand, key, call.type(), call.position());
    });
  }
}
