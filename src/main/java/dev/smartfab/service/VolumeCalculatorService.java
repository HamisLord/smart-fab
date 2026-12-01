package dev.smartfab.service;

import dev.smartfab.model.Point3d;
import dev.smartfab.model.Triangle;

import java.util.List;

// калькулятор объема модели
public class VolumeCalculatorService {

    public double calculateVolume(List<Triangle> triangles) {
        if (triangles.isEmpty()) {
            return 0.0;
        }

        Point3d origin = triangles.getFirst().pointA();
        double sixTimesVolume = 0.0;

        for (Triangle triangle : triangles) {
            sixTimesVolume += signedDeterminant(triangle, origin);
        }

        return Math.abs(sixTimesVolume) / 6.0;
    }

    private static double signedDeterminant(Triangle triangle, Point3d origin) {
        Point3d a = triangle.pointA();
        Point3d b = triangle.pointB();
        Point3d c = triangle.pointC();

        double ax = a.x() - origin.x();
        double ay = a.y() - origin.y();
        double az = a.z() - origin.z();
        double bx = b.x() - origin.x();
        double by = b.y() - origin.y();
        double bz = b.z() - origin.z();
        double cx = c.x() - origin.x();
        double cy = c.y() - origin.y();
        double cz = c.z() - origin.z();

        double crossX = by * cz - bz * cy;
        double crossY = bz * cx - bx * cz;
        double crossZ = bx * cy - by * cx;

        return ax * crossX + ay * crossY + az * crossZ;
    }
}