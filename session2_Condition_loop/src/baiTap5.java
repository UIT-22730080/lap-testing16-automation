import java.util.Scanner;

public class baiTap5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap vao so thu nhat: ");
        int a = sc.nextInt();
        System.out.println("Nhap vao so thu hai: ");
        int b = sc.nextInt();
        System.out.println("Nhap vao so thu ba: ");
        int c = sc.nextInt();

        int max = a;
        if (b > max){
            max =b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println("So lon nhat la " + max);

        //
    }
}
