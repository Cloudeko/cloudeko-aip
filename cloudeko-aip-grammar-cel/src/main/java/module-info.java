module dev.cloudeko.aip.cel {
  requires transitive dev.cloudeko.aip.api;
  requires dev.cloudeko.aip.shaded.cel;
  requires com.google.common;
  requires com.google.protobuf;

  exports dev.cloudeko.aip.cel;
  exports dev.cloudeko.aip.cel.expression;
  exports dev.cloudeko.aip.cel.expression.operation;
  exports dev.cloudeko.aip.cel.filter;
  exports dev.cloudeko.aip.cel.filter.operation;
}
