package com.example.lv07.controller;

import com.example.lv07.model.Osoba;
import com.example.lv07.model.OsobaModel;
import model.OsobaView;

public class OsobaController {
    private OsobaModel model;
    private OsobaView view;

    public OsobaController(OsobaModel model, OsobaView view) {
        this.model = model;
        this.view = view;
    }

    public Osoba dajOsobuPoId(Integer id) {
        Osoba osoba = model.dajOsobuPoId(id);
        if (osoba == null) {
            view.setPoruka("Osoba nije pronadjena!");
        } else {
            view.setPoruka(osoba.toString());
        }
        return osoba;
    }

    public void azurirajIme(Integer id) {
        try {
            model.azurirajOsobu(id, view.getUlazniTekst(), null, null, null, null, null);
            view.setPoruka("Ime je uspjesno azurirano!");
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void dajOsobeIzTxtDatoteke(String putanja) {
        try {
            model.napuniPodatkeIzTxtDatoteke(putanja);
            view.setPoruka("Podaci su uspjesno ucitani iz TXT datoteke!");
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }

    public void dajOsobeIzXmlDatoteke(String putanja) {
        try {
            model.napuniPodatkeIzXmlDatoteke(putanja);
            view.setPoruka("Podaci su uspjesno ucitani iz XML datoteke!");
        } catch (Exception e) {
            view.setPoruka("Greska: " + e.getMessage());
        }
    }
}