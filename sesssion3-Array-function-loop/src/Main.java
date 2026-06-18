import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        // mang
//        // mang so nguyen
//        // cach 1 : tao 1 mang so nguyen va gan gia tri san
//        int[] arrNum = {1,2,3,4,5,6,7};
//        System.out.println(arrNum[6]);
//        // in cac phan tu cua mang
//        // khi duyen mang thi gia tri khoi dau la phan tu dau tien cua mang
//        // dieu kien ket thuc la duyet toi chi so cuoi cung cua mang
//        // Buoc nhay : tuy vao de bai
//        for(int i =0 ; i <arrNum.length;i++){
//            System.out.println(arrNum[i]);
//        }

        // 2. Nhap tung phan tu cua mang
        // Phan 1: khai bao so luong phan tu cua mang
        // Phan 2: nhap tung phan tu cua mang
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so luong phan tu cua mang : ");
        n = sc.nextInt();
        // cap phat vung nho gom n o nho lien ke nhau
        int[] arrNum1 = new int[n];

        for(int i=0; i < n; i++){
            System.out.println("Phan tu thu "+ (i+1));
            arrNum1[i] = sc.nextInt();
        }
//
//        System.out.println("Cac gia tri trong arrNum1 la : ");
//        for (int i   = 0; i   < n; i  ++) {
//            System.out.println(arrNum1[i]);
//        }


        // Bai 1:  Tinh tong cac so co trong mang
        // dau vao : so luong phan tu cua mang
        // mang
        // bien Sum = 0
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arrNum1[i];
        }
        System.out.println("Tong cac so trong mang la : " + sum);

      // bai 2: Tim phan tu min va max co trong mang
        int max = arrNum1[0];
        int min = arrNum1[0];
        for (int i = 1; i < n; i++) {
            if (arrNum1[i] > max){
                max = arrNum1[i];
            }
            if(arrNum1[i] < min){
                min = arrNum1[i];
            }
        }

        System.out.println("Gia tri lon nhat la : " + max);
        System.out.println("Gia tri nho nhat la : "+ min);

        // bai 3 : nhap so can tim. In ra vi tri cua so can tim, neu khong tim thay thi in ra -1
        // vd :  [1,2,3,4,5] target = 3
        // output : 2
        // vd [1,2,3,4,5]
        // output -1
        int viTri = -1;
        System.out.println("Nhap vao so can tim : ");
        int target = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if(target == arrNum1[i]){
                viTri = i;
                break;
            }
        }
            System.out.println("Vi tri " + viTri);

        // bai 4  : tim so lon thu 2 trong mang
// Viet mot ham tim gia tri lon thu hai trong mang :
        // vd [1,2,3,4,5]
        // output: 4
        int maximum = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if(arrNum1[i] > maximum){
                secondMax = maximum;
                maximum = arrNum1[i];
            } else if (arrNum1[i] > secondMax && arrNum1[i] < maximum) {
                secondMax = arrNum1[i];
            }
        }
        System.out.println("So lon thu hai la : " +secondMax);

        // BAI 5 : XOA NGUYEN AM  [U,E,O,A,I]
        // input :  Cybersoft
        // output : Cybrsft
        String str = "Cybersoft";
        String result = "";

        // String la tap hop cac ki tu (character), mang cac ki tu (char)
        // String <=> char[]
        for (int i = 0; i < str.length();i++){
            // chuyen cac ki tu ve viet thuong
            char c = str.charAt(i);  // lay ki tu thu i trong mang kt tu
            char lowerC = Character.toLowerCase(c);

            if(lowerC != 'u' && lowerC != 'e' && lowerC != 'o'&& lowerC != 'a'&& lowerC != 'i'){
                result += c;
            }
            // cach 2 :
            if ("ueoai".contains(String.valueOf(lowerC)) == false){
                result += c;
            }
            // Cach 3 : indexOf cua String
            // khong tim thay =>  -1
            //  tim taht -> index
            if ("ueoai".indexOf(Character.toString(lowerC)) == -1){
                result += c;
            }

            // cach khac : Viet theo kieu collection trong Java

        }
        System.out.println(result);
}





        }

