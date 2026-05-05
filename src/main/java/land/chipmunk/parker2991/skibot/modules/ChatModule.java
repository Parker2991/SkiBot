package land.chipmunk.parker2991.skibot.modules;

import land.chipmunk.parker2991.skibot.SkiBot;

import java.util.BitSet;
import java.time.Instant;

import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.ServerboundChatCommandPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.ServerboundChatPacket;

public class ChatModule {
  private SkiBot bot;

  public void message (String message) {
    bot.client.send(
      new ServerboundChatPacket(
        message,
        Instant.now().toEpochMilli(),
        0,
        null,
        0,
        new BitSet(),
        0
      )
    );
  }

  public void command (String command) {
    bot.client.send(
      new ServerboundChatCommandPacket(
        command
      )
    );
  }
  
  public ChatModule (SkiBot bot) {
    this.bot = bot;
  }
}