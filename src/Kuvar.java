public class Kuvar extends Zaposleni {

    public Kuvar(String id, String ime, String prezime, double plataPoSatu, double ukupanBrojSati) {
        super(id, ime, prezime, plataPoSatu, ukupanBrojSati);
    }

    @Override
    public double obracunajPlatu() {
        // Mjesečna plata = 1500 + 4 * ukupanBrojSati * plataPoSatu
        return 1500 + 4 * getUkupanBrojSati() * getPlataPoSatu();
    }

    @Override
    public String toString() {
        return "TIP: Kuvar\n" +
               super.toString() + "\n" +
               "Fiksni bonus: 1500 EUR";
    }
}