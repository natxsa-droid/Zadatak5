public class Polaznik {
    public String ime;
    public String prezime;
    public String email;

    public Polaznik(String ime, String prezime, String email) {
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
    }

    @Override
    public String toString() {
        return ime + " " + prezime + " (" + email + ")";
    }
}

