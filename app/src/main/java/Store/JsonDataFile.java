package Store;

import JDecode.LoadFile;
import JDecode.Parser;
import JDecode.dictionary;

final class JsonDataFile {

    private JsonDataFile() {
    }

    static dictionary read(String filePath) {
        dictionary data = new dictionary();
        new Parser(LoadFile.load(filePath), data).parse();
        return data;
    }
}
