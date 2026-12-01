package com.steal.chaindupe.client;

import com.simibubi.create.content.kinetics.chainConveyor.ChainPackageInteractionPacket;
import com.steal.chaindupe.client.ConveyorInteraction.Action;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.function.Consumer;

public final class ModKeys {
    private static final String CATEGORY = "key.categories.chaindupe";

    public static final KeyMapping PLACE = new KeyMapping("key.chaindupe.place", GLFW.GLFW_KEY_COMMA, CATEGORY);
    public static final KeyMapping TAKE = new KeyMapping("key.chaindupe.take", GLFW.GLFW_KEY_PERIOD, CATEGORY);
    public static final List<KeyMapping> ALL = List.of(PLACE, TAKE);

    private ModKeys() {}

    public static void handlePresses(Consumer<ChainPackageInteractionPacket> sender) {
        while (PLACE.consumeClick()) {
            ConveyorInteraction.perform(Action.PLACE, sender);
        }
        while (TAKE.consumeClick()) {
            ConveyorInteraction.perform(Action.TAKE, sender);
        }
    }
}
