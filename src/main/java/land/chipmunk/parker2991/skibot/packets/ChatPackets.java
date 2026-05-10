package land.chipmunk.parker2991.skibot.packets;

import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.listeners.Listener;
import net.kyori.adventure.text.Component;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundDisguisedChatPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundPlayerChatPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundSystemChatPacket;

public class ChatPackets implements Listener {
  private SkiBot bot;

  public ChatPackets (SkiBot bot) {
    this.bot = bot;

    bot.listenerManager.addListener(this);
  }

  @Override
  public void packetReceived (Packet packet) {
    if (packet instanceof ClientboundPlayerChatPacket) playerChat((ClientboundPlayerChatPacket) packet);
    else if (packet instanceof ClientboundSystemChatPacket) systemChat((ClientboundSystemChatPacket) packet);
    else if (packet instanceof ClientboundDisguisedChatPacket) disguisedChat((ClientboundDisguisedChatPacket) packet);
  }

  private void playerChat (ClientboundPlayerChatPacket packet) {
    Component unsignedContent = packet.getUnsignedContent();

    for (Listener listener : bot.listenerManager.listeners) {
      listener.playerChatReceived(unsignedContent);
    }
  }

  private void systemChat (ClientboundSystemChatPacket packet) {
    Component message = packet.getContent();

    for (Listener listener : bot.listenerManager.listeners) {
      listener.systemChatReceived(message);
    }
  }

  private void disguisedChat (ClientboundDisguisedChatPacket packet) {
    Component message = packet.getMessage();

    for (Listener listener : bot.listenerManager.listeners) {
      listener.disguisedChatReceived(message);
    }
  }
}