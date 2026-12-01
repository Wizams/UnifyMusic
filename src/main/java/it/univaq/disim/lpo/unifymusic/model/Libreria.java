package it.univaq.disim.lpo.unifymusic.model;

import java.util.*;

// Contiene i cataloghi di artisti, album e brani.
public class Libreria {

    private Catalogo<Artista> artisti;
    private Catalogo<Album> album;
    private Catalogo<Brano> brani;

    // Crea una libreria con tre cataloghi vuoti.
    public Libreria() {
        artisti = new Catalogo<>();
        album = new Catalogo<>();
        brani = new Catalogo<>();
    }

    // Restituisce il catalogo degli artisti.
    public Catalogo<Artista> getArtisti() {
        return artisti;
    }

    // Restituisce il catalogo degli album.
    public Catalogo<Album> getAlbum() {
        return album;
    }

    // Restituisce il catalogo dei brani.
    public Catalogo<Brano> getBrani() {
        return brani;
    }

    // Sostituisce il catalogo degli artisti, impedendo di assegnare null.
    public void setArtisti(Catalogo<Artista> artisti) {
        if (artisti == null) {
            throw new IllegalArgumentException(
                    "Il catalogo degli artisti non può essere null."
            );
        }

        this.artisti = artisti;
    }

    // Sostituisce il catalogo degli album, impedendo di assegnare null.
    public void setAlbum(Catalogo<Album> album) {
        if (album == null) {
            throw new IllegalArgumentException(
                    "Il catalogo degli album non può essere null."
            );
        }

        this.album = album;
    }

    // Sostituisce il catalogo dei brani, impedendo di assegnare null.
    public void setBrani(Catalogo<Brano> brani) {
        if (brani == null) {
            throw new IllegalArgumentException(
                    "Il catalogo dei brani non può essere null."
            );
        }

        this.brani = brani;
    }

    // Restituisce gli album dell'artista indicato presenti nel catalogo.
    // Se non trova corrispondenze, restituisce una lista vuota.
    public List<Album> getAlbumDi(Artista artista) {
        if (artista == null) {
            throw new IllegalArgumentException(
                    "L'artista non può essere null."
            );
        }

        // La lambda accetta un album se il suo artista
        // è uguale all'artista cercato, secondo equals.
        CriterioFiltro<Album> filtro = elemento -> {
            return artista.equals(elemento.getArtista());
        };

        // Applica il filtro agli album e restituisce i risultati.
        return album.filtra(filtro);
    }

    // Restituisce i brani dell'artista indicato presenti nel catalogo.
    // Se non trova corrispondenze, restituisce una lista vuota.
    public List<Brano> getBraniDi(Artista artista) {
        if (artista == null) {
            throw new IllegalArgumentException(
                    "L'artista non può essere null."
            );
        }

        // La lambda accetta un brano se il suo artista
        // è uguale all'artista cercato, secondo equals.
        CriterioFiltro<Brano> filtro = elemento -> {
            return artista.equals(elemento.getArtista());
        };

        // Applica il filtro ai brani e restituisce i risultati.
        return brani.filtra(filtro);
    }
}