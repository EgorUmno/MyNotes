package com.example.project01.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;

public class DiaryStorage {
    private static final String ROOT_PATH = "S:/MyNotes/DiaryStorage";

    public void ensureRootExists() {
        Path root = Path.of(ROOT_PATH);
        if(!Files.exists(root)) {
            //Files.createDirectories(root);
        }
        for(int i = 0; i < getFiles(root).size(); i++) {
            System.out.println(getFiles(root).get(i));
        }
    }

    public List<Path> getFiles(Path root) {

        try (Stream<Path> stream = Files.list(root)) {
            return stream.toList();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}