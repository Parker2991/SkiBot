package land.chipmunk.parker2991.skibot.client;

import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.listeners.*;

import org.geysermc.mcprotocollib.network.event.session.SessionAdapter;
import org.geysermc.mcprotocollib.network.Session;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.network.session.ClientNetworkSession;
import org.geysermc.mcprotocollib.network.event.session.DisconnectingEvent;
import org.geysermc.mcprotocollib.network.event.session.DisconnectedEvent;
import org.geysermc.mcprotocollib.network.event.session.PacketErrorEvent;

public class ClientConnectionPackets extends SessionAdapter {
  private ClientNetworkSession client;

  private SkiBot bot;

  @Override
  public void packetReceived (Session session, Packet packet) {
    for (Listener listener : bot.ListenerManager.listeners) {
      listener.packetReceived(session, packet);
    }
  }

  @Override
  public void packetError (PacketErrorEvent error) {
    for (Listener listener : bot.ListenerManager.listeners) {
      listener.packetError(error);
    }
  }

  @Override
  public void disconnected (DisconnectedEvent event) {
    System.out.println(event.getReason());
  }

  @Override
  public void disconnecting (DisconnectingEvent event) {

  }

  public ClientConnectionPackets (ClientNetworkSession client, SkiBot bot) {
    this.client = client;
    this.bot = bot;
  }
}