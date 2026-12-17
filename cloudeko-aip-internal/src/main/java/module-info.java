module dev.cloudeko.aip.internal {
  requires dev.cloudeko.aip.api;

  provides dev.cloudeko.aip.aip132.OrderByParser with
      dev.cloudeko.aip.internal.aip132.InternalOrderByParser;

  provides dev.cloudeko.aip.aip157.ReadMaskParser with
      dev.cloudeko.aip.internal.aip157.InternalReadMaskParser;
}
