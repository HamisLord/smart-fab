package dev.smartfab.service;

import dev.smartfab.parser.StlParserASCII;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FilamentEstimatorServiceTest {
    private final FilamentEstimatorService estimator = new FilamentEstimatorService();

    @Test
    void estimatesWallsAndInfillForBox() {
        var triangles = new StlParserASCII().parseFile(new File("src/test/resources/box-2x3x4.stl"));

        var estimate = estimator.estimate(triangles);

        assertEquals(24.0, estimate.modelVolumeMm3(), 1e-9);
        assertEquals(0.02893130304, estimate.filamentGrams(), 1e-9);
    }

    @Test
    void rejectsEmptyModel() {
        assertThrows(IllegalArgumentException.class, () -> estimator.estimate(List.of()));
    }
}
