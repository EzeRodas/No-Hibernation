package net.fible.nohibernation;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue SECONDS_INTERVAL = BUILDER
            .comment("Interval in seconds between each hunger point is subtracted")
            .defineInRange("secondsPerHungerPoint", 180, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.BooleanValue BELOW_ONE = BUILDER
            .comment("Allow player hunger level to go below one when AFK, letting players die of starvation")
            .define("belowOne",false);

    public static final ModConfigSpec.BooleanValue ONLY_AFK = BUILDER
            .comment("Apply only on AFK players")
            .define("onlyAfk",false);

    public static final ModConfigSpec.IntValue AFK_TIMER = BUILDER
            .comment("Amount in seconds before a player is considered AFK")
            .defineInRange("afkTimer", 600, 1, Integer.MAX_VALUE);

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }

    public static int belowOne(){
        int response;
        if (Config.BELOW_ONE.get()) {response = 0;} else {response = 1;}
        return response;
    }
}
