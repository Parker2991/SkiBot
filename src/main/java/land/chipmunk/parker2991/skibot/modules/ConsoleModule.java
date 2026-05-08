package land.chipmunk.parker2991.skibot.modules;

import land.chipmunk.parker2991.skibot.SkiBot;
import org.jline.reader.*;
import org.jline.reader.impl.completer.AggregateCompleter;
import org.jline.widget.AutosuggestionWidgets;

import java.util.ArrayList;
import java.util.List;

public class ConsoleModule implements Completer {
  public LineReader reader;
  public List<String> commands = new ArrayList<>();
  private SkiBot bot;

  public ConsoleModule (SkiBot bot) {
    this.bot = bot;

    this.reader = LineReaderBuilder.builder()
                    .completer(new AggregateCompleter(this))
                    .option(LineReader.Option.AUTO_LIST, true)
                    .option(LineReader.Option.CASE_INSENSITIVE_SEARCH, false)
                    .build();

    AutosuggestionWidgets autosuggestionWidgets = new AutosuggestionWidgets(reader);

    autosuggestionWidgets.enable();

    bot.executorService.submit(() -> {
      while (true) {
        String line = null;

        line = reader.readLine("> ");

        handleMessages(line);
      }
    });
  }

  private void addCompletions () {
    for (String command : bot.serverData.commands) {
      commands.add(command);
    }
  }

  private List<Candidate> findMinecraftCommand (String args) {
    // borrowed this variable from chomens and made it a function
    final List<Candidate> commandName = bot.serverData.commands
                                          .stream()
                                          .filter((eachCommand) -> eachCommand.startsWith(args))
                                          .map((eachCommand) -> new Candidate("/" + eachCommand))
                                          .toList();

    return commandName;
  }

  @Override
  public void complete (LineReader reader, ParsedLine line, List<Candidate> candidates) {
    String message = line.line();

    if (message.startsWith("/")) {
      String[] splitArguments = message.substring(1).split(" ");

      String commandArgs = splitArguments[0];

      candidates.addAll(findMinecraftCommand(commandArgs));
    }
  }

  public void handleMessages (String line) {
    if (line.startsWith("/")) {
      bot.chat.command(line.substring(1));
    }

    bot.chat.message(line);
  }
}