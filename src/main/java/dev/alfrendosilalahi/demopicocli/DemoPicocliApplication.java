package dev.alfrendosilalahi.demopicocli;

import dev.alfrendosilalahi.demopicocli.commands.ExampleCommand;
import dev.alfrendosilalahi.demopicocli.commands.TestCommand;
import picocli.CommandLine;

import java.util.concurrent.Callable;

import static picocli.CommandLine.Command;

@Command(
        name = "main command",
        subcommands = {
                ExampleCommand.class,
                TestCommand.class
        }
)
public class DemoPicocliApplication implements Callable<Integer> {

    public static void main(String[] args) {
        int exitCode = new CommandLine(new DemoPicocliApplication()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() throws Exception {
        return 0;
    }
}
