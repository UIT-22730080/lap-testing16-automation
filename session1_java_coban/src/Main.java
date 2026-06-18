import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
//  LAP TRINH CO BAN
        // 1. KHAI BAO BIEN
        // 2. TOAN TU +,-,*,/,%
        // 3. SO SANH : <, > , = , >=, !=
        //  4. PHEP TOAN NOI DIEU KIEN : &&, ||
        // 5. CONDITION, LOOP
        // 6. FUNCTUION
        // 7. LAP TRINH HUONG DOI TUONG
        // + KE THUA
//        + DONG GOI
//           + TRUU TUONG

        // TOOL AI LUYEN CODE : CHAT GPT, GEMINI, CLAUDE,...
        // NHUNG WEB HOC CO BAN JAVA

        /*
        *
        *
        * */

            System.out.println("Hello Testing 16");

            //2. khai bao bien (variable)
        /*so nguyen : int , long

        * */
        int number1 = 10;
        String str1 = "Testing 16";
        System.out.println(number1);
        System.out.println(str1);

        System.out.println("Hello" + number1);

        // cac phep toan
        int num1 = 10;
        int num2 = 20;

        int sum =  num1 + num2;


        System.out.print("Ket qua cua num1 va num2 la : " +sum);
        // i
        int num5= 39;
        int num6 = 79;
        int multiply = num5 * num6;
        System.out.println("Tich cua cac so la : "+multiply);
        // cac phep toan so sanh : > >= <= !=(Kiem tra khac) !(phu dinh)
        boolean kiemtra1 = num5 > num6;
        System.out.print("ketqua cua num5 va num6 la " + kiemtra1);

        // cac phep toan nay se di chung voi cu phap dieu kien (condition)
        // va vong lap

        int num3 = 6;
        int num4 = 7;
        boolean kiemtra3 = (num1 > num2) && (num2 > num3) && (num3> num4);
        System.out.println("\nkiemtra 3" + kiemtra3);

        // tu duy dev
        /*
        * mo hinh 3 khoi: input + process + output
        * B1 : hay viet testcase ve tinh nang quen mat khau
        * input : nhap email hoac sdt
        * output : testcase 1 : change pass thanh cong + login thanh cong voi pass moi
        * test2 : change pass thanh cong + login voi pass cu/ Expected : fail
        *
        *
        *
        *
        * Bai 1: tinh tong 3 so nguyen nhap tu ban phim
        * input :*/
//        int so1 =10;
//        int so2 = 11;
//        int so3= 12;
//
//        //output
//        int tong = 0;
//
//        // process
//        tong = so1 + so2 + so3;
//        System.out.println("Tong cua 3 so la :"+ tong);

        // Scanner : doi tuong ho tro nhap gia tri tu ban phim

//        //B1 : Tao doi tuong Scanner
        Scanner scan = new Scanner(System.in);
//        System.out.print("Moi ban nhap so1: ");
        int so1 = Integer.parseInt( scan.nextLine()) ;
//
//        System.out.print("Moi ban nhap so2: ");
//        int so2 = scan.nextInt();
//
//        System.out.print("Moi ban nhap so3: ");
//        int so3 = scan.nextInt();
//
//        int tong = so1 + so2 + so3;
//        System.out.println("Tong 3 so la " + tong);

        // b2: nhap ten cua ban/ hay xuat ra noi dung la
        // xin chao <ten>
        System.out.println("Moi ban nhap ten :");
        String name = scan.nextLine();

        System.out.println("Xinn chao " + name);


        // tong ket lai
        // khai bao bien
        // nhap, xuat
        // phep toan + - * / %
        // phep toan so sanh > >= < <= == !=
        // phep noi nhieu dieu kien && ||
        // mo hinh 3 khoi : input / process / output

    }
}