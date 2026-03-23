package models;

public class courscollectif { public class CoursCollectif
{
    private String nonCours;
    private int nbPlacesMaxi;
    private int ageMini;

    public CoursCollectif(String nonCours, int nbPlacesMaxi, int ageMini) {
        this.nonCours = nonCours;
        this.nbPlacesMaxi = nbPlacesMaxi;
        this.ageMini = ageMini;
    }

    public String getNonCours() {
        return nonCours;
    }

    public void setNonCours(String nonCours) {
        this.nonCours = nonCours;
    }

    public int getNbPlacesMaxi() {
        return nbPlacesMaxi;
    }

    public void setNbPlacesMaxi(int nbPlacesMaxi) {
        this.nbPlacesMaxi = nbPlacesMaxi;
    }

    public int getAgeMini() {
        return ageMini;
    }

    public void setAgeMini(int ageMini) {
        this.ageMini = ageMini;
    }
}
}
