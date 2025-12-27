package nico.nicos_sideslots.network;

import dev.emi.trinkets.api.TrinketsApi;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import nico.nicos_sideslots.NicosSideslotsMain;

public record SideslotSwitchPacketC2S(String id) implements FabricPacket {

    public static final Identifier ID = NicosSideslotsMain.id("switch_packet");
    public static final PacketType<SideslotSwitchPacketC2S> PACKET_TYPE = PacketType.create(ID, SideslotSwitchPacketC2S::fromByteBuf);


    private static SideslotSwitchPacketC2S fromByteBuf(PacketByteBuf packetByteBuf) {
        return new SideslotSwitchPacketC2S(packetByteBuf.readString());
    }

    @Override
    public void write(PacketByteBuf packetByteBuf) {
        packetByteBuf.writeString(id);
    }

    @Override
    public PacketType<SideslotSwitchPacketC2S> getType() {
        return PACKET_TYPE;
    }

    public static <T extends FabricPacket> void receive(T $, ServerPlayerEntity serverPlayerEntity, PacketSender packetSender) {
        if ($ instanceof SideslotSwitchPacketC2S packet) {
            ItemStack handStack = serverPlayerEntity.getMainHandStack().copy();
            ItemStack backStack = TrinketsApi.getTrinketComponent(serverPlayerEntity).get().getInventory().get("legs").get(packet.id()).getStack(0).copy();

            serverPlayerEntity.setStackInHand(Hand.MAIN_HAND, backStack);
            TrinketsApi.getTrinketComponent(serverPlayerEntity).get().getInventory().get("legs").get(packet.id()).setStack(0, handStack);
        }
    }
}
