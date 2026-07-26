public class Main5 {
    public static void main(String[] args) {
        Depozit depozit = new Depozit();
        Kredit kredit = new Kredit();

        depozit.balansGoster();
        depozit.faizHesabla();

        System.out.println("---");

        kredit.balansGoster();
        kredit.faizHesabla();
    }}

//Hesab hesab = new Hesab(); //  "Hesab is abstract; cannot be instantiated"
