package ru.landsproject.api.inventoryapi.bukkit.content;

import org.bukkit.entity.Player;

public interface InventoryProvider {
  void init(Player paramPlayer, InventoryContents paramInventoryContents);
  
  default void update(Player player, InventoryContents contents) {}
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/content/InventoryProvider.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */