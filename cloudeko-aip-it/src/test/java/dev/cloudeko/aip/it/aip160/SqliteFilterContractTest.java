package dev.cloudeko.aip.it.aip160;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.SqliteDatabase;
import java.sql.SQLException;

class SqliteFilterContractTest extends FilterContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new SqliteDatabase();
  }
}
