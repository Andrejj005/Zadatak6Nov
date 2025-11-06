public class Menadzer extends Zaposleni {
    private double bonus;

    public Menadzer(String id, String ime, String prezime, double plataPoSatu, double ukupanBrojSati, double bonus) {
        super(id, ime, prezime, plataPoSatu, ukupanBrojSati);
        this.bonus = bonus;
    }

    @Override
    public double obracunajPlatu() {
        // Mjesečna plata = 1300 + 4 * ukupanBrojSati * plataPoSatu + bonus
        return 1300 + 4 * getUkupanBrojSati() * getPlataPoSatu() + bonus;
    }

    @Override
    public String toString() {
        return "TIP: Menadžer\n" +
               super.toString() + "\n" +
               "Osnovna zarada: 1300 EUR\n" +
               "Bonus: " + bonus + " EUR";
    }
}