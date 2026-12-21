package it.univaq.disim.lpo.unifymusic.service;

/**
 * Categorie di eventi registrabili da {@link LogService} nel file di log.
 * L'uso di un enum evita errori di battitura sulle etichette.
 */
public enum TipoEvento {
    /** Avvio dell'applicazione. */
    AVVIO_APPLICAZIONE,
    /** Chiusura dell'applicazione. */
    CHIUSURA_APPLICAZIONE,
    /** Aggiunta, modifica o rimozione di artisti, album o brani nel catalogo. */
    MODIFICA_CATALOGO,
    /** Creazione, modifica, rimozione di playlist o aggiornamento dei preferiti. */
    GESTIONE_PLAYLIST,
    /** Operazioni di riproduzione (play, pausa, cambio traccia, gestione coda). */
    RIPRODUZIONE,
    /** Salvataggio dello stato dell'applicazione su supporto persistente. */
    SALVATAGGIO_DATI,
    /** Caricamento dello stato dell'applicazione all'avvio. */
    CARICAMENTO_DATI,
    /** Errori o eccezioni registrate durante l'esecuzione. */
    ERRORE
}
