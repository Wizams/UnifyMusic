package it.univaq.disim.lpo.unifymusic.model;

import java.util.List;

public interface Riproducibile {

    String getNome();

    List<Brano> getBrani();

    //Calcola la durata totale in secondi sommando le durate dei singoli brani
    default int getDurataTotale(){
        List<Brano> brani = getBrani();
        if (brani == null){
            return 0;
        }
        int totale = 0;
        for (Brano b : brani) {
            if (b != null) {
                totale  += b.getDurataSecondi();
            }
        }
        return totale;
    }
}
