package ru.landsproject.api.configuration.abstractconfigure.objectmapping;

public interface ObjectMapperFactory {
  <T> ObjectMapper<T> getMapper(Class<T> paramClass) throws ObjectMappingException;
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/ObjectMapperFactory.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */