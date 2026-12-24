package net.conczin.immersive_optimization.mixin;

import net.minecraft.server.level.Ticket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.TicketStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.BiConsumer;

@Mixin(TicketStorage.class)
public interface TicketStorageAccessor {
    // Moonrise supports this method, but throws in getAllChunksWithTicketThat
    @Invoker("forEachTicket")
    void immersiveOptimization$forEachTicket(BiConsumer<ChunkPos, Ticket> output);
}
