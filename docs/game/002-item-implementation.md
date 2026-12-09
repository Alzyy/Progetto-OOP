### Implementazione dell'oggetto

Ogni oggetto equipaggiabile è rappresentato nel codice da un'istanza della classe `Item` con i seguenti attributi:

```java
private final String internalId;
private final String name;
private final String sprite;
private final String description;
```

#### Attributi

- **`internalId`**: identificatore univoco usato dal gioco per riconoscere l'oggetto. È anche la chiave con cui `ItemRepository` memorizza l'oggetto.
- **`name`**: nome visualizzato dell'oggetto.
- **`sprite`**: percorso dell'immagine dell'oggetto, relativo alle risorse dell'applicazione.
- **`description`**: descrizione dell'effetto o della funzione dell'oggetto.

Gli attributi sono `final`: i dati identificativi e descrittivi non cambiano durante la partita. La classe usa Lombok (`@Data` e `@AllArgsConstructor`) per generare il costruttore e i metodi di accesso, oltre ai metodi standard per il confronto e la rappresentazione dell'oggetto.

#### Caricamento dei dati

I dati degli oggetti sono definiti in `items.json`, una risorsa presente nel classpath. `ItemRepository` la legge durante la propria inizializzazione, crea un oggetto `Item` per ogni voce e lo inserisce in una `ConcurrentHashMap` usando `internalId` come chiave.

Ogni voce del JSON contiene i campi `internal_id`, `name`, `sprite` e `description`. Per esempio:

```json
{
	"health_potion": {
		"internal_id": "health_potion",
		"name": "Health Potion",
		"sprite": "assets/items/health_potion.png",
		"description": "Restores 50 health points."
	}
}
```

Il nome della proprietà esterna (`health_potion`) organizza la voce nel JSON; l'identificatore usato dal repository è il valore di `internal_id`. Se `/items.json` non è disponibile o non può essere letto, il caricamento segnala l'errore tramite `IllegalStateException`.
### 