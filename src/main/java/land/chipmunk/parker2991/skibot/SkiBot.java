package land.chipmunk.parker2991.skibot;

import land.chipmunk.parker2991.skibot.client.CreateClient;
import land.chipmunk.parker2991.skibot.listeners.ListenerManager;
import land.chipmunk.parker2991.skibot.modules.*;

import org.geysermc.mcprotocollib.network.session.ClientNetworkSession;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class SkiBot {
  public ListenerManager ListenerManager = new ListenerManager();

  public Configuration.ServerOptions server;

  public ScheduledExecutorService executor = Main.executor;

  public ExecutorService executorService = Main.executorService;

  public ClientNetworkSession client;

  public ChatModule chat;

  public SkiBot (Configuration config) {
    server = config.server;

    client = new CreateClient(config, this).client;
  }
}
