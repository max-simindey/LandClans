/*     */ package ru.landsproject.clan.model.protocol;
/*     */ 
/*     */ import com.comphenix.protocol.PacketType;
/*     */ import com.comphenix.protocol.events.ConnectionSide;
/*     */ import com.comphenix.protocol.events.PacketAdapter;
/*     */ import com.comphenix.protocol.events.PacketContainer;
/*     */ import com.comphenix.protocol.events.PacketEvent;
/*     */ import com.comphenix.protocol.events.PacketListener;
/*     */ import com.comphenix.protocol.wrappers.EnumWrappers;
/*     */ import com.comphenix.protocol.wrappers.Pair;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProtocolService
/*     */   implements Initable
/*     */ {
/*  33 */   public static final List<Player> showPlayers = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public void init() {
/*  37 */     LandsClans.getInstance().getProtocolManager().addPacketListener((PacketListener)new ProtocolAdapter());
/*     */   }
/*     */ 
/*     */   
/*     */   public void destruct() {}
/*     */ 
/*     */   
/*     */   public void sendPacketArmor(Player target, Player receiver, ItemStack[] armor) {
/*  45 */     PacketContainer equipmentPacket = new PacketContainer(PacketType.Play.Server.ENTITY_EQUIPMENT);
/*  46 */     List<Pair<EnumWrappers.ItemSlot, ItemStack>> pairList = new ArrayList<>();
/*  47 */     pairList.add(new Pair(EnumWrappers.ItemSlot.HEAD, armor[0]));
/*  48 */     pairList.add(new Pair(EnumWrappers.ItemSlot.CHEST, armor[1]));
/*  49 */     pairList.add(new Pair(EnumWrappers.ItemSlot.LEGS, armor[2]));
/*  50 */     pairList.add(new Pair(EnumWrappers.ItemSlot.FEET, armor[3]));
/*  51 */     equipmentPacket.getIntegers().write(0, Integer.valueOf(target.getEntityId()));
/*  52 */     equipmentPacket.getSlotStackPairLists().write(0, pairList);
/*     */     
/*  54 */     LandsClans.getInstance().getProtocolManager().sendServerPacket(receiver, equipmentPacket);
/*     */   }
/*     */   
/*     */   public static class ProtocolAdapter
/*     */     extends PacketAdapter {
/*     */     public ProtocolAdapter() {
/*  60 */       super((Plugin)LandsClans.getInstance(), new PacketType[] { PacketType.Play.Server.ENTITY_EQUIPMENT });
/*  61 */       this.connectionSide = ConnectionSide.SERVER_SIDE;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void onPacketReceiving(PacketEvent event) {}
/*     */ 
/*     */     
/*     */     public void onPacketSending(PacketEvent event) {
/*  70 */       if (event.getPacketType() == PacketType.Play.Server.ENTITY_EQUIPMENT) {
/*  71 */         Player player = event.getPlayer();
/*  72 */         Player packetPlayer = getByID(((Integer)event.getPacket().getIntegers().read(0)).intValue());
/*  73 */         if (packetPlayer != null) {
/*  74 */           handle(packetPlayer, event, player);
/*     */           return;
/*     */         } 
/*  77 */         handle(player, event, packetPlayer);
/*     */       } 
/*     */     }
/*     */     
/*     */     private void handle(Player player, PacketEvent packetEvent, Player show) {
/*  82 */       if (ProtocolService.showPlayers.contains(player)) {
/*  83 */         Clan clan = (Clan)ClanController.clanHashMap.get(player);
/*  84 */         if (clan == null)
/*  85 */           return;  if (clan.getClanGlow() != null && 
/*  86 */           clan.getClanGlow().booleanValue()) {
/*  87 */           List<Player> players = LandsClans.getInstance().getPlayers(clan);
/*  88 */           if (!players.contains(show) || player == null || !players.contains(player))
/*  89 */             return;  List<List<Pair<EnumWrappers.ItemSlot, ItemStack>>> slotStackPairLists = packetEvent.getPacket().getSlotStackPairLists().getValues();
/*     */           
/*  91 */           List<Pair<EnumWrappers.ItemSlot, ItemStack>> slotStackPairList = slotStackPairLists.get(0);
/*  92 */           if (!slotStackPairLists.isEmpty()) {
/*  93 */             if (slotStackPairList.size() == 4) {
/*  94 */               if (((ItemStack)((Pair)slotStackPairList.get(0)).getSecond()).getType() != Material.LEATHER_HELMET || ((ItemStack)((Pair)slotStackPairList
/*  95 */                 .get(1)).getSecond()).getType() != Material.LEATHER_CHESTPLATE || ((ItemStack)((Pair)slotStackPairList
/*  96 */                 .get(2)).getSecond()).getType() != Material.LEATHER_LEGGINGS || ((ItemStack)((Pair)slotStackPairList
/*  97 */                 .get(3)).getSecond()).getType() != Material.LEATHER_BOOTS) {
/*  98 */                 packetEvent.setCancelled(true);
/*     */               }
/*     */             } else {
/* 101 */               packetEvent.setCancelled(true);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Player getByID(int id) {
/* 111 */       for (Player player : Bukkit.getOnlinePlayers()) {
/* 112 */         if (player.getEntityId() == id) return player; 
/*     */       } 
/* 114 */       return null;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/protocol/ProtocolService.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */