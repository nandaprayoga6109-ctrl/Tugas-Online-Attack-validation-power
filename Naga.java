
public class Naga extends Musuh implements Bisaterbang {

    public Naga() {
        super("Naga hitam legam", 200);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh + " Menyemburkan black fire dari udara! Player -50 HP");
    }

    @Override
    public void suaraKhas() {
        System.out.println("RAWRRRR");
    }

    @Override
    public void lepasLandas() {
        System.out.println(this.namaMusuh + " Terbang tinggi! Sulit diserang.");
    }

    @Override
    public void seranganUdara() {
        System.out.println(this.namaMusuh + " Menyemburkan badai api! Pemain -80HP");
    }
}
