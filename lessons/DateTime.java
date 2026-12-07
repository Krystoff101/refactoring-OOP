package lessons;


import java.time.LocalDateTime;


public class DateTime {
    public static void main(String[] args) {

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

        LocalDateTime dateTime1 = LocalDateTime.of(2025, 11,25,12,30,50);//custom DateTime(yyy:MM:dd:hours:minutes:seconds)
        LocalDateTime datesTime2 = LocalDateTime.of(2025, 11,25,12,30,50);

        if(dateTime1.isBefore(datesTime2)) {

            System.out.println(dateTime1 + " is earlier than " + datesTime2);
        }
        else if(dateTime1.isAfter(datesTime2)){
            System.out.println(dateTime1 + " is later than " + datesTime2);

        }
        else if(dateTime1.isEqual(datesTime2)){
            System.out.println(dateTime1 + " is equal to " + datesTime2);

        }

       /*

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");// for DateTime formatting
         String newDateTime = dateTime.format(formatter);
        System.out.println(newDateTime);
        */


    }
}
/*
How to work with DATES & TIMES using java
(LocalDate, LocalTime, LocalDateTime, UTC timestamp)
 */