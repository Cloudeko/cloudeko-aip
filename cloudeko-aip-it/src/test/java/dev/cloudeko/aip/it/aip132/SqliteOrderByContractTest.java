package dev.cloudeko.aip.it.aip132;

import dev.cloudeko.aip.it.Database;
import dev.cloudeko.aip.it.SqliteDatabase;
import java.sql.SQLException;

class SqliteOrderByContractTest extends OrderByContractTest {

  @Override
  protected Database startDatabase() throws SQLException {
    return new SqliteDatabase();
  }
}
