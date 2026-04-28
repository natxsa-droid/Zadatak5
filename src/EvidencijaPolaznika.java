import java.util.ArrayList;
import java.util.Scanner;

public class EvidencijaPolaznika {
    public static void main(String[] args) {
        ArrayList<Polaznik> listaPolaznika = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int izbor;

        do {
            System.out.println("\n--- EVIDENCIJA POLAZNIKA ---");
            System.out.println("1. Unos novog polaznika");
            System.out.println("2. Ispis svih polaznika");
            System.out.println("3. Pretraživanje po e-mailu");
            System.out.println("0. Izlaz");
            System.out.print("Odaberite opciju: ");

            // Dodana provjera da program ne pukne ako ne upišeš broj
            while (!scanner.hasNextInt()) {
                System.out.println("Molimo upišite broj!");
                scanner.next();
            }
            izbor = scanner.nextInt();
            scanner.nextLine(); // Čisti višak nakon broja

            if (izbor == 1) {
                System.out.print("Unesite ime: ");
                String ime = scanner.nextLine();
                System.out.print("Unesite prezime: ");
                String prezime = scanner.nextLine();
                System.out.print("Unesite e-mail: ");
                String email = scanner.nextLine();

                listaPolaznika.add(new Polaznik(ime, prezime, email));
                System.out.println("Polaznik uspješno dodan!");

            } else if (izbor == 2) {
                if (listaPolaznika.isEmpty()) {
                    System.out.println("Lista je prazna.");
                } else {
                    System.out.println("\nPopis svih polaznika:");
                    for (Polaznik p : listaPolaznika) {
                        System.out.println(p);
                    }
                }

            } else if (izbor == 3) {
                System.out.print("Unesite e-mail za pretragu: ");
                String trazeniEmail = scanner.nextLine();
                boolean pronadjen = false;

                for (Polaznik p : listaPolaznika) {
                    if (p.email.equalsIgnoreCase(trazeniEmail)) {
                        System.out.println("Pronađen polaznik: " + p);
                        pronadjen = true;
                        break;
                    }
                }
                if (!pronadjen) System.out.println("Polaznik s tim e-mailom ne postoji.");
            }

        } while (izbor != 0);

        System.out.println("Program završen.");
        scanner.close();
    }
}
