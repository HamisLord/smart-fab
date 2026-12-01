package dev.smartfab.service;

import dev.smartfab.model.Point3d;
import dev.smartfab.model.Triangle;

import java.util.List;

// считает уже конкретно затраты пластика конкретно на имеющейся тестовой модели, в будущем возможно добавление пользовательских настроек
public class FilamentEstimatorService {

    // Bambu Studio 0.20 mm Standard for the P1S with a 0.4 mm nozzle and PLA Basic.
    private static final double PLA_DENSITY_GRAMS_PER_CM3 = 1.24;
    private static final double INFILL_FRACTION = 0.15;
    private static final double WALL_THICKNESS_MM = 0.42 + 0.45;
    private static final double LAYER_HEIGHT_MM = 0.20;
    private static final double TOP_AND_BOTTOM_THICKNESS_MM = (5 + 3) * LAYER_HEIGHT_MM;

    private final VolumeCalculatorService volumeCalculator = new VolumeCalculatorService();

    public Estimate estimate(List<Triangle> triangles) {
        double volumeMm3 = volumeCalculator.calculateVolume(triangles);
        if (!Double.isFinite(volumeMm3) || volumeMm3 <= 0.0) {
            throw new IllegalArgumentException("Модель должна иметь конечный положительный объём.");
        }

        double projectedAreaX = 0.0;
        double projectedAreaY = 0.0;
        double projectedAreaZ = 0.0;

        for (Triangle triangle : triangles) {
            Point3d a = triangle.pointA();
            Point3d b = triangle.pointB();
            Point3d c = triangle.pointC();
            double ux = b.x() - a.x();
            double uy = b.y() - a.y();
            double uz = b.z() - a.z();
            double vx = c.x() - a.x();
            double vy = c.y() - a.y();
            double vz = c.z() - a.z();

            projectedAreaX += Math.abs(uy * vz - uz * vy) / 4.0;
            projectedAreaY += Math.abs(uz * vx - ux * vz) / 4.0;
            projectedAreaZ += Math.abs(ux * vy - uy * vx) / 4.0;
        }

        double coreFractionX = Math.max(0.0, 1.0 - projectedAreaX * (2 * WALL_THICKNESS_MM) / volumeMm3);
        double coreFractionY = Math.max(0.0, 1.0 - projectedAreaY * (2 * WALL_THICKNESS_MM) / volumeMm3);
        double coreFractionZ = Math.max(0.0, 1.0 - projectedAreaZ * TOP_AND_BOTTOM_THICKNESS_MM / volumeMm3);
        double coreVolumeMm3 = volumeMm3 * coreFractionX * coreFractionY * coreFractionZ;
        double plasticVolumeMm3 = (volumeMm3 - coreVolumeMm3) + coreVolumeMm3 * INFILL_FRACTION;
        double filamentGrams = plasticVolumeMm3 / 1000.0 * PLA_DENSITY_GRAMS_PER_CM3;

        return new Estimate(volumeMm3, filamentGrams);
    }

    public record Estimate(double modelVolumeMm3, double filamentGrams) {
    }
}
