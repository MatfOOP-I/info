package resenje;

public abstract class Sadrzaj {
    protected int id;
    protected String naziv;
    protected int godinaObjavljivanja;
    protected String zanr;

    private static int brojacSadrzaja = 0;

    public Sadrzaj(String naziv, int godinaObjavljivanja, String zanr) {
        this.id = brojacSadrzaja++;
        this.naziv = naziv;
        this.godinaObjavljivanja = godinaObjavljivanja;
        this.zanr = zanr;
    }

    protected abstract double duzinaTrajanja();

}
