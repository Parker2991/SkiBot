package land.chipmunk.parker2991.skibot.client;

import land.chipmunk.parker2991.skibot.Configuration;
import land.chipmunk.parker2991.skibot.SkiBot;
import land.chipmunk.parker2991.skibot.modules.*;

import org.geysermc.mcprotocollib.protocol.MinecraftProtocol;
import org.geysermc.mcprotocollib.network.session.ClientNetworkSession;
import org.geysermc.mcprotocollib.network.factory.ClientNetworkSessionFactory;

public class CreateClient {
  private SkiBot bot;

  public ClientNetworkSession client;

  private void loadModules () {
    bot.chat = new ChatModule(bot);
  }

  public CreateClient (Configuration config, SkiBot bot) {
    this.bot = bot;
    this.client = Client(config, bot); 
    this.loadModules();
  }

  public ClientNetworkSession Client (Configuration config, SkiBot bot) {
    Configuration.ServerOptions server = config.server;
    MinecraftProtocol protocol = new MinecraftProtocol(server.username);

    ClientNetworkSession client = ClientNetworkSessionFactory.factory()
      .setAddress(
        server.host,
        server.port
      )
      .setProtocol(protocol)
      .create();
    
    client.connect(false);

    client.addListener(new ClientConnectionPackets(client, bot));

    return client;
  }
}