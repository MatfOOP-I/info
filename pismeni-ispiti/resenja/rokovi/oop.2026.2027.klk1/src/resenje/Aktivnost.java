package resenje;

public record Aktivnost(Sadrzaj sadrzaj, int ocena) {
    @Override
    public String toString() {
        return sadrzaj + " -> ocena: " + ocena;
    }
}
