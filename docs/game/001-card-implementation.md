# Implementazione della carta

Ogni carta è rappresentata nel codice dalla classe `Card`.

```java
private final String sprite;
private final String name;
private final String description;
private final CardRarity rarity;
private final int maxHealth;

private int health;
private int level;
private long exp;

private int atk;
private int def;

private HashMap<String, Integer> items;
```

## Attributi

- **`sprite`**: percorso dell'immagine della carta.
- **`name`** e **`description`**: nome e descrizione della carta, caricati dal file JSON.
- **`rarity`**: rarità della carta, rappresentata dall'enum `CardRarity`.
- **`maxHealth`**: vita massima iniziale della carta. È final e viene impostata una sola volta dal costruttore insieme alla vita iniziale.
- **`health`**: vita corrente della carta. Viene modificata durante il gioco e nei combattimenti.
- **`level`** e **`exp`**: livello ed esperienza della carta. Entrambi sono modificabili durante il gioco.
- **`atk`** e **`def`**: valori di attacco e difesa caricati da JSON.
- **`items`**: oggetti associati alla carta. Il valore è una mappa `HashMap<String, Integer>`, dove la chiave è l'`internalId` dell'oggetto e il valore è la quantità posseduta.

Gli attributi identificativi e le statistiche iniziali sono gestiti da Lombok tramite `@Data`. I dati mutabili possono essere modificati con i setter generati, mentre `sprite`, `name`, `description`, `rarity` e `maxHealth` sono final.

### Rarità

La rarità è rappresentata dall'enum `CardRarity`:

```java
public enum CardRarity {
    COMMON,
    UNCOMMON,
    RARE,
    EPIC
}
```

Il caricamento da JSON converte il nome della rarità in maiuscolo e lo trasforma in un valore dell'enum, ad esempio `common` diventa `CardRarity.COMMON`.

#### Oggetti associati alla carta

Una carta può associare al massimo quattro tipi diversi di oggetti. Il limite viene controllato in base alla dimensione della mappa `items`, non al numero totale delle quantità possedute.

```java
public void addItem(Item item) {
    if (!items.containsKey(item.getInternalId()) && items.size() >= 4) {
        throw new InventoryFullException();
    }

    items.compute(item.getInternalId(), (k, v) -> {
        if (v == null) {
            return 1;
        }
        return v + 1;
    });
}
```

Il metodo `useItem(String itemId, int quantity)` consuma una quantità dell'oggetto associato alla carta. Se l'identificatore non esiste o la quantità disponibile è insufficiente, viene sollevata un'`IllegalArgumentException`.

La quantità viene rimossa dalla mappa quando arriva a zero e, se l'oggetto è presente nel repository, viene applicato il relativo effetto alla carta tramite `Item.useItem(Card)`. Se l'identificatore non è presente nel repository viene sollevata `ItemNotFound`.

#### Caricamento delle carte

`CardRepository` legge `/cards.json` dal classpath durante la propria inizializzazione. Le carte vengono raggruppate in una `ConcurrentHashMap<CardRarity, List<Card>>` usando la rarità come chiave.

Ogni carta parte dal livello 0 e dall'esperienza 0. L'esperienza e il livello verranno poi modificati dal gioco o caricati dal salvataggio.

Una voce del JSON ha questa forma:

```json
{
  "name": "Leporillo",
  "description": "Un piccolo abitante del bosco, rapido e curioso.",
  "attack": 2,
  "defense": 2,
  "health": 20,
  "sprite": "/assets/cards/common/leporillo.png"
}
```

Il repository espone i metodi `getCardsByRarity`, `getAllCards` e `getCardByName`. La ricerca per nome è case-insensitive.

##### Persistenza

La persistenza dei dati mutabili della carta avviene tramite il record `CardSave`:

```java
public record CardSave(
    String cardName,
    int level,
    long exp,
    int currentHealth,
    HashMap<String, Integer> itemIds
) { }
```

Quando viene salvata una carta, vengono conservati nome, livello, esperienza, vita corrente e oggetti associati. Durante il caricamento, `CardSave.toCard()` recupera la carta dal `CardRepository`, la personalizza con i dati salvati e copia gli oggetti nella mappa della carta.

Il livello viene incrementato da `Card.addExp(long gainedExp)`: il metodo aggiunge i punti esperienza alla carta e controlla la soglia del livello successivo, calcolata come `5 * level² + 50 * level + 100`. Il livello può quindi aumentare più volte con un'unica assegnazione di esperienza.
