package dev.smartfab;

import dev.smartfab.model.Triangle;
import dev.smartfab.parser.StlParserASCII;
import dev.smartfab.service.FilamentEstimatorService;

import java.io.File;
import java.util.List;
import java.util.Locale;

public class App {
    public static void main(String[] args) {
        StlParserASCII parserASCII = new StlParserASCII();
        File path = new File(args.length == 0 ? "src/main/resources/standartBox.stl" : args[0]);

        List<Triangle> list = parserASCII.parseFile(path);
        FilamentEstimatorService.Estimate estimate = new FilamentEstimatorService().estimate(list);
        System.out.printf(Locale.ROOT, "Объём модели %.4f мм³%n", estimate.modelVolumeMm3());
        System.out.printf(Locale.ROOT, "Оценка расхода PLA Basic (P1S) %.4f г%n", estimate.filamentGrams());
    }
}
