import java.util.Scanner;
class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n, sum = 0;
        int count = String.valueOf(n).length();

        while(n > 0) {
            int d = n % 10;
            sum += (int)Math.pow(d, count);
            n = n / 10;
        }

        if(temp == sum)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}