package ru.landsproject.api.configuration.abstractconfigure.commented;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;

public interface CommentedConfigurationNode extends ConfigurationNode {
  Optional<String> getComment();
  
  CommentedConfigurationNode setComment(String paramString);
  
  CommentedConfigurationNode getParent();
  
  List<? extends CommentedConfigurationNode> getChildrenList();
  
  Map<Object, ? extends CommentedConfigurationNode> getChildrenMap();
  
  CommentedConfigurationNode setValue(Object paramObject);
  
  CommentedConfigurationNode mergeValuesFrom(ConfigurationNode paramConfigurationNode);
  
  CommentedConfigurationNode getAppendedNode();
  
  CommentedConfigurationNode getNode(Object... paramVarArgs);
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/commented/CommentedConfigurationNode.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */