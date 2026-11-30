package net.fible.nohibernation.procedures;

import net.fible.nohibernation.Config;
import net.fible.nohibernation.NoHibernation;
import net.minecraft.Util;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;


@EventBusSubscriber(modid = NoHibernation.MOD_ID)
public class HungerReduction {
    public HungerReduction(IEventBus modBus){

    }
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (!player.level().isClientSide()) {
            long intervalTicks = Config.SECONDS_INTERVAL.get() * 20L;

            if (intervalTicks > 0 && player.level().getGameTime() % intervalTicks == 0) {
                if (checkGamemode(player) && player.getFoodData().getFoodLevel() > Config.belowOne()) {
                    if (!Config.ONLY_AFK.get() || isPlayerAFK(player)) {
                        if (Config.BELOW_ONE.get() && player.getFoodData().getFoodLevel() == 1) {
                            player.getFoodData().setFoodLevel(0);
                            System.out.println("Adentro :"+player.getFoodData().getFoodLevel() + " " + Config.BELOW_ONE.get());
                        }
                        player.causeFoodExhaustion(4.0F);
                        System.out.println("Afuera: "+player.getFoodData().getFoodLevel() + " " + Config.BELOW_ONE.get());
                    }
                }
            }
        }
    }

    private static boolean checkGamemode(Entity entity){
        if (entity instanceof ServerPlayer serverPlayer) {
            GameType gameMode = serverPlayer.gameMode.getGameModeForPlayer();
            return gameMode == GameType.SURVIVAL || gameMode == GameType.ADVENTURE;
        }
        return false;
    }

    private static boolean isPlayerAFK(Entity entity) {
        if (entity instanceof ServerPlayer player) {
            long idleMs = Util.getMillis() - player.getLastActionTime();
            long idleSeconds = idleMs / 1000L;
            return idleSeconds >= Config.AFK_TIMER.get();
        }
        return false;
    }

}
