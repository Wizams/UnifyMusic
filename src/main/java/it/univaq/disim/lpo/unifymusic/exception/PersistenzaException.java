package it.univaq.disim.lpo.unifymusic.exception;

/**
 * Eccezione checked sollevata quando si verifica un errore durante il salvataggio
 * o il caricamento dello stato dell'applicazione (es. file JSON mancante, illeggibile
 * o corrotto).
 */
public class PersistenzaException extends Exception {

    /**
     * Crea una nuova eccezione con un messaggio di errore predefinito.
     */
    public PersistenzaException() {
        super("Errore durante il salvataggio o il caricamento dei dati.");
    }

    /**
     * Crea una nuova eccezione con un messaggio di errore personalizzato.
     *
     * @param message descrizione specifica del problema di persistenza
     */
    public PersistenzaException(String message) {
        super(message);
    }

    /**
     * Crea una nuova eccezione incapsulando l'errore tecnico di basso livello
     * (es. una {@code IOException}).
     *
     * @param message descrizione specifica del problema di persistenza
     * @param cause eccezione tecnica originale che ha provocato il fallimento
     */
    public PersistenzaException(String message, Throwable cause) {
        super(message, cause);
    }
}
