public class LeapYearChecker {
    public static boolean isLeap(int year) {
        if (year % 4 != 0) return false;
        if (year % 100 != 0) return true;
        return year % 400 == 0;
    }

    public static void main(String[] args) {
        int[] years = {1900, 2000, 2004, 2019, 2020};
        for (int y : years) System.out.println(y + " -> " + isLeap(y));
    }
}
