package dev.alfrendosilalahi.demopicocli.commands;

import java.util.concurrent.Callable;

import static picocli.CommandLine.Command;
import static picocli.CommandLine.Option;

@Command(
        name = "example"
)
public class ExampleCommand implements Callable<Integer> {

    @Option(
            names = {"-n", "--name"},
            description = "example name",
            defaultValue = "default name"
    )
    private String name;

    @Override
    public Integer call() throws Exception {
        System.out.println("Example command :: name :: " + name);
        return 0;
    }

}
