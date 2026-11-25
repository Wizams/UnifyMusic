package it.univaq.disim.lpo.unifymusic.model;

public class ArtistaSolista extends Artista {
    private String nomeReale;

    //Costruttore
    public ArtistaSolista(String id, String nomeArte, String biografia, GenereMusicale genere, String nomeReale) {
        super(id, nomeArte, biografia, genere);
        this.nomeReale = nomeReale;
    }

    //Metodo astratto di Artista
    @Override
    public String getDescrizione() {
        String nomeA = (getNomeArte() != null) ? getNomeArte() : "Sconosciuto";
        String nomeR = (nomeReale != null) ? nomeReale : "";
        String gen = (getGenere() != null) ? getGenere().getEtichetta() : "";
        return "Artista solista: " + nomeA + " (" + nomeR + ") " + "- " + gen;
    }

    //Getter e Setter
    public String getNomeReale() {
        return nomeReale;
    }

    public void setNomeReale (String nomeR) {
        this.nomeReale = nomeR;
    }
}
