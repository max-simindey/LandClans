/*    */ package ru.landsproject.clan.model.manager;
/*    */ 
/*    */ import com.google.common.cache.Cache;
/*    */ import com.google.common.cache.CacheBuilder;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ 
/*    */ public class InviteController
/*    */ {
/* 11 */   public static volatile Cache<Player, Clan> waitAccept = CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/manager/InviteController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */