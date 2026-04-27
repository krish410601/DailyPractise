package timepack;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class TimeDate {
	public static void main(String[] args) {

//	date formatter
		
		//LocalDate  date = LocalDate.now();
		
//		System.out.println(date);
//		
//		DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG);
//		
//		
//			System.out.println(date.format(formatter));
//			
//			
//			DateTimeFormatter myformat =DateTimeFormatter.ofPattern("dd/MM/yyyy");
//			
//				
//			String str =date.format(myformat);
//			
//				System.out.println(str);
//			
//				String  mydate = "12/09/2020";
//
//				
//					LocalDate d2 =LocalDate.parse(mydate, myformat);
//				
//				System.out.println(d2.format(formatter));
	//some pre defined methods for date
//		LocalDate bd=LocalDate.of(2002,04,18);
//		System.out.println(bd);
//		System.out.println(bd.getDayOfYear());
//		System.out.println(bd.getDayOfMonth());
//		DateTimeFormatter myformat =DateTimeFormatter.ofPattern("dd/MM/yyyy");
//		System.out.println(bd.format(myformat));
//		System.out.println(bd.getYear());
//		System.out.println(bd.hashCode());
//		System.out.println(bd.plusDays(365));
//		System.out.println(bd.isLeapYear());
		
		//time functions
		LocalTime time =	LocalTime.now();
		
		System.out.println(time.getHour());
		System.out.println(time.getMinute());
		System.out.println(time.getSecond());
		
		
		//combo of date and time
		LocalDateTime dt=LocalDateTime.now();
		System.out.println(dt);
		System.out.println(dt.getHour());
		System.out.println(dt.getDayOfMonth());
		System.out.println(dt.getSecond());
		ZonedDateTime zdt=ZonedDateTime.now();
		System.out.println(zdt);
		ZonedDateTime zdt1=ZonedDateTime.of(dt, ZoneId.of("Australia/Sydney"));
		System.out.println(zdt1.getHour());
		
		
	}
}
