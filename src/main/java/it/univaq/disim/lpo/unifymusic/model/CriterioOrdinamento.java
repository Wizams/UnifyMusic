package it.univaq.disim.lpo.unifymusic.model;

import java.util.Comparator;

public enum CriterioOrdinamento {

    TITOLO_CRESCENTE,
    TITOLO_DECRESCENTE,
    DURATA_CRESCENTE,
    DURATA_DECRESCENTE;

    public Comparator<Brano> getComparator(){
        switch(this){
            case TITOLO_CRESCENTE:
                return (b1, b2) -> confrontaTitoli(b1, b2);
            case TITOLO_DECRESCENTE:
                return (b1, b2) -> confrontaTitoli(b2, b1);
            case DURATA_CRESCENTE:
                return (b1, b2) -> Integer.compare(b1.getDurataSecondi(), b2.getDurataSecondi());
            case DURATA_DECRESCENTE:
                return (b1, b2) -> Integer.compare(b2.getDurataSecondi(), b1.getDurataSecondi());
            default:
                return (b1, b2) -> 0;
        }
    }

    private static int confrontaTitoli(Brano b1, Brano b2) {
        String t1 = (b1.getTitolo() != null) ? b1.getTitolo() : "";
        String t2 = (b2.getTitolo() != null) ? b2.getTitolo() : "";
        return t1.compareToIgnoreCase(t2);
    }
}
