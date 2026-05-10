package land.chipmunk.parker2991.skibot;

import org.cloudburstmc.math.vector.Vector3i;

import land.chipmunk.parker2991.skibot.Configuration.CommandCoreOptions;
import land.chipmunk.parker2991.skibot.Configuration.ServerOptions;

public class Configuration {

  public ServerOptions server = new ServerOptions();
  public CommandCoreOptions core = new CommandCoreOptions();

  public static class ServerOptions {
    public String host;
    public int port;
    public String username;
  }
  public static class CommandCoreOptions {
    public Vector3i areaStart;
    public Vector3i areaEnd;
    public String name;
    public boolean itemRefill;
  }
}