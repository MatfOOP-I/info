package resenje;

public class Film extends Sadrzaj {
    private final String producent;

    public Film(String naziv, int godinaObjavljivanja, String zanr, String producent) {
        super(naziv, godinaObjavljivanja, zanr);
        this.producent = producent;
    }

    @Override
    protected double duzinaTrajanja() {
        if (godinaObjavljivanja < 1995) {
            return 120;
        }
        return Math.max(120 - 0.2 * (godinaObjavljivanja - 1995), 60);
    }

    @Override
    public String toString() {
        return "Film: " +
                naziv +
                ", " + producent +
                ", " + id +
                ", " + godinaObjavljivanja +
                ", " + zanr +
                ", " + duzinaTrajanja() + " min";
    }
}
