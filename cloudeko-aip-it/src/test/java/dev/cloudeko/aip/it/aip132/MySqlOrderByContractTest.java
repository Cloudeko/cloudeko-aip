package dev.cloudeko.aip.it.aip132;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.MySqlDatabase;
import java.sql.SQLException;

class MySqlOrderByContractTest extends OrderByContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new MySqlDatabase();
  }
}
