

import java.io.*;
import java.util.Scanner;

public class Convert {
	
	//one method	
	public static void convertFile(String filename) throws IOException {
		// make a File obj from filename
		File f = new File(filename);		
		Scanner s = new Scanner(f); 
		
		PrintWriter pw = new PrintWriter("triplog.csv");
		pw.println("Time,Latitude,Longitude");
				
		
		int time = 0; //keep track of time

		//loop through the file
		while (s.hasNextLine()) {
			
			String line = s.nextLine();
			line = line.trim();
			//not + 5 here
			// only keep going of the line contains "lat=" and "lon=" 

			if (line.contains("lat=") && line.contains("lon=")) {
				
				//Latitude		
				int latitudeStart = line.indexOf("lat=\"") + 5;
				int latitudeEnd = line.indexOf("\"", latitudeStart);
				String latitude = line.substring(latitudeStart, latitudeEnd);
				
				latitude = latitude.replace("?", "");
				latitude = latitude.replace(" ", "");
				latitude = latitude.replace("\t", "");

				//Longitude
				int longitudeStart = line.indexOf("lon=\"") + 5;
				int longitudeEnd = line.indexOf("\"", longitudeStart);
				String longitude = line.substring(longitudeStart, longitudeEnd);
				
				longitude = longitude.replace("?", "");
				longitude = longitude.replace(" ", "");
				longitude = longitude.replace("\t", "");
				
				pw.println(time + "," + latitude + "," + longitude);
				time = time + 5; 

			} 
		}
		//close scanner and writer
		s.close(); 
		pw.close();
	}
}
