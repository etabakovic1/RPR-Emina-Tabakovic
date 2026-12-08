class PredmetView {
    private String ulazniNaziv;
    private String ulazniEcts;
    private String izlazniTekst;

    public String getUlazniNaziv() {
        return ulazniNaziv;
    }

    public void setUlazniNaziv(String ulazniNaziv) {
        this.ulazniNaziv = ulazniNaziv;
    }

    public String getUlazniEcts() {
        return ulazniEcts;
    }

    public void setUlazniEcts(String ulazniEcts) {
        this.ulazniEcts = ulazniEcts;
    }

    public String getIzlazniTekst() {
        return izlazniTekst;
    }

    public void setIzlazniTekst(String izlazniTekst) {
        this.izlazniTekst = izlazniTekst;
    }

    public void prikaziPoruku() {
        System.out.println(this.izlazniTekst);
    }
}