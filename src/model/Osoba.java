package model;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Osoba {
    private Integer id;
    private String ime, prezime, adresa;
    private LocalDate datumRodjenja;
    private String maticniBroj;
    private model.Uloga uloga;

    public Osoba(Integer id, String ime, String prezime, String adresa,
                 LocalDate datumRodjenja, String maticniBroj, model.Uloga uloga) {
        setId(id);
        setIme(ime);
        setPrezime(prezime);
        setAdresa(adresa);
        setDatumRodjenja(datumRodjenja);
        setMaticniBroj(maticniBroj);
        setUloga(uloga);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.length() < 2 || ime.length() > 50) {
            throw new IllegalArgumentException("Ime mora imati izmedju 2 i 50 znakova.");
        }
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(LocalDate datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public String getMaticniBroj() {
        return maticniBroj;
    }

    public void setMaticniBroj(String maticniBroj) {
        if (maticniBroj == null || maticniBroj.length() != 13 || maticniBroj.trim().isEmpty()) {
            throw new IllegalArgumentException("Maticni broj mora imati tacno 13 karaktera!");
        } else if (!ProvjeriMaticniBroj(maticniBroj)) {
            throw new IllegalArgumentException("Maticni broj se ne poklapa sa datumom rodjenja!");
        }
        this.maticniBroj = maticniBroj;
    }

    public model.Uloga getUloga() {
        return uloga;
    }

    public void setUloga(model.Uloga uloga) {
        this.uloga = uloga;
    }

    private boolean ProvjeriMaticniBroj(String maticniBroj) {
        if (this.datumRodjenja == null || maticniBroj == null || maticniBroj.length() != 13) {
            return false;
        }
        String dan = String.format("%02d", this.datumRodjenja.getDayOfMonth());
        String mjesec = String.format("%02d", this.datumRodjenja.getMonthValue());
        String godina = String.format("%03d", this.datumRodjenja.getYear() % 1000);
        return maticniBroj.startsWith(dan + mjesec + godina);
    }

    public boolean mozeUcestvovatiUProjektu(boolean voditeljProjekta) {
        if (this.uloga == model.Uloga.NASTAVNO_OSOBLJE || (!voditeljProjekta && this.uloga == model.Uloga.STUDENT)) {
            return true;
        }
        return false;
    }

    public boolean imaPravoNaStipendiju() {
        return this.uloga == model.Uloga.STUDENT;
    }

    public static List<Osoba> ucitajOsobeIzTxtDatoteke(String putanjaDoDatoteke) throws IOException {
        List<Osoba> osobe = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(putanjaDoDatoteke));

        String linija;
        while ((linija = reader.readLine()) != null) {
            String[] polja = linija.split(",");
            if (polja.length == 7) {
                Integer id = Integer.parseInt(polja[0].trim());
                String ime = polja[1].trim();
                String prezime = polja[2].trim();
                String adresa = polja[3].trim();
                LocalDate datumRodjenja = LocalDate.parse(polja[4].trim());
                String maticniBroj = polja[5].trim();
                model.Uloga uloga = model.Uloga.valueOf(polja[6].trim().toUpperCase());

                Osoba osoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga);
                osobe.add(osoba);
            }
        }
        reader.close();
        return osobe;
    }

    public static List<Osoba> ucitajOsobeIzXmlDatoteke(String putanjaDoDatoteke) throws Exception {
        List<Osoba> osobe = new ArrayList<>();
        File xmlDatoteka = new File(putanjaDoDatoteke);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(xmlDatoteka);
        doc.getDocumentElement().normalize();

        NodeList listaCvorova = doc.getElementsByTagName("osoba");
        for (int i = 0; i < listaCvorova.getLength(); i++) {
            Node cvor = listaCvorova.item(i);
            if (cvor.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) cvor;
                Integer id = Integer.parseInt(element.getElementsByTagName("id").item(0).getTextContent().trim());
                String ime = element.getElementsByTagName("ime").item(0).getTextContent().trim();
                String prezime = element.getElementsByTagName("prezime").item(0).getTextContent().trim();
                String adresa = element.getElementsByTagName("adresa").item(0).getTextContent().trim();
                LocalDate datumRodjenja = LocalDate.parse(element.getElementsByTagName("datumRodjenja").item(0).getTextContent().trim());
                String maticniBroj = element.getElementsByTagName("maticniBroj").item(0).getTextContent().trim();
                model.Uloga uloga = model.Uloga.valueOf(element.getElementsByTagName("uloga").item(0).getTextContent().trim().toUpperCase());

                Osoba osoba = new Osoba(id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga);
                osobe.add(osoba);
            }
        }
        return osobe;
    }

    @Override
    public String toString() {
        return "Osoba{" +
                "id='" + id + '\'' +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", adresa='" + adresa + '\'' +
                ", datumRodjenja=" + datumRodjenja +
                ", maticniBroj='" + maticniBroj + '\'' +
                ", uloga=" + uloga +
                '}';
    }
}