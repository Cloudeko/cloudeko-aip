package dev.cloudeko.aip.it.aip132;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.PostgresDatabase;
import java.sql.SQLException;

class PostgresOrderByContractTest extends OrderByContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new PostgresDatabase();
  }
}
