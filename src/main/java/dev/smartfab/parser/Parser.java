package dev.smartfab.parser;
import dev.smartfab.model.Triangle;

import java.io.File;
import java.util.List;

public interface Parser {
    List<Triangle> parseFile(File file);

}
