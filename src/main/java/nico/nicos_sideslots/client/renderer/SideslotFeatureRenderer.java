package nico.nicos_sideslots.client.renderer;

import dev.emi.trinkets.api.TrinketComponent;
import dev.emi.trinkets.api.TrinketsApi;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;

import java.util.Optional;

public class SideslotFeatureRenderer extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {

    private final String id;
    private final int offset;

    public SideslotFeatureRenderer(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context, String id, int offset) {
        super(context);

        this.id = id;
        this.offset = offset;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        Optional<TrinketComponent> comp = TrinketsApi.getTrinketComponent(player);

        if (comp.isEmpty()) return;

        ItemStack stack = comp.get().getInventory().get("legs").get(id).getStack(0);
        if (stack == null) stack = ItemStack.EMPTY;

        matrices.push();

        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));

        matrices.translate(0, 0.7, 0.255 * offset);

        if (!player.getEquippedStack(EquipmentSlot.LEGS).isEmpty()) {
            matrices.translate(0, 0, 0.045 * offset);
        }

        matrices.scale(0.75f, 0.75f, 0.75f);

        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(20));


        MinecraftClient.getInstance().getItemRenderer()
                .renderItem(
                        player,
                        stack,
                        ModelTransformationMode.FIXED,
                        false,
                        matrices,
                        vertexConsumers,
                        player.getWorld(),
                        light,
                        OverlayTexture.DEFAULT_UV,
                        0
                );

        matrices.pop();

    }
}
