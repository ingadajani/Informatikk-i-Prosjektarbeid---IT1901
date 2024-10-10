package com.json;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import com.core.UserManager;
import com.core.WorkoutSession;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.json.internal.AppModule;

public class AppPersistence {

    private ObjectMapper mapper;

    public AppPersistence() {
        mapper = new ObjectMapper();
        mapper.registerModule(new AppModule());
        mapper.registerModule(new JavaTimeModule());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    // Defensice copy constructor
    public AppPersistence(AppPersistence appPersistence) {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new AppModule());
        this.mapper.registerModule(new JavaTimeModule());
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.filePath = appPersistence.filePath;
    }

    private Path filePath = null;

    public void setSaveFile(String saveFile) {
        this.filePath = Paths.get(System.getProperty("user.home"), saveFile);
    }

    public void setTestFile(Path path) {
        this.filePath = path;
    }

    public Path getFilePath() {
        return filePath;
    }

    public UserManager loadUserManager() throws IOException, IllegalStateException {

        System.out.println("Loading Data . . . ");

        if (filePath == null) {
            throw new IllegalStateException("No file path has been set yet");
        }

        try (Reader reader = new FileReader(filePath.toFile(), StandardCharsets.UTF_8)) {
            return mapper.readValue(reader, UserManager.class);
        }
    }

    public void saveUserManager(UserManager userManager) throws IOException, IllegalStateException {
        if (filePath == null) {
            throw new IllegalStateException("No file path has been set yet");
        }
        try (Writer writer = new FileWriter(filePath.toFile(), StandardCharsets.UTF_8)) {
            mapper.writeValue(writer, userManager);
        }
    }
}
