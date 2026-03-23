package models;

public class coursindividuelle { public class CoursIndividuel extends Cours
{
    private Instrument lInstrument;

    public CoursIndividuel(double prixCours, int idCours,  Instrument instrument) {
        super(prixCours, idCours);
        this.lInstrument = instrument;
    }

    public double getPrix()
    {
        return 0;
    }

    public String getInfos()
    {
        return lInstrument.getNomInstrument();
    }
}
}
