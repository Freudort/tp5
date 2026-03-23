package models;

public class instruments { package graphique.tp5graphique.models;

    public class Instrument
    {
        private String nomInstrument;
        private int idInstrument;

        public Instrument(String nomInstrument, int idInstrument) {
            this.nomInstrument = nomInstrument;
            this.idInstrument = idInstrument;
        }

        public String getNomInstrument() {
            return nomInstrument;
        }

        public void setNomInstrument(String nomInstrument) {
            this.nomInstrument = nomInstrument;
        }

        public int getIdInstrument() {
            return idInstrument;
        }

        public void setIdInstrument(int idInstrument) {
            this.idInstrument = idInstrument;
        }

        public Instrument(int nbInstrument, String nomInstrument)
        {

        }

    }
}
