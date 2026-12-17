package dev.cloudeko.aip.cel.filter;

import dev.cloudeko.aip.aip160.Filter;
import dev.cloudeko.aip.aip160.InvalidFilterException;
import dev.cloudeko.aip.aip160.SyntaxParser;
import dev.cloudeko.aip.cel.internal.CelSourceText;
import dev.cloudeko.aip.cel.internal.MacroDeclaration;
import dev.cloudeko.aip.shaded.cel.common.CelAbstractSyntaxTree;
import dev.cloudeko.aip.shaded.cel.common.CelIssue;
import dev.cloudeko.aip.shaded.cel.common.CelOptions;
import dev.cloudeko.aip.shaded.cel.common.CelValidationException;
import dev.cloudeko.aip.shaded.cel.common.CelValidationResult;
import dev.cloudeko.aip.shaded.cel.parser.CelParser;
import dev.cloudeko.aip.shaded.cel.parser.CelParserBuilder;
import dev.cloudeko.aip.shaded.cel.parser.CelParserFactory;

/**
 * Parses CEL text into the syntax tree of cel-java.
 *
 * <p>
 * The parser knows only the {@code has()} macro. Thus {@code exists()} and the other macros are usual function
 * calls, and {@link CelFilterTranslator} refuses them. The text can have at most {@code Filter.MAX_LENGTH} code points.
 */
final class CelSyntaxParser implements SyntaxParser<CelAbstractSyntaxTree> {

  private final CelParser parser;

  CelSyntaxParser(CelFilterGrammar grammar) {
    CelParserBuilder builder = CelParserFactory.standardCelParserBuilder()
        .setOptions(CelOptions.current().maxExpressionCodePointSize(Filter.MAX_LENGTH).build());
    grammar.macros().forEach(macro -> builder.addMacros(new MacroDeclaration(macro).cel()));
    parser = builder.build();
  }

  @Override
  public CelAbstractSyntaxTree parse(String filter) {
    CelValidationResult result = parser.parse(filter);
    if (result.hasError()) {
      CelIssue issue = result.getErrors().getFirst();
      throw new InvalidFilterException(new CelSourceText(result.getSource()).offsetOf(issue.getSourceLocation()),
          "invalid CEL expression: %s", issue.getMessage());
    }
    try {
      return result.getAst();
    } catch (CelValidationException unexpected) {
      throw new IllegalStateException("cel-java gave no tree for an expression without errors", unexpected);
    }
  }
}
