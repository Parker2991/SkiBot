package land.chipmunk.parker2991.skibot;

public class Configuration {

  public ServerOptions server = new ServerOptions();

  public static class ServerOptions {
    public String host;
    public int port;
    public String username;
  }
}