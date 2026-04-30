package land.chipmunk.parker2991.skibot.modules;

import land.chipmunk.parker2991.skibot.listeners.Listener;
import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.utility.ComponentUtility;

import org.geysermc.mcprotocollib.network.Session;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundDisguisedChatPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundPlayerChatPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.ClientboundSystemChatPacket;

import net.kyori.adventure.text.Component;

public class ChatModule implements Listener {
  private SkiBot bot;

  private void playerChat (ClientboundPlayerChatPacket packet) {

  }

  private void systemChat (ClientboundSystemChatPacket packet) {

  }

  private void diguisedChat (ClientboundDisguisedChatPacket packet) {

  }

  @Override
  public void packetReceived (Session session, Packet packet) {

  }

  public ChatModule (SkiBot bot) {
    this.bot = bot;

    bot.ListenerManager.addListener(this);
  }
}