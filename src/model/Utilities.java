package model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Utilities {
	public static int DEFAULT_INDENTATION = 3;
	
	public static String spaces(int indentation) {
		String answer = "";

		for (int i = 0; i < indentation; i++) {
			answer += " ";
		}

		return answer;
	}

	public static String defaultSpaces(int times) {
		return spaces(DEFAULT_INDENTATION * times);
	}

	public static void writeToFile(String filename, String data) {
		try {
			boolean append = false;

			BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filename, append));
			bufferedWriter.write(data);

			bufferedWriter.flush();
			bufferedWriter.close();

			System.out.println("Results can be found in file: " + filename);
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
