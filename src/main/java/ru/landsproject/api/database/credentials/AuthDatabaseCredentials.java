package ru.landsproject.api.database.credentials;

import org.jetbrains.annotations.NotNull;

public interface AuthDatabaseCredentials extends DatabaseCredentials {
  @NotNull
  String getUsername();
  
  @NotNull
  String getPassword();
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/AuthDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */