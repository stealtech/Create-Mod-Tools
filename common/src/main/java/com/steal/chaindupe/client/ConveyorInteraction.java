package com.steal.chaindupe.client;

import com.mojang.logging.LogUtils;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import com.simibubi.create.content.kinetics.chainConveyor.ChainPackageInteractionPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import org.slf4j.Logger;

import java.util.function.Consumer;

public final class ConveyorInteraction {
    private static final Logger LOGGER = LogUtils.getLogger();

    public enum Action {
        PLACE("placed"),
        TAKE("taken");

        private final String langKey;

        Action(String verb) {
            this.langKey = "message.chaindupe." + verb;
        }
    }

    private ConveyorInteraction() {}

    public static void perform(Action action, Consumer<ChainPackageInteractionPacket> sender) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null) return;

        if (!(mc.hitResult instanceof BlockHitResult hit)) {
            notify(player, error("message.chaindupe.not_looking"));
            return;
        }

        BlockPos pos = hit.getBlockPos();
        if (!(mc.level.getBlockEntity(pos) instanceof ChainConveyorBlockEntity)) {
            notify(player, error("message.chaindupe.not_conveyor"));
            return;
        }

        ItemStack held = player.getMainHandItem();
        if (held.isEmpty()) {
            notify(player, error("message.chaindupe.empty_hand"));
            return;
        }

        boolean removingPackage = action == Action.TAKE;
        try {
            sender.accept(new ChainPackageInteractionPacket(pos, BlockPos.ZERO, 0f, removingPackage));
        } catch (Exception e) {
            LOGGER.error("Couldn't send chain conveyor packet", e);
            notify(player, error("message.chaindupe.failed"));
            return;
        }

        LOGGER.debug("{} at {} holding {}x {}", action, pos, held.getCount(), held.getHoverName().getString());
        notify(player, Component.translatable(action.langKey, held.getCount(), held.getHoverName())
            .withStyle(ChatFormatting.GREEN));
    }

    private static MutableComponent error(String key) {
        return Component.translatable(key).withStyle(ChatFormatting.RED);
    }

    private static void notify(LocalPlayer player, Component message) {
        player.displayClientMessage(message, true);
    }
}
