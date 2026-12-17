package dev.cloudeko.aip.it.aip160;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.SqlServerDatabase;
import java.sql.SQLException;

class SqlServerFilterContractTest extends FilterContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new SqlServerDatabase();
  }
}
