package dev.cloudeko.aip.it.aip160;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.H2Database;
import java.sql.SQLException;

class H2FilterContractTest extends FilterContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new H2Database();
  }
}
