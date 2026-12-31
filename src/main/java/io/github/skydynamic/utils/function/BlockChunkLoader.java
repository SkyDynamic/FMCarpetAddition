package io.github.skydynamic.utils.function;

import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;

public class BlockChunkLoader {
    public static final TicketType BLOCK_LOADER = new TicketType(300, TicketType.FLAG_LOADING | TicketType.FLAG_SIMULATION);
}