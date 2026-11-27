package com.orbitalcannon;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public final class OrbitalCannonClient implements ClientModInitializer {
    private static KeyBinding activateKey;
    private static int effectTicks;
    private static BlockPos target;
    private static boolean visualMode = true;
    private static int visualSize = 30;

    @Override
    public void onInitializeClient() {
        activateKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.orbital_fishing_cannon.activate",
                GLFW.GLFW_KEY_G,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (activateKey.wasPressed()) {
                activate(client);
            }
            tickEffect(client);
        });
    }

    private static void activate(MinecraftClient client) {
        if (client.player == null || client.world == null) return;

        boolean holdingRod = client.player.getMainHandStack().getItem() instanceof net.minecraft.item.FishingRodItem
                || client.player.getOffHandStack().getItem() instanceof net.minecraft.item.FishingRodItem;

        if (!holdingRod) {
            client.player.sendMessage(Text.literal("Hold a fishing rod to call the orbital display."), true);
            return;
        }

        Vec3d look = client.player.getRotationVec(1.0F);
        Vec3d start = client.player.getEyePos();
        Vec3d end = start.add(look.multiply(48.0));
        var hit = client.world.raycast(new net.minecraft.world.RaycastContext(
                start, end,
                net.minecraft.world.RaycastContext.ShapeType.OUTLINE,
                net.minecraft.world.RaycastContext.FluidHandling.NONE,
                client.player
        ));

        target = hit.getBlockPos().offset(hit.getSide());
        effectTicks = 100;
        client.player.swingHand(Hand.MAIN_HAND);
        client.player.sendMessage(Text.literal("ORBITAL DISPLAY INBOUND"), true);
    }

    private static void tickEffect(MinecraftClient client) {
        if (effectTicks <= 0 || target == null || client.world == null) return;

        effectTicks--;
        double x = target.getX() + 0.5;
        double z = target.getZ() + 0.5;
        double y = target.getY();

        // Client-only particles: no entities, TNT, block changes, or server packets.
        if (effectTicks > 55) {
            for (int i = 0; i < 5; i++) {
                double angle = (effectTicks * 0.12) + (i * Math.PI * 2.0 / 5.0);
                client.world.addParticle(ParticleTypes.END_ROD,
                        x + Math.cos(angle) * 2.2, y + 28.0, z + Math.sin(angle) * 2.2,
                        0.0, -0.18, 0.0);
            }
        } else {
            int radius = Math.max(1, visualSize / 10);
            for (int i = 0; i < 18; i++) {
                double angle = Math.random() * Math.PI * 2.0;
                double distance = Math.random() * radius;
                double px = x + Math.cos(angle) * distance;
                double pz = z + Math.sin(angle) * distance;
                client.world.addParticle(ParticleTypes.FLAME, px, y + 0.3, pz,
                        (Math.random() - 0.5) * 0.15, Math.random() * 0.25, (Math.random() - 0.5) * 0.15);
                client.world.addParticle(ParticleTypes.CLOUD, px, y + Math.random() * 2.0, pz,
                        0.0, 0.08, 0.0);
            }
            if (effectTicks % 5 == 0) {
                client.world.addParticle(ParticleTypes.EXPLOSION, x, y + 1.0, z, 0, 0, 0);
            }
        }
    }

    static boolean isVisualMode() { return visualMode; }
    static void setVisualMode(boolean value) { visualMode = value; }
    static int getVisualSize() { return visualSize; }
    static void setVisualSize(int value) { visualSize = Math.max(10, Math.min(100, value)); }
}
