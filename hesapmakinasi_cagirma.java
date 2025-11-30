package OOPLER;

import java.util.Scanner;

public class hesapmakinasi_cagirma
{
    public  static void main(String[] args)
    {
       Scanner input = new Scanner(System.in);
//        hesapmakinasi cagir = new hesapmakinasi();
//        cagir.sayi1=input.nextInt();
//        cagir.sayi2=input.nextInt();
//        int toplam=cagir.sayi1+cagir.sayi2;
//        System.out.println("toplama: "+toplam);
//        int cikarma=cagir.sayi1-cagir.sayi2;
//        System.out.println("cikarma: "+cikarma);
        hesapmakinasi islemyap = new hesapmakinasi();
        while(true)
        {
            System.out.println("sayi1'i gir");
            int sayi1 = input.nextInt();
            System.out.println("sayi2'i gir");
            int sayi2 = input.nextInt();
            System.out.println("islemi gir:--> 0:cikis 1:+ 2:- 3:* 4:/ 5:x^y");
            int buton = input.nextInt();
            if(buton==0) {
                System.out.println("cikis yapiliyor");
                break;
            } else if (buton == 1) {
                System.out.println(islemyap.toplama(sayi1, sayi2));
            } else if (buton == 2) {
                System.out.println(islemyap.cikar(sayi1, sayi2));
            } else if (buton == 3) {
                System.out.println(islemyap.carpma(sayi1, sayi2));
            } else if (buton == 4) {
                System.out.println(islemyap.bolme(sayi1, sayi2));
            } else if (buton == 5) {
                System.out.println(islemyap.ustualma(sayi1, sayi2));
            } else {
                System.out.println("duzgun tusla sunu");
            }
            System.out.println("-------------------------");
        }

    }
}
