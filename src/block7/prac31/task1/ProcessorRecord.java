package block7.prac31.task1;

/**
 * Запись о микропроцессоре из входного файла PROCS.TXT.
 * Формат строки:
 * ключ, название, тактовая частота (ГГц), кеш (Кб), шина (ГГц), SPECint, SPECfp
 */
public class ProcessorRecord {
    public int key;
    public String name;
    public double clockFreq;
    public int cacheSize;
    public double busFreq;
    public int specInt;
    public int specFp;

    public ProcessorRecord(int key, String name, double clockFreq, int cacheSize,
                           double busFreq, int specInt, int specFp) {
        this.key = key;
        this.name = name;
        this.clockFreq = clockFreq;
        this.cacheSize = cacheSize;
        this.busFreq = busFreq;
        this.specInt = specInt;
        this.specFp = specFp;
    }

    /**
     * Разбирает строку из файла PROCS.TXT в объект ProcessorRecord.
     */
    public static ProcessorRecord fromCsvLine(String line) {
        String[] parts = line.split(",");
        int key = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        double clockFreq = Double.parseDouble(parts[2].trim());
        int cacheSize = Integer.parseInt(parts[3].trim());
        double busFreq = Double.parseDouble(parts[4].trim());
        int specInt = Integer.parseInt(parts[5].trim());
        int specFp = Integer.parseInt(parts[6].trim());
        return new ProcessorRecord(key, name, clockFreq, cacheSize, busFreq, specInt, specFp);
    }

    /**
     * Форматирует запись обратно для сохранения в файл PROCS.TXT.
     */
    public String toCsvLine() {
        return key + ", " + name + ", " + clockFreq + ", " + cacheSize + ", "
                + busFreq + ", " + specInt + ", " + specFp;
    }
}
