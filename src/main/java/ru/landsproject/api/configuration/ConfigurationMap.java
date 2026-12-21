package ru.landsproject.api.configuration;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ConfigurationMap {
  default void save() {}
  
  default void set(String path, Object value) {}
  
  default void setNoReplace(String path, Object value) {}
  
  @Nullable
  String getString(@NotNull String paramString);
  
  @Contract("_, !null -> !null")
  @Nullable
  String getString(@NotNull String paramString1, @Nullable String paramString2);
  
  boolean isString(@NotNull String paramString);
  
  boolean isSet(@NotNull String paramString);
  
  int getInt(@NotNull String paramString);
  
  int getInt(@NotNull String paramString, int paramInt);
  
  boolean isInt(@NotNull String paramString);
  
  boolean getBoolean(@NotNull String paramString);
  
  boolean getBoolean(@NotNull String paramString, boolean paramBoolean);
  
  boolean isBoolean(@NotNull String paramString);
  
  double getDouble(@NotNull String paramString);
  
  double getDouble(@NotNull String paramString, double paramDouble);
  
  boolean isDouble(@NotNull String paramString);
  
  long getLong(@NotNull String paramString);
  
  long getLong(@NotNull String paramString, long paramLong);
  
  boolean isLong(@NotNull String paramString);
  
  @Nullable
  ConfigurationSection getConfigurationSection(@NotNull String paramString);
  
  @Nullable
  List<?> getList(@NotNull String paramString);
  
  @Contract("_, !null -> !null")
  @Nullable
  List<?> getList(@NotNull String paramString, @Nullable List<?> paramList);
  
  boolean isList(@NotNull String paramString);
  
  @NotNull
  List<String> getStringList(@NotNull String paramString);
  
  @NotNull
  List<Integer> getIntegerList(@NotNull String paramString);
  
  @NotNull
  List<Boolean> getBooleanList(@NotNull String paramString);
  
  @NotNull
  List<Double> getDoubleList(@NotNull String paramString);
  
  @NotNull
  List<Float> getFloatList(@NotNull String paramString);
  
  @NotNull
  List<Long> getLongList(@NotNull String paramString);
  
  @NotNull
  List<Byte> getByteList(@NotNull String paramString);
  
  @NotNull
  List<Character> getCharacterList(@NotNull String paramString);
  
  @NotNull
  List<Short> getShortList(@NotNull String paramString);
  
  @Nullable
  List<Map> getMapList(@NotNull String paramString);
  
  @Nullable
  <T> T getObject(@NotNull String paramString, Object paramObject);
  
  @Nullable
  Object getObject(@NotNull String paramString);
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/ConfigurationMap.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */