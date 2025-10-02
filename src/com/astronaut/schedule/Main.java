package com.astronaut.schedule;

import java.util.Scanner;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    static {
        // simple console logging config
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);
        ConsoleHandler ch = new ConsoleHandler();
        ch.setLevel(Level.INFO);
    }

    public static void printHelp() {
        System.out.println("Commands:");
        System.out.println(" add <title> <start(HH:MM)> <end(HH:MM)> <priority: low|medium|high>");
        System.out.println(" remove <title>");
        System.out.println(" view");
        System.out.println(" complete <title>");
        System.out.println(" help");
        System.out.println(" exit");
    }

    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();
        manager.addObserver(new ConflictNotifier());

        Scanner sc = new Scanner(System.in);
        System.out.println("Astronaut Daily Schedule Organizer - Console");
        printHelp();

        while (true) {
            System.out.print("\n> ");
            String line = sc.nextLine();
            if (line == null) break;
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();
            try {
                switch (cmd) {
                    case "add": {
                        if (parts.length < 2) { System.out.println("Usage: add <title> <start> <end> <priority>"); break; }
                        String[] argsParts = parts[1].split("\\s+",4);
                        if (argsParts.length < 4) { System.out.println("Usage: add <title> <start> <end> <priority>"); break; }
                        String title = argsParts[0];
                        String start = argsParts[1];
                        String end = argsParts[2];
                        String priority = argsParts[3];
                        Task t = TaskFactory.create(title, start, end, priority);
                        manager.addTask(t);
                        System.out.println("Task added successfully.");
                        break;
                    }
                    case "remove": {
                        if (parts.length < 2) { System.out.println("Usage: remove <title>"); break; }
                        String title = parts[1].trim();
                        boolean ok = manager.removeTask(title);
                        if (ok) System.out.println("Task removed successfully.");
                        else System.out.println("Error: Task not found.");
                        break;
                    }
                    case "view": {
                        var list = manager.listTasks();
                        if (list.isEmpty()) { System.out.println("No tasks scheduled for the day."); }
                        else {
                            list.forEach(System.out::println);
                        }
                        break;
                    }
                    case "complete": {
                        if (parts.length < 2) { System.out.println("Usage: complete <title>"); break; }
                        manager.markCompleted(parts[1].trim());
                        System.out.println("Marked completed if task existed.");
                        break;
                    }
                    case "help": printHelp(); break;
                    case "exit": System.out.println("Exiting."); sc.close(); return;
                    default: System.out.println("Unknown command. Type 'help'."); break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
                logger.warning(e.toString());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                logger.severe(e.toString());
            }
        }
    }
}
