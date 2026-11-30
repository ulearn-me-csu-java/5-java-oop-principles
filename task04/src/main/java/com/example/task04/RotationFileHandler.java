package com.example.task04;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class RotationFileHandler implements MessageHandler {
    private final String fileName;
    private final ChronoUnit rotation;
    private final DateTimeFormatter date;

    public RotationFileHandler (String fileName, ChronoUnit rotation){
        this.fileName = fileName;
        this.rotation = rotation;
        this.date = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH");
    }

    @Override
    public void handle(String message) {
        LocalDateTime time = LocalDateTime.now().truncatedTo(rotation);
        String fileName = String.format(this.fileName, time.format(date));
        try (FileWriter writer = new FileWriter(fileName, true)){
            writer.write(message);
        }
        catch (IOException a) {
            throw new RuntimeException(a);
        }

    }
}
