/*
* File: HistoryFileTest.java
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
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HistoryFileTest {

    private Path tempFolder;
    private Path file;

    @BeforeMethod
    public void createTempFolder() throws IOException {
        tempFolder = Files.createTempDirectory("gula-test");
        file = tempFolder.resolve("alma").resolve("elozmenyek.csv");
    }

    @AfterMethod
    public void deleteTempFolder() throws IOException {
        try (Stream<Path> paths = Files.walk(tempFolder)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.delete(path);
            }
        }
    }

    @Test
    public void missingFileGivesEmptyList() throws IOException {
        Assert.assertTrue(new HistoryFile(file).load().isEmpty());
    }

    @Test
    public void savedCalculationsLoadBack() throws IOException {
        List<Calculation> saved = List.of(
                new Calculation(new Pyramid(3, 4), LengthUnit.CM),
                new Calculation(new Pyramid(2.5, 0.75), LengthUnit.M));
        HistoryFile historyFile = new HistoryFile(file);
        historyFile.save(saved);
        Assert.assertEquals(historyFile.load(), saved);
    }

    @Test
    public void fileIsExcelFriendlyCsv() throws IOException {
        new HistoryFile(file).save(List.of(new Calculation(new Pyramid(3, 4), LengthUnit.CM)));
        Assert.assertEquals(Files.readAllLines(file, StandardCharsets.UTF_8),
                List.of("oldal;magassag;mertekegyseg;terfogat", "3,0;4,0;cm;12,0"));
    }

    @Test
    public void badLinesAreSkipped() throws IOException {
        Files.createDirectories(file.getParent());
        Files.write(file, List.of(
                "oldal;magassag;mertekegyseg;terfogat",
                "3,0;4,0;cm;12,0",
                "abc;4;cm;0",
                "3;4;inch;0",
                "0;4;cm;0",
                "NaN;4;cm;0",
                "3;4;cm",
                ""), StandardCharsets.UTF_8);
        Assert.assertEquals(new HistoryFile(file).load(),
                List.of(new Calculation(new Pyramid(3, 4), LengthUnit.CM)));
    }

    @Test
    public void volumeInFileIsIgnoredOnLoad() throws IOException {
        Files.createDirectories(file.getParent());
        Files.write(file, List.of("3;4;cm;999"), StandardCharsets.UTF_8);
        Assert.assertEquals(new HistoryFile(file).load().get(0).volume(), 12.0, 1e-9);
    }

}
