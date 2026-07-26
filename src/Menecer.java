public class Menecer extends Isci{
    private int komandaSayi;

    public Menecer(String ad, int komandaSayi){
        super (ad);
        this.komandaSayi=komandaSayi;
    }

    public void melumatlariCapEt(){
        System.out.println("Ad:" + ad + " Komanda sayı:" + komandaSayi );
    }
}
