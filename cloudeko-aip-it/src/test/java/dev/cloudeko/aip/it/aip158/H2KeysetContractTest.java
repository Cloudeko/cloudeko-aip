package dev.cloudeko.aip.it.aip158;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.H2Database;
import java.sql.SQLException;

class H2KeysetContractTest extends KeysetContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new H2Database();
  }
}
