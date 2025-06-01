package Application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Program {

	public static void main(String[] args) throws ParseException {
		SimpleDateFormat sdk = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdk2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		//Data com horario atual
		Date x1 = new Date();
		
		// Data com horario
		Date x2 = new Date(System.currentTimeMillis());
		
		Date x3 = new Date(0L);
		Date x4 = new Date(1000L * 60L * 60L * 5L);
		
		Date y1 = sdk.parse("01/05/2025");
		Date y2 = sdk2.parse("01/05/2025 19:36:25");
		
		System.out.println(sdk.format(y1));
		System.out.println(sdk2.format(y2));
		System.out.println(sdk.format(x1));
		System.out.println(sdk2.format(x2));
		System.out.println(sdk2.format(x3));
		System.out.println(sdk2.format(x4));
		
	}

}
