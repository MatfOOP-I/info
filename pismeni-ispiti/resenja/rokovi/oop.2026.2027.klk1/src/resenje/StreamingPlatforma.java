package resenje;

import java.util.Arrays;

public class StreamingPlatforma {
    private final Sadrzaj[] sadrzaji;
    private Korisnik[] korisnici;
    private int brojSadrzaja;
    private int brojKorisnika;
    private int kapacitetKorisnickogNiza;

    public StreamingPlatforma() {
        this.sadrzaji = new Sadrzaj[10];
        this.korisnici = new Korisnik[3];
        this.brojSadrzaja = 0;
        this.brojKorisnika = 0;
        this.kapacitetKorisnickogNiza = 3;
    }

    public Sadrzaj[] getSadrzaji() {
        return sadrzaji;
    }

    public boolean validirajAdresu(Korisnik korisnik) {
        for (int i = 0; i < brojKorisnika; i++) {
            if (korisnik.getEmailAdresa().equals(korisnici[i].getEmailAdresa())) {
                return false;
            }
        }
        return true;
    }

    public void dodajSadrzaj(Sadrzaj sadrzaj) {
        if (brojSadrzaja == 10) {
            System.err.println("Nije moguce dodati sadrzaj, platforma je puna!");
            return;
        }
        sadrzaji[brojSadrzaja++] = sadrzaj;
    }

    public void dodajKorisnika(Korisnik korisnik) {
        if (brojKorisnika == kapacitetKorisnickogNiza) {
            kapacitetKorisnickogNiza *= 2;
            this.korisnici = Arrays.copyOf(korisnici, kapacitetKorisnickogNiza);
        }
        if (validirajAdresu(korisnik)) {
            korisnici[brojKorisnika++] = korisnik;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Dostupni sadrzaji:\n\n");
        for (int i = 0; i < brojSadrzaja; i++) {
            sb.append(sadrzaji[i]).append("\n");
        }

        sb.append("------------------------------------\n");
        sb.append("Registrovani korisnici:\n\n");
        for (int i = 0; i < brojKorisnika; i++) {
            sb.append(korisnici[i]).append("\n");
        }

        return sb.toString();
    }

    public void pretraziZanr(String zanr) {
        System.out.println("Dostupan sadrzaj zanra " + zanr + " je:");

        for (Sadrzaj sadrzaj : sadrzaji) {
            if (sadrzaj.zanr.contains(zanr)) {
                System.out.println("\t" + sadrzaj);
            }
        }
    }
}
