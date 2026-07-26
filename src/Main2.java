public class Main2 {
    public static void main (String[]args){
        Bildiris b = new Bildiris();
        EmailBildiris e = new EmailBildiris();
        TeciliEmailBildiris te = new TeciliEmailBildiris();

        System.out.println("--- Bildiris ---");
        b.gonder();

        System.out.println("--- EmailBildiris ---");
        e.gonder();

        System.out.println("--- TeciliEmailBildiris ---");
        te.gonder();

    }
}
