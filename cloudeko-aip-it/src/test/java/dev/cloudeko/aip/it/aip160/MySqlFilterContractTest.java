package dev.cloudeko.aip.it.aip160;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.MySqlDatabase;
import java.sql.SQLException;

class MySqlFilterContractTest extends FilterContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new MySqlDatabase();
  }
}
