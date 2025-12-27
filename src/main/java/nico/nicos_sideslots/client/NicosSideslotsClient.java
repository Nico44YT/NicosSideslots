package nico.nicos_sideslots.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.network.PacketByteBuf;
import nico.nicos_sideslots.network.SideslotSwitchPacketC2S;
import org.lwjgl.glfw.GLFW;

public class NicosSideslotsClient implements ClientModInitializer {

    public static KeyBinding SWITCH_SIDESLOT_LEFT = new KeyBinding(
            "key.nicos_sideslots.swap_left",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "key.categories.inventory"
    );

    public static KeyBinding SWITCH_SIDESLOT_RIGHT = new KeyBinding(
            "key.nicos_sideslots.swap_right",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_J,
            "key.categories.inventory"
    );


    @Override
    public void onInitializeClient() {
        SWITCH_SIDESLOT_LEFT = KeyBindingHelper.registerKeyBinding(SWITCH_SIDESLOT_LEFT);
        SWITCH_SIDESLOT_RIGHT = KeyBindingHelper.registerKeyBinding(SWITCH_SIDESLOT_RIGHT);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (SWITCH_SIDESLOT_LEFT.wasPressed()) {
                PacketByteBuf byteBuf = PacketByteBufs.create();
                byteBuf.writeString("sideslot_left");
                ClientPlayNetworking.send(SideslotSwitchPacketC2S.ID, byteBuf);
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (SWITCH_SIDESLOT_RIGHT.wasPressed()) {
                PacketByteBuf byteBuf = PacketByteBufs.create();
                byteBuf.writeString("sideslot_right");
                ClientPlayNetworking.send(SideslotSwitchPacketC2S.ID, byteBuf);
            }
        });
    }
}
