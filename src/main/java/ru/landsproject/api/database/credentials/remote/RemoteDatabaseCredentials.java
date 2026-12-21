package ru.landsproject.api.database.credentials.remote;

import org.jetbrains.annotations.NotNull;
import ru.landsproject.api.database.credentials.DatabaseCredentials;

public interface RemoteDatabaseCredentials extends DatabaseCredentials {
  @NotNull
  String getHostname();
  
  int getPort();
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/remote/RemoteDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */