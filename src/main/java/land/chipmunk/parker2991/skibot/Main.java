package land.chipmunk.parker2991.skibot;

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.constructor.Constructor;

//import org.jline.reader.Completer;
//import org.jline.reader.LineReader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public class Main {
  public final Object obj = new Object();

  public static Configuration config;

  public static ExecutorService executorService = Executors.newFixedThreadPool(
    Runtime.getRuntime().availableProcessors()
  );

  public static ScheduledExecutorService executor = Executors.newScheduledThreadPool(
    Runtime.getRuntime().availableProcessors()
  );

  public Configuration loadConfig() throws IOException {
    final Constructor yamlConfig = new Constructor(Configuration.class, new LoaderOptions());
    final Yaml yaml = new Yaml(yamlConfig);
    final Path configPath = Path.of("config.yml");
    if (!Files.exists(configPath)) {
      System.out.println("Config not found! creating it from the default config");

      InputStream defaultConfig = Main.class.getClassLoader().getResourceAsStream("default_config.yml");
      Files.copy(defaultConfig, Paths.get("config.yml"));
    }

    InputStream configFile = Files.newInputStream(configPath);
    config = yaml.load(configFile);
    return config;
  };

  public void main (String[] args) {
    try {
      config = loadConfig();

      final SkiBot client = new SkiBot(config);

      synchronized(obj) {
        obj.wait();
      };
      
    } catch (Exception error) {
      System.out.println(error.getMessage());
    }
  }
}