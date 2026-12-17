package dev.cloudeko.aip.cel.filter;

import dev.cloudeko.aip.aip160.Filter;
import dev.cloudeko.aip.aip160.FilterTranslator;
import dev.cloudeko.aip.cel.internal.CelTree;
import dev.cloudeko.aip.shaded.cel.common.CelAbstractSyntaxTree;

record CelFilterTranslator(CelFilterGrammar grammar) implements FilterTranslator<CelAbstractSyntaxTree> {

  @Override
  public Filter translate(CelAbstractSyntaxTree syntax) {
    return new Filter(new Translation(new CelTree(syntax, null), grammar).condition(syntax.getExpr()));
  }
}
