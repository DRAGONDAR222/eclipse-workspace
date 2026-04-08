package project.dataExport;

import java.util.List;

public class CsvExporter implements DataExport{
    private static CsvExporter instance;

    private CsvExporter() {}

    public static CsvExporter getInstance() {
        if (instance == null) {
            instance = new CsvExporter();
        }
        return instance;
    }

	@Override
	public String getMime() {
		return "text/csv";
	}
	
    @Override
    public String format(List<String> data) {
        return String.join(",", data);
    }

}
