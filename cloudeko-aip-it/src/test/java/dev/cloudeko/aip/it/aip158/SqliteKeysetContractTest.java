package dev.cloudeko.aip.it.aip158;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.SqliteDatabase;
import java.sql.SQLException;

class SqliteKeysetContractTest extends KeysetContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new SqliteDatabase();
  }
}
