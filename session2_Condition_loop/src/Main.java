import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1. condition statenment
        // bai 1 kiem tra so duong hay la so am

        // input : nhap number tu ban phim
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so");
        int number = Integer.parseInt(sc.nextLine());


        // output : so am hoac so duong
        if (number >= 0) {
            System.out.println("So ban nhap vao la so duong");
        } else {
            System.out.println("So ban nhap vao la so am");
        }

        // Bai 2: kiem tra so chan, so le
        if (number % 2 == 0) {
            System.out.println("Day la so chan");
        } else {
            System.out.println("Day la so le");
        }


        // bai 3 : xep loai diem hoc sinh
        // 9-10 xuat sac --- 9
        // 8-<9 - Gioi
        // 6.5 - Kha
        // 5-6.5 Trung binh
        // duoi 5 - yeu

        // trong khoang <0, >10 - loi
        // khong phai la so - loi
        // 9 - Xuat sac
        // 8 - Gioi
        // 6.5 -> Kha
        // 5 -> Trung binh
        // 4.5 -> yeu
        System.out.println("Moi ban nhap diem");
        float diem = sc.nextFloat();
        if((diem < 0) || (diem>10)){
            System.out.println("Diem bi sau, vui long nhap lai");
        }
        // diem >=9 va diem <= 10
        if ((diem >=9) && (diem <=10)){
            System.out.println("Xuat sac");
        } else if ((8 <= diem) && (diem < 9)) {
            System.out.println("Gioi");
        } else if ((diem >=6.5) && (diem < 8)) {
            System.out.println("Kha");
        } else if ((diem >=5) && (diem <6.5)) {
            System.out.println("Trung binh");
        }else {
            System.out.println("Yeu");
        }

        // bai 3 : kiem tra dang nhap
        // dung username va password --> dang nhap thanh cong
        // nguoc lai -> dang nhap that bai
        // user name = admin
        // psw = 123456
        // status : active

        // case1 : empty username hoac pass, hoac empty ca 2
        // case2 : nhap sai username
        // case3 : nhap sai pass
        // case4 : status active / deactive
        // case5 : dung ca 3 dieu kien. usename/pass/active
        String usename = "    ";
        String password = "    ";
        boolean isActive = true;

        // kiem tra empty
        if (usename.isEmpty() || password.isEmpty()){
            System.out.println("Loi: Tai khoan hoac mat khau khong duoc de trong");
        } else if (!isActive) {
            // !isActive tuc la Status khong phai la Active
            System.out.println("Loi: Tai khoan da bi khoa");
        } else if (usename.equals("admin") == false || password.equals("123456") == false) {
            System.out.println("Loi: Tai khoan hoac mat khau khong dung");
        }else{
            System.out.print("dang nhap thanh cong");
        }

        // performance test
        // jmester
        // loadtest
        //spike test - test mot so luong user cuc ki lon


        // Bai 4 :Tinh tien ve theo do tuoi va loai ve
        // input
        // tuoi, loai ve
        // tre em < 12 tuoi - mien phi
        // nguoi cao tuoi (>=60 ) : 50k (cho tat ca loai ve)
        // nguoi lon con lai:
        //   ve  VIP - 200k
        //  Thuong - 150k

        // case1 : 11, VIP -> FREE
        // case2: 65 - VIP - 50k
        // case3 : 20 , VIP - 200k
        // case4 : 20, thuong - 150

        double age = 11;
        double tienVe;
        String loaiVe = "VIP";

        if (age < 12){
            tienVe = 0;
        } else if (age >=60) {
            tienVe = 50000;
        }else {
            if(loaiVe.equalsIgnoreCase("VIP")){
                tienVe = 200000;
            }else {
                tienVe = 150000;
            }
        }

        if(tienVe==0){
            System.out.println("Ban duoc mien phi ve");
        }else {
            System.out.print("Tien ve cua ban la" + tienVe);
        }


        // Bai 5: Tim so lon nhat trong 3 so
    }




}