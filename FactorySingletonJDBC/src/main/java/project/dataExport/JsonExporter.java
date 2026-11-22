package project.dataExport;

import java.util.List;

public class JsonExporter implements DataExport {
    private static JsonExporter instance;

    private JsonExporter() {}

    public static JsonExporter getInstance() {
        if (instance == null) {
            instance = new JsonExporter();
        }
        return instance;
    }

	@Override
	public String getMime() {
		return "application/json";
	}

    @Override
    public String format(List<String> data) {

        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (int i = 0; i < data.size(); i++) {
            sb.append("  \"").append(data.get(i)).append("\"");
            if (i < data.size() - 1) sb.append(",");
            sb.append("\n");
        }

        sb.append("]");
        return sb.toString();
    }
}
