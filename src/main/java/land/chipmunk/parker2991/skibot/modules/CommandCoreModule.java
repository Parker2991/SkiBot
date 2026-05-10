package land.chipmunk.parker2991.skibot.modules;

import java.util.HashMap;

import org.cloudburstmc.math.vector.Vector3i;
import org.cloudburstmc.nbt.NbtMap;
import org.geysermc.mcprotocollib.protocol.data.game.entity.object.Direction;
import org.geysermc.mcprotocollib.protocol.data.game.entity.player.Hand;
import org.geysermc.mcprotocollib.protocol.data.game.entity.player.PlayerAction;
import org.geysermc.mcprotocollib.protocol.data.game.item.ItemStack;
import org.geysermc.mcprotocollib.protocol.data.game.item.component.DataComponentTypes;
import org.geysermc.mcprotocollib.protocol.data.game.item.component.DataComponents;
import org.geysermc.mcprotocollib.protocol.data.game.item.component.TypedEntityData;
import org.geysermc.mcprotocollib.protocol.data.game.level.block.BlockEntityType;
import org.geysermc.mcprotocollib.protocol.data.game.level.block.CommandBlockMode;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.inventory.ServerboundSetCommandBlockPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.inventory.ServerboundSetCreativeModeSlotPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.player.ServerboundPlayerActionPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.player.ServerboundSetCarriedItemPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.player.ServerboundUseItemOnPacket;

import land.chipmunk.parker2991.skibot.SkiBot;

public class CommandCoreModule {
    private SkiBot bot;
    public Vector3i position;
    public Vector3i itemPosition;
    public Vector3i currentBlockRelative;
    public Vector3i areaStart;
    public Vector3i areaEnd;
    public boolean usePlacedCommandBlock = false;
    public CommandCoreModule(SkiBot bot){
        this.bot = bot;
        this.currentBlockRelative = Vector3i.from(0, 0, 0);
        // TODO: add area start and end to config, then here
    }
    public void chatRefill() {
        if (position==null) return;
        String command = String.format(
            "minecraft:fill %d %d %d %d %d %d repeating_command_block{CustomName:\"%s\"}",
            position.getX() + areaStart.getX(),
            position.getY() + areaStart.getY(),
            position.getZ() + areaStart.getZ(),
            position.getX() + areaEnd.getX(),
            position.getY() + areaEnd.getY(),
            position.getZ() + areaEnd.getZ(),
            "SkiBot core" // TODO: add corename to cfg
        );
        bot.chat.command(command);
    }
    public void itemRefill(){
        // pbot copypaste lol
        if (position==null) return;
        String command = String.format(
            "minecraft:fill %d %d %d %d %d %d repeating_command_block{CustomName:\"%s\"}",
            position.getX() + areaStart.getX(),
            position.getY() + areaStart.getY(),
            position.getZ() + areaStart.getZ(),
            position.getX() + areaEnd.getX(),
            position.getY() + areaEnd.getY(),
            position.getZ() + areaEnd.getZ(),
            "SkiBot core" // TODO: add corename to cfg
        );
        
        bot.client.send(
            new ServerboundPlayerActionPacket(
                PlayerAction.START_DIGGING,
                itemPosition,
                Direction.UP,
                bot.sequenceNo++
            )
        );
        bot.client.send(
            new ServerboundPlayerActionPacket(
                PlayerAction.FINISH_DIGGING,
                itemPosition,
                Direction.UP,
                bot.sequenceNo++
            )
        );
        NbtMap tag = NbtMap.builder()
            .putString("Command", command)
            .putByte("auto", (byte) 1)
            .build();

        DataComponents components = new DataComponents(new HashMap<>());
        components.put(
            DataComponentTypes.BLOCK_ENTITY_DATA,
            new TypedEntityData<>(BlockEntityType.COMMAND_BLOCK, tag)
        );
        bot.client.send(new ServerboundSetCreativeModeSlotPacket(
            (short) 36,
            new ItemStack(454, 1, components)
        ));
        bot.client.send(new ServerboundSetCarriedItemPacket(0));
        bot.client.send(new ServerboundUseItemOnPacket(
            itemPosition,
            Direction.UP,
            Hand.MAIN_HAND,
            0.5f, 0.5f, 0.5f,
            false, false,
            bot.sequenceNo++
        ));
    }
    public void move() {
        int x = (int)(Math.floor(bot.position.getX() / 16) * 16);
        int z = (int)(Math.floor(bot.position.getZ() / 16) * 16);
        position = Vector3i.from(x, 0, z);
        itemPosition = bot.position.toInt().add(0, -1, 0);
        if (bot.configuration.core.itemRefill) {
            itemRefill();
        } else {
            chatRefill();
        }
    }
    public Vector3i currentBlock() {
        if (position == null) return null;
        return Vector3i.from(
            currentBlockRelative.getX()+position.getX(),
            currentBlockRelative.getY()+position.getY(),
            currentBlockRelative.getZ()+position.getZ()
        );
    }
    public void incrementCurrentBlock() {
        currentBlockRelative.add(1, 0, 0);
        if (currentBlockRelative.getX()>areaEnd.getX()) {
            currentBlockRelative.add(areaStart.getX()-areaEnd.getX(), 0, 0);
            currentBlockRelative.add(0, 0, 1);
        }
        if (currentBlockRelative.getZ()>areaEnd.getZ()) {
            currentBlockRelative.add(0, 0, areaStart.getZ()-areaEnd.getZ());
            currentBlockRelative.add(0, 1, 0);
        }
        if (currentBlockRelative.getX()>areaEnd.getX()) {
            currentBlockRelative.add(
                areaStart.getX()-areaEnd.getX(), 
                areaStart.getY()-areaEnd.getY(), 
                areaStart.getZ()-areaEnd.getZ()
            );
        }
    }
    public void runCommand(String command) {
        Vector3i cbPosition = usePlacedCommandBlock ? itemPosition : currentBlock();
        bot.client.send(new ServerboundSetCommandBlockPacket(
            cbPosition, 
            command.substring(0, 32767), 
            CommandBlockMode.AUTO, 
            true, 
            false, 
            true)
        );
        if (!cbPosition.equals(itemPosition)) incrementCurrentBlock();
    }
}
