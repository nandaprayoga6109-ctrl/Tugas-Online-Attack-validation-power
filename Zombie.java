public class Zombie extends Musuh implements BisaLoot {

    public Zombie() {
        super("Bellion Zombie", 150);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh + " Bellion menggiggit anda! Player -20 HP");
    }
    @Override
    public void suaraKhas() {
        System.out.println("NGESSS");
    }

    @Override
    public void jatuhkanItem () {
        System.out.println(this.namaMusuh + " Kepala zombie.");
    }
}
