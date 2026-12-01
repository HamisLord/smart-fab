package dev.smartfab.parser;

import dev.smartfab.model.Triangle;

import java.io.File;
import java.util.List;
// в разработке, будет использоваться для чтения бинарных данных, так как большинство STL файлов находятся именно в таком формате
public class StlBinaryParser implements Parser {
    @Override
    public List<Triangle> parseFile(File file) {
        return List.of();
    }
}
