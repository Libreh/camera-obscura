package de.tomalbrc.cameraobscura.event;

import java.awt.image.BufferedImage;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.level.ServerPlayer;

public interface PhotoCapturedCallback {
    Event<PhotoCapturedCallback> EVENT = EventFactory.createArrayBacked(
        PhotoCapturedCallback.class,
        callbacks -> (player, image) -> {
            for (PhotoCapturedCallback cb : callbacks) {
                cb.onPhotoCaptured(player, image);
            }
        }
    );

    void onPhotoCaptured(ServerPlayer player, BufferedImage image);
}