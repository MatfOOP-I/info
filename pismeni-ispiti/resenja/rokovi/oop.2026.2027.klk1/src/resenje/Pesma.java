package resenje;

public class Pesma extends Sadrzaj {
    private final String izvodjac;

    public Pesma(String naziv, int godinaObjavljivanja, String zanr, String izvodjac) {
        super(naziv, godinaObjavljivanja, zanr);
        this.izvodjac = izvodjac;
    }

    @Override
    protected double duzinaTrajanja() {
        if (godinaObjavljivanja < 1995) {
            return 240;
        }
        return Math.max(240 - 1.5 * (godinaObjavljivanja - 1995), 100);
    }

    @Override
    public String toString() {
        return "Pesma: " +
                naziv +
                ", " + izvodjac +
                ", " + id +
                ", " + godinaObjavljivanja +
                ", " + zanr +
                ", " + duzinaTrajanja() + " s";
    }
}
