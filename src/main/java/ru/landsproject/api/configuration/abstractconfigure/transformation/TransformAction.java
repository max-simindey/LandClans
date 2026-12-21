package ru.landsproject.api.configuration.abstractconfigure.transformation;

import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;

@FunctionalInterface
public interface TransformAction {
  Object[] visitPath(ConfigurationTransformation.NodePath paramNodePath, ConfigurationNode paramConfigurationNode);
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/TransformAction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */