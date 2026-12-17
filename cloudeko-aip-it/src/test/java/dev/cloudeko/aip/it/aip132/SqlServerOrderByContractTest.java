package dev.cloudeko.aip.it.aip132;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.SqlServerDatabase;
import java.sql.SQLException;

class SqlServerOrderByContractTest extends OrderByContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new SqlServerDatabase();
  }
}
