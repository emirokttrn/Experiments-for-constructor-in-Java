package cons;

import java.util.Scanner;

public class atm2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("kullanici Adi: ");
        String kullaniciadi = input.next();
        System.out.println("sifre******");
        String sifre = input.next();
        System.out.println("telefon numarasi: ");
        String telefonnumarasi = input.next();
        int bakiye = 22104;
        System.out.println("bakiye: "  +bakiye);

        atm1 banka = new atm1(kullaniciadi,sifre,telefonnumarasi,bakiye);
        while(true)
        {
            int buton = input.nextInt();
            if (buton==0) {
                System.out.println("cikis yapiliyor");
                break;
            }
            else if (buton==1) {
                System.out.println("para yatir");
                System.out.println(banka.parayatir());
            }
            else if (buton==2) {
                System.out.println("para cek");
                System.out.println(banka.paracek());
            }
            else if (buton==3) {
                System.out.println("bilgi al");
                System.out.println(banka.toString());
            }





        }

    }
}
