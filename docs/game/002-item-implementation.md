### Implementazione dell'oggetto

Ogni oggetto è rappresentato nel codice dalla classe `Item`.

```java
private final String internalId;
private final String name;
private final String sprite;
private final String description;
```

#### Attributi

- **`internalId`**: identificatore univoco usato dal gioco per riconoscere l'oggetto. È anche la chiave con cui viene memorizzato negli inventari.
- **`name`**: nome visualizzato dell'oggetto.
- **`sprite`**: percorso dell'immagine dell'oggetto, relativo alle risorse dell'applicazione.
- **`description`**: descrizione dell'effetto o della funzione dell'oggetto.

Gli attributi sono `final` perché i dati dell'oggetto non cambiano durante la partita. La classe usa Lombok (`@Data` e `@AllArgsConstructor`) per generare costruttore, getter e setter final, metodi `equals`, `hashCode` e `toString`. È inoltre presente un override personalizzato di `toString()`.

#### Caricamento dei dati

I dati degli oggetti sono definiti in `/items.json`, una risorsa presente nel classpath. `ItemRepository` la legge durante la propria inizializzazione, crea un oggetto `Item` per ogni voce e lo inserisce in una `ConcurrentHashMap<String, Item>` usando `internalId` come chiave.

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

La chiave esterna della voce (`health_potion`) organizza il JSON, ma l'identificatore effettivamente usato dal repository è il valore di `internal_id`.

Se `/items.json` non è disponibile o non può essere letto, il caricamento solleva un'`IllegalStateException`.

#### Inventario del giocatore

Il giocatore possiede un inventario separato dalle carte, rappresentato da una `HashMap<String, Integer>`:

```java
private final HashMap<String, Integer> items;
```

La chiave è l'`internalId` dell'oggetto e il valore è la quantità disponibile.

- `addItem(Item item)` aggiunge un oggetto all'inventario oppure incrementa la quantità esistente.
- `hasItem(String internalId)` verifica se almeno una quantità dell'oggetto è presente.
- `consumeItem(String internalId)` ne consuma un'unità e rimuove la voce quando la quantità arriva a zero.
- `removeItem(Item item)` rimuove completamente l'oggetto dall'inventario.

La mappa dell'inventario viene salvata integralmente nel `PlayerSave`.

#### Oggetti associati alle carte

Ogni carta possiede una propria mappa `HashMap<String, Integer> itemIds`. Questa mantiene le quantità degli oggetti equipaggiati o associati alla singola carta.

Una carta può contenere al massimo quattro identificatori di oggetti diversi. Il limite viene verificato in `Card.addItem()` sulla dimensione della mappa, non sulla somma delle quantità.

```java
public void useItem(String itemId, int quantity) {
    Integer itemSave = items.get(itemId);
    if (itemSave == null || itemSave < quantity) {
        throw new IllegalArgumentException("Not enough items or item not found");
    }

    items.computeIfPresent(itemId, (k, v) -> v - quantity);

    if (itemSave == null || itemSave <= 0) {
        items.remove(itemId);
    }
}
```

Il metodo controlla prima la quantità disponibile e decrementa la voce tramite `computeIfPresent`. Tuttavia, il controllo finale usa ancora `itemSave`, cioè il valore precedente al decremento, quindi non rimuove automaticamente la voce quando la quantità residua arriva a zero. La logica corretta deve controllare il nuovo valore restituito dal `computeIfPresent` oppure rimuovere l'elemento direttamente quando `v - quantity <= 0`.