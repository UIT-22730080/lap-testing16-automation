public class vongLap {
    public static void main(String[] args) {
        // bai 1: in cac so tu 1 den 50
        int n = 50;
        for (int i = 0; i <=n;i++){
            System.out.println(i);
        }

        // bai 2: in cac so chan tu 1 den 50
        for (int i = 0; i<=n; i++){
            if(i%2 ==0){
                System.out.println(i);
            }
        }

        for (int i = 0; i<=n; i+=2){
            System.out.println(i);
            }

        // Bai 3 : Tinh tong cac so tu 1 den n
        int tong =0;
        for (int i = 0; i <= n ; i++){
            tong = tong +i;
        }
        System.out.println(tong);


        // bai 4 : in bang cuu chuong
        int number1 = 7;
        int kq;
        //  7 x 1 = 7
        for (int i = 1; i<=10;i++){
            kq = 7*i;
            System.out.println(number1 + " x " + i + " = " + kq);
        }
    }
}
