package dev.cloudeko.aip.it.aip158;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.MySqlDatabase;
import java.sql.SQLException;

class MySqlKeysetContractTest extends KeysetContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new MySqlDatabase();
  }
}
