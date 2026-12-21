package ru.landsproject.api.configuration.abstractconfigure.util;

import java.util.concurrent.ConcurrentMap;

@FunctionalInterface
public interface MapFactory {
  <K, V> ConcurrentMap<K, V> create();
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/util/MapFactory.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */