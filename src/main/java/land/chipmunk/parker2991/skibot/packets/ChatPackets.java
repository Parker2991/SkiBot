package land.chipmunk.parker2991.skibot.packets;

import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.listeners.*;
import land.chipmunk.parker2991.skibot.utility.ComponentUtility;

import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundPlayerChatPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundDisguisedChatPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundSystemChatPacket;

import net.kyori.adventure.text.Component;

public class ChatPackets implements Listener {
  private SkiBot bot;

  @Override
  public void packetReceived (Packet packet) {
    if (packet instanceof ClientboundPlayerChatPacket) playerChat((ClientboundPlayerChatPacket) packet);
    else if (packet instanceof ClientboundSystemChatPacket) systemChat((ClientboundSystemChatPacket) packet);
    else if (packet instanceof ClientboundDisguisedChatPacket) disguisedChat((ClientboundDisguisedChatPacket) packet);
  }

  private void playerChat (ClientboundPlayerChatPacket packet) {
    Component unsignedContent = packet.getUnsignedContent();

    for (Listener listener : bot.ListenerManager.listeners) {
      listener.playerChatReceived(unsignedContent);
    }
  }

  private void systemChat (ClientboundSystemChatPacket packet) {
    Component message = packet.getContent();

    for (Listener listener : bot.ListenerManager.listeners) {
      listener.systemChatReceived(message);
    }
  }

  private void disguisedChat (ClientboundDisguisedChatPacket packet) {
    Component message = packet.getMessage();

    for (Listener listener : bot.ListenerManager.listeners) {
      listener.disguisedChatReceived(message);
    }
  }

  public ChatPackets (SkiBot bot) {
    this.bot = bot;

    bot.ListenerManager.addListener(this);
  }
}