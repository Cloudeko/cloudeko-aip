package dev.cloudeko.aip.it.aip158;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.PostgresDatabase;
import java.sql.SQLException;

class PostgresKeysetContractTest extends KeysetContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new PostgresDatabase();
  }
}
