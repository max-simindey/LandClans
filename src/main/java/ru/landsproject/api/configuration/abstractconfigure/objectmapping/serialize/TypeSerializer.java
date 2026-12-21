package ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize;

import com.google.common.reflect.TypeToken;
import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;

public interface TypeSerializer<T> {
  T deserialize(TypeToken<?> paramTypeToken, ConfigurationNode paramConfigurationNode) throws ObjectMappingException;
  
  void serialize(TypeToken<?> paramTypeToken, T paramT, ConfigurationNode paramConfigurationNode) throws ObjectMappingException;
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/serialize/TypeSerializer.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */