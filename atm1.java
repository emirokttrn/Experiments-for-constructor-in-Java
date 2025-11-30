package cons;

import java.util.Scanner;

public class atm1 {
    Scanner input = new Scanner(System.in);
    String kullanici_adi;
    String sifre;
    String telefonnumarasi;
    int bakiye;

    atm1(String kullanici_adi,String sifre, String telefonnumarasi, int bakiye)
    {
        if (kullanici_adi.length()>0)
        {
            this.kullanici_adi = kullanici_adi;
        }
        if (sifre.length()<8 || sifre.length()>18)
        {
            System.out.println("hatali giris!");
        }
        else{
            this.sifre = sifre;
        }
        if (telefonnumarasi.length()==11)
        {
            this.telefonnumarasi=telefonnumarasi;
        }else{
            System.out.println("hatali giris!");
        }
        this.bakiye = bakiye;
    }
    public int paracek()
    {
        int cekilecek = input.nextInt();

        if (cekilecek > bakiye) {
            System.out.println("Yetersiz bakiye!");
            return bakiye;
        }

        bakiye -= cekilecek;
        return bakiye;
    }
    public int parayatir(){
        int parayatir=input.nextInt();
        bakiye+=parayatir;
        return bakiye;

    }
    @Override
    public String toString() {
        return "Ad: " + kullanici_adi +
                "\ntelefon numarasi: " + telefonnumarasi +
                "\nbakiye: "  +bakiye;
    }

}
