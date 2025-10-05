package dev.alfrendosilalahi.demopicocli.commands;

import picocli.CommandLine;

import java.util.concurrent.Callable;

import static picocli.CommandLine.Command;

@Command(
        name = "test subcommand"
)
public class TestCommand implements Callable<Integer> {

    @CommandLine.Option(
            names = {"-t", "--test"},
            description = "test",
            defaultValue = "TEST"
    )
    private String test;

    @Override
    public Integer call() throws Exception {
        System.out.println("Test Command :: test :: " + test);
        return 0;
    }

}
