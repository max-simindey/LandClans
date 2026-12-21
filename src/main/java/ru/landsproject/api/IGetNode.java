package ru.landsproject.api;

import java.io.File;
import org.jetbrains.annotations.NotNull;
import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;

public interface IGetNode {
  @NotNull
  ConfigurationNode getConfiguration(File paramFile, String paramString);
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/IGetNode.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */