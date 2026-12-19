package ru.ogorod.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class VisualEvents {
    @SubscribeEvent
    public void onWorldTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !ClientConfig.snow) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        if (mc.level.random.nextInt(2) == 0) {
            double x = mc.player.getX() + (mc.level.random.nextDouble() - 0.5D) * 36.0D;
            double z = mc.player.getZ() + (mc.level.random.nextDouble() - 0.5D) * 36.0D;
            double y = mc.player.getY() + 7.0D + mc.level.random.nextDouble() * 12.0D;
            mc.level.addParticle(ParticleTypes.SNOWFLAKE, x, y, z, 0.0D, -0.04D, 0.0D);
        }
    }

    @SubscribeEvent
    public void onRenderHand(RenderHandEvent event) {
        if (ClientConfig.handOffset == 0.0F) return;
        MatrixStack stack = event.getMatrixStack();
        stack.translate(ClientConfig.handOffset, 0.0D, 0.0D);
    }

    @SubscribeEvent
    public void onRenderWorld(RenderWorldLastEvent event) {
        if (!ClientConfig.espPlayers && !ClientConfig.espMobs) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        Vector3d camera = event.getMatrixStack().last().pose().transformPosition(0, 0, 0);
        IRenderTypeBuffer.Impl buffers = mc.renderBuffers().bufferSource();
        MatrixStack stack = event.getMatrixStack();
        stack.pushPose();
        Vector3d view = mc.gameRenderer.getMainCamera().getPosition();
        stack.translate(-view.x, -view.y, -view.z);
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity) || entity == mc.player || !entity.isAlive()) continue;
            boolean allowed = (entity instanceof PlayerEntity && ClientConfig.espPlayers)
                    || (!(entity instanceof PlayerEntity) && ClientConfig.espMobs);
            if (!allowed) continue;
            AxisAlignedBB box = entity.getBoundingBox().inflate(0.04D);
            WorldRenderer.renderLineBox(stack, buffers.getBuffer(RenderType.LINES), box,
                    0.2F, 1.0F, 0.35F, 0.95F);
        }
        stack.popPose();
        buffers.endBatch(RenderType.LINES);
    }
}
