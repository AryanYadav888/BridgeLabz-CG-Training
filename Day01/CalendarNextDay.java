package Day01;

public class CalendarNextDay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int[] days = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        // Check leap year
        if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
            days[1] = 29;
        }

        // Calculate next date
        if (day < days[month - 1]) {
            day++;
        } else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        System.out.printf("%02d-%02d-%04d", day, month, year);
    }
}
