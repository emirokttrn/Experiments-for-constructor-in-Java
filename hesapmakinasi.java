package OOPLER;

public class hesapmakinasi {
    public int sayi1;
    public int sayi2;
    public int toplama(int sayi1,int sayi2)
    {
        System.out.println("toplama: ");
        return sayi1 + sayi2;
    }
    public int cikar(int sayi1,int sayi2)
    {
        System.out.println("cikar: ");
        return sayi1 - sayi2;
    }
    public int carpma(int sayi1,int sayi2)
    {
        System.out.println("carpma: ");
        return sayi1 * sayi2;
    }
    public double bolme (double sayi1,double sayi2)
    {
        if (sayi2==0 || sayi1==0)
        {
            return 0;
        }
        return sayi1 / sayi2;
    }
    public int ustualma(int sayi1,int sayi2)
    {
        System.out.println("ustualma: ");
        int result=1;
        for(int i=1; i<=sayi2; i++)
        {
            result*=sayi1;
        }
        return result;
    }

}
