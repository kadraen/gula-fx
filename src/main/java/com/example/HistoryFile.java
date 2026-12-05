/*
* File: HistoryFile.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HistoryFile {

    private static final String HEADER = "oldal;magassag;mertekegyseg;terfogat";
    private static final String SEPARATOR = ";";

    private final Path path;

    public HistoryFile(Path path) {
        this.path = path;
    }

    public static Path defaultPath() {
        return Path.of(System.getProperty("user.home"), ".gula", "elozmenyek.csv");
    }

    public Path getPath() {
        return path;
    }

    public List<Calculation> load() throws IOException {
        List<Calculation> calculations = new ArrayList<>();
        if (Files.notExists(path)) {
            return calculations;
        }
        for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            parseLine(line).ifPresent(calculations::add);
        }
        return calculations;
    }

    public void save(List<Calculation> calculations) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (Calculation calculation : calculations) {
            lines.add(toLine(calculation));
        }
        Files.createDirectories(path.getParent());
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    static String toLine(Calculation calculation) {
        return String.join(SEPARATOR,
                toText(calculation.pyramid().side()),
                toText(calculation.pyramid().height()),
                calculation.unit().symbol(),
                toText(calculation.volume()));
    }

    static Optional<Calculation> parseLine(String line) {
        String[] parts = line.split(SEPARATOR, -1);
        if (parts.length != 4) {
            return Optional.empty();
        }
        try {
            Pyramid pyramid = new Pyramid(toNumber(parts[0]), toNumber(parts[1]));
            return Optional.of(new Calculation(pyramid, LengthUnit.fromSymbol(parts[2].trim())));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    private static String toText(double value) {
        return Double.toString(value).replace('.', ',');
    }

    private static double toNumber(String text) {
        return Double.parseDouble(text.trim().replace(',', '.'));
    }

}
