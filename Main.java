// PARTNER NAME: 
// PARTNER NAME: 
// CS111 SECTION #: 
// DATE:

/**
 * Lab 08 - JDN + Parameters and Passing
 * Calculates the Julian Day Number for a given date.
 *
 * @author Your Name
 */
public class Main {

    public static int calcJulianDate(int monthToday, int dayToday, int yearToday) {

        int a = (14 - monthToday) / 12;
        int y = yearToday + 4800 - a;
        int m = monthToday + 12 * a - 3;

        int julianDate = dayToday 
                + (153 * m + 2) / 5
                + (365 * y)
                + y / 4
                - y / 100
                + y / 400
                - 32045;

        return julianDate;
    }

    public static void main(String[] args) {

        // Katherine Johnson's birthday: August 26, 1918
        int result = calcJulianDate(8, 26, 1918);

        System.out.println("Julian Day Number: " + result);

        // Expected output: 2421827
    }
}