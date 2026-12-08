import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class PredmetController {
    private PredmetModel model;
    private PredmetView view;

    public PredmetController(PredmetModel model, PredmetView view) {
        this.model = model;
        this.view = view;
    }

    public void azurirajPredmet() {
        try {
            String noviNaziv = view.getUlazniNaziv();
            String ectsTekst = view.getUlazniEcts();

            if (ectsTekst == null || ectsTekst.trim().isEmpty()) {
                throw new IllegalArgumentException("Vrijednost ECTS-a nije unesena!");
            }

            Double noviEcts = Double.parseDouble(ectsTekst.trim().replace(',', '.'));

            model.setNaziv(noviNaziv);
            model.setEcts(noviEcts);

            view.setIzlazniTekst(
                    "Uspješno ažuriran predmet -> Naziv: " + model.getNaziv() + ", ECTS: " + model.getEcts()
            );
        } catch (NumberFormatException e) {
            view.setIzlazniTekst("Neuspješno ažuriranje! Razlog: ECTS mora biti ispravan decimalni broj.");
        } catch (IllegalArgumentException e) {
            view.setIzlazniTekst("Neuspješno ažuriranje! Razlog: " + e.getMessage());
        }
    }

    public static List<PredmetModel> ucitajIzTekstualneDatoteke(String putanjaDoDatoteke) throws IOException {
        List<PredmetModel> predmeti = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(putanjaDoDatoteke))) {
            String linija;
            int brojLinije = 0;

            while ((linija = br.readLine()) != null) {
                brojLinije++;
                linija = linija.trim();
                if (linija.isEmpty()) {
                    continue;
                }

                // Očekivani format linije: Naziv predmeta;7.5
                String[] dijelovi = linija.split(";");
                if (dijelovi.length != 2) {
                    System.err.println("Linija " + brojLinije + " ima pogrešan format: " + linija);
                    continue;
                }

                try {
                    PredmetModel predmet = new PredmetModel();
                    predmet.setNaziv(dijelovi[0].trim());
                    predmet.setEcts(Double.parseDouble(dijelovi[1].trim().replace(',', '.')));
                    predmeti.add(predmet);
                } catch (IllegalArgumentException e) {
                    System.err.println("Greška u liniji " + brojLinije + " (" + linija + "): " + e.getMessage());
                }
            }
        }

        return predmeti;
    }
}