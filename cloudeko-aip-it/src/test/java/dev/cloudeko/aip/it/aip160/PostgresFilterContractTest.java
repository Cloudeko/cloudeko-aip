package dev.cloudeko.aip.it.aip160;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.PostgresDatabase;
import java.sql.SQLException;

class PostgresFilterContractTest extends FilterContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new PostgresDatabase();
  }
}
