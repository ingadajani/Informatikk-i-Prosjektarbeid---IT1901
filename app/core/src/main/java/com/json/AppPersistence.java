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
import java.util.List;

import com.core.Exercise;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.WorkoutSet;
import com.core.enums.Force;
import com.core.enums.Intensity;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
import com.core.enums.Type;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.json.internal.AppModule;

public class AppPersistence {

    private ObjectMapper mapper;

    public AppPersistence() {
        mapper = new ObjectMapper();
        mapper.registerModule(new AppModule());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    private Path filePath = null;

    public void setSaveFile(String saveFile) {
        this.filePath = Paths.get(System.getProperty("user.home"), saveFile);
    }

    public Path getFilePath() {
        return filePath;
    }

    public UserManager loadUserManager() throws IOException, IllegalStateException {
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
