package land.chipmunk.parker2991.skibot;

import land.chipmunk.parker2991.skibot.listeners.Listener;
import land.chipmunk.parker2991.skibot.listeners.ListenerManager;
import land.chipmunk.parker2991.skibot.modules.ChatModule;
import land.chipmunk.parker2991.skibot.modules.CommandCoreModule;
import land.chipmunk.parker2991.skibot.modules.ConsoleModule;
import land.chipmunk.parker2991.skibot.modules.ServerDataModule;
import land.chipmunk.parker2991.skibot.packets.ChatPackets;

import org.cloudburstmc.math.vector.Vector3d;
import org.geysermc.mcprotocollib.network.Session;
import org.geysermc.mcprotocollib.network.event.session.DisconnectedEvent;
import org.geysermc.mcprotocollib.network.event.session.DisconnectingEvent;
import org.geysermc.mcprotocollib.network.event.session.PacketErrorEvent;
import org.geysermc.mcprotocollib.network.event.session.SessionAdapter;
import org.geysermc.mcprotocollib.network.factory.ClientNetworkSessionFactory;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.network.session.ClientNetworkSession;
import org.geysermc.mcprotocollib.protocol.MinecraftProtocol;
import org.geysermc.mcprotocollib.protocol.data.game.entity.player.PositionElement;
import org.geysermc.mcprotocollib.protocol.packet.ingame.clientbound.entity.player.ClientboundPlayerPositionPacket;
import org.geysermc.mcprotocollib.protocol.packet.ingame.serverbound.level.ServerboundAcceptTeleportationPacket;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public class SkiBot extends SessionAdapter {
  public Configuration configuration = new Configuration();

  public ListenerManager listenerManager = new ListenerManager();

  public Configuration.ServerOptions server;

  public ScheduledExecutorService executor = Main.executor;

  public ExecutorService executorService = Main.executorService;

  public ClientNetworkSession client;

  public ChatModule chat;

  public ConsoleModule console;

  public ServerDataModule serverData;

  public CommandCoreModule commandCore;

  public Vector3d position;

  public int sequenceNo = 0;

  public SkiBot (Configuration config) {
    server = config.server;

    createClient(config);

    this.console = new ConsoleModule(this);
  }

  private void loadModules () {
    this.chat = new ChatModule(this);
    this.commandCore = new CommandCoreModule(this);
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
    for (Listener listener : listenerManager.listeners) {
      listener.packetReceived(packet);
    }
    if (packet instanceof final ClientboundPlayerPositionPacket ppospacket){
      final List<PositionElement> relatives = ppospacket.getRelatives();
      this.position = ppospacket.getPosition().add(
        relatives.contains(PositionElement.X) ? this.position.getX() : 0,
        relatives.contains(PositionElement.Y) ? this.position.getY() : 0,
        relatives.contains(PositionElement.Z) ? this.position.getZ() : 0
      );
      session.send(new ServerboundAcceptTeleportationPacket(ppospacket.getId()));
      commandCore.move();
    } 
  }

  @Override
  public void packetError (PacketErrorEvent error) {
    for (Listener listener : listenerManager.listeners) {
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