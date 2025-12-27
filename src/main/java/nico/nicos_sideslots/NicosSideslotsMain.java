package nico.nicos_sideslots;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;
import nico.nicos_sideslots.network.SideslotSwitchPacketC2S;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NicosSideslotsMain implements ModInitializer {

    public static final String MOD_ID = "nicos_sideslots";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ServerPlayNetworking.registerGlobalReceiver(SideslotSwitchPacketC2S.PACKET_TYPE, SideslotSwitchPacketC2S::receive);
    }

    public static Identifier id(String name) {
        return Identifier.of(MOD_ID, name);
    }
}
