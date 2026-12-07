package block7.prac31.task1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Утилита чтения и записи таблицы микропроцессоров в файл PROCS.TXT.
 */
public class ProcsFileManager {

    public static void loadIntoTree(String filePath, TwoThreeTree tree) throws IOException {
        File file = new File(filePath);
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    tree.insert(ProcessorRecord.fromCsvLine(line));
                }
            }
        }
    }

    public static void saveFromTree(String filePath, TwoThreeTree tree) throws IOException {
        List<ProcessorRecord> records = tree.getAllRecords();
        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            for (ProcessorRecord rec : records) {
                pw.println(rec.toCsvLine());
            }
        }
    }
}
