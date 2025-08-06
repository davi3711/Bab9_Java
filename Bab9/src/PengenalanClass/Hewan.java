package pengenalanClass;

public class Hewan {

    public String jenisKelamin;
    public int umur;
    public String warnaBulu;

    // constructor default
    public Hewan() {
    }

    // constructor dengan parameter
    public Hewan(String jenisKelamin, int umur, String warnaBulu) {
        this.jenisKelamin = jenisKelamin;
        this.umur = umur;
        this.warnaBulu = warnaBulu;
    }
    public void memakan(){
    System.out.println("Anjing sedang memakan daging.");
    }
    public void memakan(String parameter){
    System.out.println("Anjing sedang memakan "+parameter+".");
    }
    public String melompat(String parameter) {
    String perilaku = "Anjing melompati " + parameter + ".";
    return perilaku;
}

    // MAIN METHOD UNTUK MENJALANKAN
    public static void main(String[] args) {
        Hewan anjing = new Hewan();
        anjing.jenisKelamin = "Jantan";
        anjing.umur = 5;
        anjing.warnaBulu = "Cokelat";

        System.out.println("Anjing " + anjing.jenisKelamin + 
            " berumur " + anjing.umur + 
            " tahun berbulu " + anjing.warnaBulu);
        System.out.println(anjing.melompat("Kursi"));
        anjing.memakan();
        anjing.memakan("Daging");
    }
}