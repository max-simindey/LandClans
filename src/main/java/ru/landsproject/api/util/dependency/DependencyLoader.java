package ru.landsproject.api.util.dependency;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;

public interface DependencyLoader {
  boolean load(File paramFile) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, MalformedURLException, NoSuchFieldException;
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/dependency/DependencyLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */