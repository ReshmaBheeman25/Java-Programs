import java.util.Scanner;
class Adamnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int square = n * n;
        int rev = 0;

        int temp = n;
        while(temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        int revSquare = rev * rev;
        int r = 0;

        while(revSquare > 0) {
            r = r * 10 + revSquare % 10;
            revSquare /= 10;
        }

        if(square == r)
            System.out.println("Adam Number");
        else
            System.out.println("Not Adam Number");
    }
}