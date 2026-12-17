package dev.cloudeko.aip.cel.expression;

import dev.cloudeko.aip.cel.internal.CelTree;

import dev.cloudeko.aip.shaded.cel.common.ast.CelExpr;

record Site(CelTree tree, CelExpr node, CelGrammar grammar) {

  int position() {
    return tree.position(node);
  }

  Site at(CelExpr other) {
    return new Site(tree, other, grammar);
  }

  Expression decorate(Expression made) {
    return grammar.decorate(made);
  }

  InvalidExpressionException refuse(String message, Object... arguments) {
    return new InvalidExpressionException(position(), message, arguments);
  }
}
