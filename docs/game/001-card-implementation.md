### Implementazione della carta

Ogni carta sarà rappresentata nel codice da un oggetto con i seguenti attributi:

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

private HashSet<Item> items;
```

#### Attributi

- **`sprite`**: path della carta della creatura.
- **`name`** e **`description`**: nome e descrizione della carta, caricati dal file JSON che contiene i dati delle carte.
- **`rarity`**: rarità della carta, rappresentata dall’enum `CardRarity`.
- **`maxHealth`**: vita massima della carta. Immutabile durante il gioco
- **`health`**: vita della carta. Sono modificabili durante il gioco, la vita diminuisce durante i combattimenti.

- **`level`** e **`exp`**: livello ed esperienza della carta. Sono modificabili durante il gioco; il livello aumenta quando la carta raggiunge la soglia di esperienza prevista.
- **`atk`** e **`def`**: valori di attacco e difesa, modificabili quando la carta sale di livello.
- **`items`**: inventario degli oggetti associati alla carta. La struttura è un hashset per evitare duplicati

#### Oggetti equipaggiabili

Ogni creatura potrà equipaggiare al massimo **quattro oggetti**.
