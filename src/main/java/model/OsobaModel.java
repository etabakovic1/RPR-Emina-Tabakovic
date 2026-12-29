package com.example.lv09.model;

import model.Osoba;
import model.Uloga;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OsobaModel {
    private static final String DATABASE_URL = "jdbc:sqlite:baza.db";
    private static OsobaModel instance = null;

    private OsobaModel() {
    }

    public static OsobaModel getInstance() {
        if (instance == null) {
            instance = new OsobaModel();
        }
        return instance;
    }

    public static void removeInstance() {
        instance = null;
    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    public static void kreirajTabeluAkoNePostoji() {
        String kreirajOsobaTabeluSql = "CREATE TABLE IF NOT EXISTS Osoba ("
                                       + "id INTEGER, "
                                       + "ime TEXT, "
                                       + "prezime TEXT, "
                                       + "adresa TEXT, "
                                       + "datumRodjenja TEXT, "
                                       + "maticniBroj TEXT, "
                                       + "uloga TEXT"
                                       + ");";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(kreirajOsobaTabeluSql);
            System.out.println("Tabela je kreirana ili vec postoji!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void napuniInicijalnimPodacima() {
        String insertSQL = "INSERT INTO Osoba (id, ime, prezime, adresa, datumRodjenja, maticniBroj, uloga) "
                           + "VALUES (?, ?, ?, ?, ?, ?, ?);";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setInt(1, 1);
            pstmt.setString(2, "John");
            pstmt.setString(3, "Doe");
            pstmt.setString(4, "Some Address");
            pstmt.setString(5, "1995-01-15");
            pstmt.setString(6, "1501995123456");
            pstmt.setString(7, "STUDENT");
            pstmt.executeUpdate();

            pstmt.setInt(1, 2);
            pstmt.setString(2, "Alice");
            pstmt.setString(3, "Alister");
            pstmt.setString(4, "Another Address");
            pstmt.setString(5, "1980-05-20");
            pstmt.setString(6, "2005980444444");
            pstmt.setString(7, "NASTAVNO_OSOBLJE");
            pstmt.executeUpdate();

            System.out.println("Ubaceni pocetni podaci!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void isprazniTabeluOsoba() {
        String upit = "DELETE FROM Osoba";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            int brojObrisanihRedova = stmt.executeUpdate(upit);
            System.out.println("Obrisani redovi tabele. Broj obrisanih redova: " + brojObrisanihRedova);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static List<Osoba> dajSveOsobe() {
        List<Osoba> osobe = new ArrayList<>();
        String upit = "SELECT * FROM Osoba";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(upit)) {
            while (rs.next()) {
                Osoba osoba = new Osoba(
                        rs.getInt("id"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("adresa"),
                        LocalDate.parse(rs.getString("datumRodjenja")),
                        rs.getString("maticniBroj"),
                        Uloga.valueOf(rs.getString("uloga"))
                );
                osobe.add(osoba);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return osobe;
    }

    public static Osoba dajOsobuPoId(Integer id) {
        Osoba osoba = null;
        String upit = "SELECT * FROM Osoba WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(upit)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                osoba = new Osoba(
                        rs.getInt("id"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("adresa"),
                        LocalDate.parse(rs.getString("datumRodjenja")),
                        rs.getString("maticniBroj"),
                        Uloga.valueOf(rs.getString("uloga"))
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return osoba;
    }

    public static String azurirajOsobu(Integer id, String novoIme, String novoPrezime,
                                       String novaAdresa, LocalDate noviDatumRodjenja,
                                       String noviMaticniBroj, Uloga novaUloga) {
        StringBuilder upit = new StringBuilder("UPDATE Osoba SET ");
        boolean imaPromjene = false;
        List<Object> parametri = new ArrayList<>();

        // Zadatak 1: provjera duzine imena (ako nije ispravna, tretira se kao null)
        if (novoIme != null && !novoIme.isEmpty() && novoIme.length() >= 2 && novoIme.length() <= 50) {
            upit.append("ime = ?, ");
            parametri.add(novoIme);
            imaPromjene = true;
        }

        if (novoPrezime != null && !novoPrezime.isEmpty()) {
            upit.append("prezime = ?, ");
            parametri.add(novoPrezime);
            imaPromjene = true;
        }

        if (novaAdresa != null && !novaAdresa.isEmpty()) {
            upit.append("adresa = ?, ");
            parametri.add(novaAdresa);
            imaPromjene = true;
        }

        if (noviDatumRodjenja != null) {
            upit.append("datumRodjenja = ?, ");
            parametri.add(noviDatumRodjenja.toString());
            imaPromjene = true;
        }

        // Zadatak 1: provjera poklapanja maticnog broja sa datumom rodjenja
        if (noviMaticniBroj != null && !noviMaticniBroj.isEmpty()) {
            LocalDate datumZaProvjeru = noviDatumRodjenja;
            if (datumZaProvjeru == null) {
                Osoba postojeca = dajOsobuPoId(id);
                if (postojeca != null) {
                    datumZaProvjeru = postojeca.getDatumRodjenja();
                }
            }
            if (Osoba.provjeriMaticniBroj(noviMaticniBroj, datumZaProvjeru)) {
                upit.append("maticniBroj = ?, ");
                parametri.add(noviMaticniBroj);
                imaPromjene = true;
            }
        }

        if (novaUloga != null) {
            upit.append("uloga = ?, ");
            parametri.add(novaUloga.name());
            imaPromjene = true;
        }

        if (!imaPromjene) {
            return "Sva polja su ista kao i prije!";
        }

        upit.delete(upit.length() - 2, upit.length());
        upit.append(" WHERE id = ?");
        parametri.add(id);

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(upit.toString())) {
            for (int i = 0; i < parametri.size(); i++) {
                pstmt.setObject(i + 1, parametri.get(i));
            }
            int promijenjeniRedovi = pstmt.executeUpdate();
            if (promijenjeniRedovi > 0) {
                return "Osoba je uspjesno azurirana";
            } else {
                return "Ne postoji osoba sa datim id-em";
            }
        } catch (SQLException e) {
            return e.getMessage();
        }
    }

    // Zadatak 1: brisanje osobe iz baze podataka po id-u
    public static String obrisiOsobuPoId(Integer id) {
        String upit = "DELETE FROM Osoba WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(upit)) {
            pstmt.setInt(1, id);
            int obrisaniRedovi = pstmt.executeUpdate();
            if (obrisaniRedovi > 0) {
                return "Osoba je uspjesno obrisana";
            } else {
                return "Ne postoji osoba sa datim id-em";
            }
        } catch (SQLException e) {
            return e.getMessage();
        }
    }
}