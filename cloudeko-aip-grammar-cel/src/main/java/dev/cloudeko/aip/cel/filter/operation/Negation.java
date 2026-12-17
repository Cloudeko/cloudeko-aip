package dev.cloudeko.aip.cel.filter.operation;

import dev.cloudeko.aip.aip160.Filter.Condition;
import dev.cloudeko.aip.aip160.Filter.Not;
import dev.cloudeko.aip.cel.filter.Call;
import dev.cloudeko.aip.cel.filter.Next;
import dev.cloudeko.aip.cel.filter.Operation;

/** {@code !a}: the condition must be false. */
public final class Negation implements Operation {

  @Override
  public String function() {
    return "!_";
  }

  @Override
  public Condition translate(Call call, Next next) {
    return new Not(call.argument(0).condition());
  }
}
