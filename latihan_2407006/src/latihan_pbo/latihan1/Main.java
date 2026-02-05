package latihan_pbo.latihan1;

class Cafe{
    String nama;
    String alamat;

    Cafe (String nama, String alamat){
    this.nama = nama;
    this.alamat = alamat;
    System.out.println(nama + "," + alamat);
    }

//method
    void buka(){ 
        System.out.println("Cafe " + nama + " Sudah Buka");
    }
}

public class Main {
    public static void main(String[] args) {
        
        //Cafe cafe1 = new Cafe();
        Cafe cafe = new Cafe("Kopi Kenangan", "Indramayu");
        cafe.buka();
        //Cafe cafe3 = new Cafe("Halaman", "Imkot");
        //cafe1.nama = "Kopi Kenangan";
        //cafe1.alamat = "Indramayu";

        //System.out.println("Nama Cafenya adalah : " + cafe1.nama);
        //System.out.println("Alamat Cafenya adalah : " + cafe1.alamat);
        
    }
}