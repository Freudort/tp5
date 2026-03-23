package models;

public class cours { public class Cours
{
    private double prixCours;
    private int idCours;

    public Cours(double prixCours, int idCours) {
        this.prixCours = prixCours;
        this.idCours = idCours;
    }

    public double getPrixCours() {
        return prixCours;
    }

    public void setPrixCours(double prixCours) {
        this.prixCours = prixCours;
    }

    public int getIdCours() {
        return idCours;
    }

    public void setIdCours(int idCours) {
        this.idCours = idCours;
    }

    public Cours(int a, double b)
    {

    }

}
}
