package dev.cloudeko.aip.cel.filter;

import dev.cloudeko.aip.aip160.InvalidFilterException;
import dev.cloudeko.aip.cel.internal.CelTree;
import dev.cloudeko.aip.shaded.cel.common.ast.CelExpr;

record Site(CelTree tree, CelExpr node) {

  Site at(CelExpr other) {
    return new Site(tree, other);
  }

  String describe() {
    return tree.describe(node);
  }

  InvalidFilterException refuse(String message, Object... arguments) {
    return new InvalidFilterException(tree.position(node), message, arguments);
  }
}
