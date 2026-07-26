public class TeciliEmailBildiris extends EmailBildiris{
    @Override
    public void gonder(){
        super.gonder();
        System.out.println("TƏCİLİ! Bu email dərhal oxunmalıdır.");
    }
}
