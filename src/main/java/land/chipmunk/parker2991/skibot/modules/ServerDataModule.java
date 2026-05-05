package land.chipmunk.parker2991.skibot.modules;

import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.listeners.Listener;

import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundCommandSuggestionsPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundCommandsPacket;
import org.jline.console.impl.Builtins.Command;
import org.geysermc.mcprotocollib.protocol.data.game.command.CommandNode;
import org.geysermc.mcprotocollib.protocol.data.game.command.CommandType;
 
import org.geysermc.mcprotocollib.network.packet.Packet;

import java.util.List;
import java.util.ArrayList;

public class ServerDataModule implements Listener {
  private SkiBot bot;

  public List<String> commands = new ArrayList<>();

  private void getServerCommands (ClientboundCommandsPacket packet) {
    CommandNode rootNodes = packet.getNodes()[0];

    for (int nodeIndex : rootNodes.getChildIndices()) {
      CommandNode node = packet.getNodes()[nodeIndex];

      String commandName = node.getName();

      commands.add(commandName);
    }
  }


  @Override
  public void packetReceived (Packet packet) {
    if (packet instanceof ClientboundCommandsPacket) getServerCommands((ClientboundCommandsPacket) packet);
  }

  public ServerDataModule (SkiBot bot) {
    this.bot = bot;

    bot.ListenerManager.addListener(this);
  }
}