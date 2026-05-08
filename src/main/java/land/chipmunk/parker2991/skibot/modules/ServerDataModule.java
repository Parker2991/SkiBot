package land.chipmunk.parker2991.skibot.modules;

import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.listeners.Listener;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.protocol.data.game.command.CommandNode;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundCommandsPacket;

import java.util.ArrayList;
import java.util.List;

public class ServerDataModule implements Listener {
  public List<String> commands = new ArrayList<>();
  private SkiBot bot;

  public ServerDataModule (SkiBot bot) {
    this.bot = bot;

    bot.ListenerManager.addListener(this);
  }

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
}