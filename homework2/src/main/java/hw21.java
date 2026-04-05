public class hw21 {
    public static boolean checkCondition(int x, int y, int xc, int yc, int rad)
    {
        double result = Math.pow(x - xc, 2) + Math.pow(y - yc, 2);

        if (result <= Math.pow(rad, 2))
            return true;
        return false;
    }

    public static void main(String[] args) {
        int[] center = new int[] { 0, 0 };
        int[] point = new int[] {-2, -3};
        int rad = 5;

        if (checkCondition(point[0], point[1], center[0], center[1], rad))
            System.out.print("Внутри круга");
        else
            System.out.print("Не в кругу");
    }
}
