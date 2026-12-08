class PredmetModel {
    private String naziv;
    private Double ects;

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null) {
            throw new IllegalArgumentException("Naziv predmeta ne može biti null!");
        }
        if (naziv.length() < 5 || naziv.length() > 100) {
            throw new IllegalArgumentException("Naziv predmeta mora imati između 5 i 100 znakova!");
        }
        this.naziv = naziv;
    }

    public Double getEcts() {
        return ects;
    }

    public void setEcts(Double ects) {
        if (ects == null) {
            throw new IllegalArgumentException("ECTS ne može biti null!");
        }
        if (ects < 5.0 || ects > 20.0) {
            throw new IllegalArgumentException("ECTS mora biti između 5.0 i 20.0!");
        }
        long desetine = Math.round(ects * 10.0);
        if (desetine % 5 != 0) {
            throw new IllegalArgumentException("Prva decimala ECTS-a može biti samo 0 ili 5!");
        }
        this.ects = ects;
    }
}