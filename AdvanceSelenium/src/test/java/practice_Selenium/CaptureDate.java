package practice_Selenium;


	import java.text.SimpleDateFormat;
	import java.time.LocalDate;
	import java.time.format.DateTimeFormatter;
	import java.util.Date;

	public class CaptureDate {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			/* 1st step
			 * Date date=new Date();
			 System.out.println(date);
			 
			 //customize date format
			 SimpleDateFormat CustDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
			 String date1 = CustDate.format(date);
			 System.out.println(date1);*/
			//2nd step
			LocalDate date=LocalDate.now();
			LocalDate futureDate = date.plusMonths(3);//will give date after 3months
			LocalDate prevDate = date.plusDays(-3);//will give the date before 3days
			System.out.println(prevDate);
			System.out.println(futureDate);
			DateTimeFormatter d=DateTimeFormatter.ofPattern("dd-MM-yyyy");
			System.out.println(d.format(date));
			
			
			
		}

	
}
