package Application;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Program {

	public static void main(String[] args) {
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		LocalDate d01 = LocalDate.now();
		LocalDateTime d02 = LocalDateTime.now();
		Instant d03 = Instant.now();
		LocalDate d04 = LocalDate.parse("2025-04-27");
		LocalDateTime d05 = LocalDateTime.parse("2025-04-27T17:25");
		LocalDate d06 = LocalDate.parse("27/04/2025", fmt1);
		LocalDate d07 = LocalDate.parse("27/04/2025", fmt2);
		

		System.out.println("D01 = " + d01);
		System.out.println("D02 = " + d02);
		System.out.println("D03 = " + d03);
		System.out.println("D04 = " + d04);
		System.out.println("D05 = " + d05);
		System.out.println("d06 = " + d06);
		System.out.println("d07 = " + d07.format(fmt2));
	}

}
