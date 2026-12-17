package dev.cloudeko.aip.it.aip158;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.SqlServerDatabase;
import java.sql.SQLException;

class SqlServerKeysetContractTest extends KeysetContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new SqlServerDatabase();
  }
}
