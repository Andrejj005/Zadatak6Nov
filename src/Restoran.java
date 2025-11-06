import java.util.ArrayList;
import java.util.Scanner;

public class Restoran {
    private String pib;
    private String naziv;
    private String adresa;
    private ArrayList<Zaposleni> zaposleni;

    public Restoran(String pib, String naziv, String adresa) {
        this.pib = pib;
        this.naziv = naziv;
        this.adresa = adresa;
        this.zaposleni = new ArrayList<>();
    }

    public void dodajZaposlenog(Zaposleni z) {
        zaposleni.add(z);
        System.out.println("Zaposleni uspješno dodat!");
    }

    public boolean ukloniZaposlenog(String id) {
        for (int i = 0; i < zaposleni.size(); i++) {
            if (zaposleni.get(i).getId().equals(id)) {
                Zaposleni z = zaposleni.remove(i);
                System.out.println("Zaposleni " + z.getIme() + " " + z.getPrezime() + " je uklonjen!");
                return true;
            }
        }
        System.out.println("Zaposleni sa ID '" + id + "' nije pronađen!");
        return false;
    }

    public Zaposleni pronadjiZaposlenog(String id) {
        for (Zaposleni z : zaposleni) {
            if (z.getId().equals(id)) {
                return z;
            }
        }
        return null;
    }

    public void prikaziSveZaposlene() {
        System.out.println("\n========================================");
        System.out.println("RESTORAN: " + naziv);
        System.out.println("PIB: " + pib);
        System.out.println("========================================");

        if (zaposleni.isEmpty()) {
            System.out.println("\nNema zaposlenih u sistemu!");
        } else {
            System.out.println("\nLISTA ZAPOSLENIH:\n");
            for (Zaposleni z : zaposleni) {
                System.out.println(z);
                System.out.println("----------------------------------------");
            }
        }
    }

    public double ukupanTrosakPlata() {
        double ukupno = 0;
        for (Zaposleni z : zaposleni) {
            ukupno += z.obracunajPlatu();
        }
        return ukupno;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM ZA OBRAČUN PLATA RESTORANA ===\n");

        System.out.print("Unesite naziv restorana: ");
        String naziv = scanner.nextLine();
        System.out.print("Unesite adresu: ");
        String adresa = scanner.nextLine();
        System.out.print("Unesite PIB: ");
        String pib = scanner.nextLine();

        Restoran restoran = new Restoran(pib, naziv, adresa);
        System.out.println("\nRestoran kreiran!\n");

        while (true) {
            System.out.println("\n========================================");
            System.out.println("         Andrejev MENU");
            System.out.println("========================================");
            System.out.println("1. Dodaj zaposlenog");
            System.out.println("2. Ukloni zaposlenog");
            System.out.println("3. Pretraži zaposlenog po ID-u");
            System.out.println("4. Prikaži sve zaposlene");
            System.out.println("5. Prikaži ukupan trošak plata");
            System.out.println("6. Izlaz");
            System.out.println("========================================");
            System.out.print("Izaberite opciju: ");

            int opcija = scanner.nextInt();
            scanner.nextLine();

            if (opcija == 1) {
                System.out.println("\n--- DODAVANJE ZAPOSLENOG ---");
                System.out.println("Izaberite tip zaposlenog:");
                System.out.println("1 - Konobar");
                System.out.println("2 - Kuvar");
                System.out.println("3 - Menadžer");
                System.out.print("Vaš izbor: ");
                int tip = scanner.nextInt();
                scanner.nextLine();

                System.out.print("ID: ");
                String id = scanner.nextLine();
                System.out.print("Ime: ");
                String ime = scanner.nextLine();
                System.out.print("Prezime: ");
                String prezime = scanner.nextLine();
                System.out.print("Plata po satu (EUR): ");
                double plataPoSatu = scanner.nextDouble();
                System.out.print("Ukupan broj sati sedmično: ");
                double ukupanBrojSati = scanner.nextDouble();
                scanner.nextLine();

                Zaposleni zaposleni = null;

                if (tip == 1) {
                    System.out.print("Prekovremeni sati: ");
                    double prekovremeni = scanner.nextDouble();
                    scanner.nextLine();
                    zaposleni = new Konobar(id, ime, prezime, plataPoSatu, ukupanBrojSati, prekovremeni);
                } else if (tip == 2) {
                    zaposleni = new Kuvar(id, ime, prezime, plataPoSatu, ukupanBrojSati);
                } else if (tip == 3) {
                    System.out.print("Bonus (EUR): ");
                    double bonus = scanner.nextDouble();
                    scanner.nextLine();
                    zaposleni = new Menadzer(id, ime, prezime, plataPoSatu, ukupanBrojSati, bonus);
                } else {
                    System.out.println("Neispravan tip!");
                }

                if (zaposleni != null) {
                    restoran.dodajZaposlenog(zaposleni);
                }

            } else if (opcija == 2) {
                System.out.println("\n--- UKLANJANJE ZAPOSLENOG ---");
                System.out.print("Unesite ID zaposlenog: ");
                String id = scanner.nextLine();
                restoran.ukloniZaposlenog(id);

            } else if (opcija == 3) {
                System.out.println("\n--- PRETRAGA ZAPOSLENOG ---");
                System.out.print("Unesite ID zaposlenog: ");
                String id = scanner.nextLine();
                Zaposleni z = restoran.pronadjiZaposlenog(id);

                if (z != null) {
                    System.out.println("\nZaposleni pronađen:\n");
                    System.out.println(z);
                } else {
                    System.out.println("Zaposleni sa ID '" + id + "' nije pronađen!");
                }

            } else if (opcija == 4) {
                restoran.prikaziSveZaposlene();

            } else if (opcija == 5) {
                System.out.println("\n========================================");
                System.out.printf("UKUPAN TROŠAK PLATA: %.2f EUR\n", restoran.ukupanTrosakPlata());
                System.out.println("========================================");

            } else if (opcija == 6) {
                System.out.println("\nHvala što ste koristili sistem. Doviđenja!");
                break;

            } else {
                System.out.println("\nNeispravna opcija! Pokušajte ponovo.");
            }
        }

        scanner.close();
    }
}
