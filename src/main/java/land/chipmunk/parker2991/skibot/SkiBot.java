package land.chipmunk.parker2991.skibot;

import land.chipmunk.parker2991.skibot.listeners.Listener;
import land.chipmunk.parker2991.skibot.listeners.ListenerManager;
import land.chipmunk.parker2991.skibot.modules.ChatModule;
import land.chipmunk.parker2991.skibot.modules.ConsoleModule;
import land.chipmunk.parker2991.skibot.modules.ServerDataModule;
import land.chipmunk.parker2991.skibot.packets.ChatPackets;
import org.geysermc.mcprotocollib.network.Session;
import org.geysermc.mcprotocollib.network.event.session.DisconnectedEvent;
import org.geysermc.mcprotocollib.network.event.session.DisconnectingEvent;
import org.geysermc.mcprotocollib.network.event.session.PacketErrorEvent;
import org.geysermc.mcprotocollib.network.event.session.SessionAdapter;
import org.geysermc.mcprotocollib.network.factory.ClientNetworkSessionFactory;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.network.session.ClientNetworkSession;
import org.geysermc.mcprotocollib.protocol.MinecraftProtocol;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public class SkiBot extends SessionAdapter {
  public ListenerManager ListenerManager = new ListenerManager();

  public Configuration.ServerOptions server;

  public ScheduledExecutorService executor = Main.executor;

  public ExecutorService executorService = Main.executorService;

  public ClientNetworkSession client;

  public ChatModule chat;

  public ConsoleModule console;

  public ServerDataModule serverData;

  public SkiBot (Configuration config) {
    server = config.server;

    createClient(config);

    this.console = new ConsoleModule(this);
  }

  private void loadModules () {
    this.chat = new ChatModule(this);
  }

  private void loadPacketClasses () {
    new ChatPackets(this);
    this.serverData = new ServerDataModule(this);
  }

  private void createClient (Configuration config) {
    Configuration.ServerOptions server = config.server;
    MinecraftProtocol protocol = new MinecraftProtocol(server.username);

    client = ClientNetworkSessionFactory.factory()
               .setAddress(
                 server.host,
                 server.port
               )
               .setProtocol(protocol)
               .create();

    client.addListener(this);

    client.connect(false);

    loadPacketClasses();

    loadModules();
  }

  ;

  @Override
  public void packetReceived (Session session, Packet packet) {
    for (Listener listener : ListenerManager.listeners) {
      listener.packetReceived(packet);
    }
  }

  @Override
  public void packetError (PacketErrorEvent error) {
    for (Listener listener : ListenerManager.listeners) {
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
}