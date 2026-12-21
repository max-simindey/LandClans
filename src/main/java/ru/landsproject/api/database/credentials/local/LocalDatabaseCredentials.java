package ru.landsproject.api.database.credentials.local;

import org.jetbrains.annotations.NotNull;
import ru.landsproject.api.database.credentials.DatabaseCredentials;

public interface LocalDatabaseCredentials extends DatabaseCredentials {
  @NotNull
  String getFilePath();
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/local/LocalDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */