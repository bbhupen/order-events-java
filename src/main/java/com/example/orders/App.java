package com.example.orders;

import com.example.orders.core.*;

import java.io.IOException;
import java.util.List;

public class App {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java -jar app.jar <events-file-path>");
            System.exit(1);
        }

        String eventsFile = args[0];
        EventLoader loader = new EventLoader();
        EventProcessor processor = new EventProcessor();

        // Attach observers
        processor.addObserver(new LoggerObserver());
        processor.addObserver(new AlertObserver());

        try {
            List<Event> events = loader.loadEvents(eventsFile);

            System.out.println("Loaded " + events.size() + " events.");

            processor.processEvents(events);

            System.out.println("Processing completed.");

        } catch (IOException e) {
            System.out.println("Error reading events file: " + e.getMessage());
        }
    }
}
