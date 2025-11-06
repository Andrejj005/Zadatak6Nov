public abstract class Zaposleni {
    private String id;
    private String ime;
    private String prezime;
    private double plataPoSatu;
    private double ukupanBrojSati;

    public Zaposleni(String id, String ime, String prezime, double plataPoSatu, double ukupanBrojSati) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.plataPoSatu = plataPoSatu;
        this.ukupanBrojSati = ukupanBrojSati;
    }
xq
    public abstract double obracunajPlatu();

    public String getId() {
        return id;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public double getPlataPoSatu() {
        return plataPoSatu;
    }

    public double getUkupanBrojSati() {
        return ukupanBrojSati;
    }

    @Override
    public String toString() {
        return "ID: " + id + "\n" +
               "Ime i prezime: " + ime + " " + prezime + "\n" +
               "Plata po satu: " + plataPoSatu + " EUR\n" +
               "Ukupno sati sedmično: " + ukupanBrojSati + "\n" +
               "Mjesečna plata: " + String.format("%.2f", obracunajPlatu()) + " EUR";
    }
}