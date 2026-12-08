package model;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OsobaTest {

    @Test
    void testIspravnoKreiranaOsoba() {
        model.Osoba osoba = new model.Osoba(
                1,
                "Ime",
                "Prezime",
                "Adresa",
                LocalDate.of(1997, 9, 25),
                "2509997123456",
                model.Uloga.STUDENT
        );

        assertEquals(1, osoba.getId());
        assertEquals("Ime", osoba.getIme());
        assertEquals("Prezime", osoba.getPrezime());
        assertEquals("Adresa", osoba.getAdresa());
        assertEquals(LocalDate.of(1997, 9, 25), osoba.getDatumRodjenja());
        assertEquals("2509997123456", osoba.getMaticniBroj());
        assertEquals(model.Uloga.STUDENT, osoba.getUloga());
    }


    @Test
    void testNeispravnoIme() {

        assertThrows(IllegalArgumentException.class, () ->
                new model.Osoba(1, "A", "B", "Adresa", LocalDate.of(1997, 9, 25), "2509997123456", model.Uloga.STUDENT)
        );


        assertThrows(IllegalArgumentException.class, () ->
                new model.Osoba(1, null, "B", "Adresa", LocalDate.of(1997, 9, 25), "2509997123456", model.Uloga.STUDENT)
        );


        String predugoIme = "A".repeat(51);
        assertThrows(IllegalArgumentException.class, () ->
                new model.Osoba(1, predugoIme, "B", "Adresa", LocalDate.of(1997, 9, 25), "2509997123456", model.Uloga.STUDENT)
        );
    }


    @Test
    void testNeispravnaDuzinaMaticnogBroja() {

        assertThrows(IllegalArgumentException.class, () ->
                new model.Osoba(1, "Ime", "Prezime", "Adresa", LocalDate.of(1997, 9, 25), "25099971234", model.Uloga.STUDENT)
        );


        assertThrows(IllegalArgumentException.class, () ->
                new model.Osoba(1, "Ime", "Prezime", "Adresa", LocalDate.of(1997, 9, 25), "25099971234567", model.Uloga.STUDENT)
        );
    }

    @Test
    void testNepodudaranMaticniBrojIDatumRodjenja() {
        assertThrows(IllegalArgumentException.class, () ->
                new model.Osoba(1, "Ime", "Prezime", "Adresa", LocalDate.of(1997, 9, 25), "0101995123456", model.Uloga.STUDENT)
        );
    }

    @Test
    void testNeispravnaPutanjaDoTxtDatoteke() {
        assertThrows(IOException.class, () ->
                model.Osoba.ucitajOsobeIzTxtDatoteke("src/data/nepostojeca_datoteka.txt")
        );
    }
}