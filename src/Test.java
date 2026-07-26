public class Test {
    public void icraEt(){
        System.out.println("Ümumi test icra olunur.");
    }
}


//Test ata class-ında icraEt() metodu olsun. Ondan UITest, APITest və DBTest varislərini törət —
// hər biri icraEt()-i öz cür override etsin. Sonra ata tipli bir massiv (Test[]) yarat, içinə hər
// üç növdən obyekt qoy və for-each ilə hamısının icraEt()-ini çağır. Kodu dəyişmədən hər obyektin
// öz versiyasını işlətdiyinə əmin ol.