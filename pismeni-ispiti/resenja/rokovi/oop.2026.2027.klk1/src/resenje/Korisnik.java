package resenje;

public class Korisnik {
    private String ime;
    private String prezime;
    private int godinaRodjenja;
    private String emailAdresa;
    private Aktivnost[] aktivnosti;

    public Korisnik(String ime, String prezime, int godinaRodjenja, String emailAdresa, Aktivnost[] aktivnosti) {
        this.ime = ime;
        this.prezime = prezime;
        this.godinaRodjenja = godinaRodjenja;
        this.emailAdresa = emailAdresa;
        this.aktivnosti = aktivnosti;
    }

    public String getEmailAdresa() {
        return emailAdresa;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("Korisnik: " + ime +
                ", " + prezime +
                ", " + godinaRodjenja +
                ", " + emailAdresa +
                ", \naktivnosti: \n");
        for (Aktivnost aktivnost : aktivnosti) {
            s.append(aktivnost).append("\n");
        }

        return s.toString();
    }
}
