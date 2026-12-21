package it.univaq.disim.lpo.unifymusic.exception;

/**
 * Eccezione checked sollevata quando un utente tenta di eseguire un'operazione
 * per cui non possiede i permessi necessari (es. un {@code UtenteStandard} che
 * prova a modificare il catalogo riservato agli {@code Admin}).
 */
public class PermessoNegatoException extends Exception {

    /**
     * Crea una nuova eccezione con un messaggio di errore predefinito.
     */
    public PermessoNegatoException() {
        super("Operazione non consentita: permessi insufficienti.");
    }

    /**
     * Crea una nuova eccezione con un messaggio di errore personalizzato.
     *
     * @param message descrizione specifica del motivo del rifiuto
     */
    public PermessoNegatoException(String message) {
        super(message);
    }

    /**
     * Crea una nuova eccezione incapsulando la causa originale dell'errore.
     *
     * @param message descrizione specifica del motivo del rifiuto
     * @param cause eccezione sottostante che ha provocato l'errore
     */
    public PermessoNegatoException(String message, Throwable cause) {
        super(message, cause);
    }
}
