package project.dataExport;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public interface DataExport {

	public default void export(List<String> data, String fileName) {
		try {
			BufferedWriter bf =
			new BufferedWriter(new FileWriter(fileName,true));
			bf.write(format(data));
			bf.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public abstract String format(List<String> data);
	public abstract String getMime();
}
