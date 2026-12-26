package pentomino;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public final class PentominoHtmlWriter {
    private PentominoHtmlWriter() {
    }

    /** ブラウザ表示用のファイルと発見順の解を出力する。 */
    public static void write(List<String> solutions) throws IOException {
        Path directory = Path.of("target", "web");
        Files.createDirectories(directory);
        copyWebFiles(directory);
        Path file = directory.resolve("solutions.js");

        StringBuilder result = new StringBuilder("const solutions = [\n");
        for (String solution : solutions) {
            result.append("    \"").append(solution).append("\",\n");
        }
        result.append("];\n");

        Files.writeString(file, result, StandardCharsets.UTF_8);
        System.out.println("ファイル出力完了：" + file.toAbsolutePath());
        System.out.println("HTMLファイル：" + directory.resolve("index.html").toAbsolutePath());
    }

    private static void copyWebFiles(Path directory) throws IOException {
        Path source = Path.of("src", "main", "resources", "web");
        for (String name : List.of("index.html", "style.css", "script.js")) {
            Files.copy(source.resolve(name), directory.resolve(name),
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
