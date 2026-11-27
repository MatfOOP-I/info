package resenje;

import java.util.Scanner;

public class Main {

    static void main() {
        StreamingPlatforma streamingPlatforma = new StreamingPlatforma();

        streamingPlatforma.dodajSadrzaj(new Film("Interstellar", 2014, "drama", "Mark Johnson and Lynn Harris"));
        streamingPlatforma.dodajSadrzaj(new Film("The Notebook", 2004, "romance", "Emma Thomas, Christopher Nolan and Lynda Obst"));
        streamingPlatforma.dodajSadrzaj(new Film("The Green Mile", 1999, "drama", "Frank Darabont and David Valdes"));
        streamingPlatforma.dodajSadrzaj(new Film("Gone Girl", 2014, "thriller and drama", "Arnon Milchan, Joshua Donen, Reese Witherspoon and Ceán Chaffin"));
        streamingPlatforma.dodajSadrzaj(new Film("The Terminator", 1984, "action", "Gale Anne Hurd"));
        streamingPlatforma.dodajSadrzaj(new Pesma("Kao da me nema", 2003, "pop", "Vanna"));
        streamingPlatforma.dodajSadrzaj(new Pesma("Kada padne noc", 1987, "rock", "Riblja Corba"));
        streamingPlatforma.dodajSadrzaj(new Pesma("Balada disidenta", 2010, "rap", "Beogradski Sindikat"));
        streamingPlatforma.dodajSadrzaj(new Pesma("Lipe cvatu", 1984, "pop and rock", "Bijelo dugme"));
        streamingPlatforma.dodajSadrzaj(new Pesma("Billie Jean", 1983, "pop", "Michael Jackson"));

        Sadrzaj[] sadrzaji = streamingPlatforma.getSadrzaji();

        Korisnik ana = new Korisnik(
                "Ana", "Markovic", 2004, "anam123@gmail.com",
                new Aktivnost[]{
                    new Aktivnost(sadrzaji[0], 5),
                    new Aktivnost(sadrzaji[5], 3)
                });

        Korisnik marko = new Korisnik(
                "Marko", "Petrovic", 2005, "markopetroviccc@hotmail.com",
                new Aktivnost[]{
                        new Aktivnost(sadrzaji[0], 5),
                        new Aktivnost(sadrzaji[2], 5),
                        new Aktivnost(sadrzaji[6], 4)
                });

        streamingPlatforma.dodajKorisnika(ana);
        streamingPlatforma.dodajKorisnika(marko);

        System.out.println(streamingPlatforma.prikaziDetalje());

        // pretraga zanra
        System.out.print("Unesite zeljeni zanr: ");
        Scanner ulaz = new Scanner(System.in);
        String zanr = ulaz.next();
        streamingPlatforma.pretraziZanr(zanr);
        ulaz.close();
    }

}
