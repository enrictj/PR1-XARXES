# Primera pràctica
**Xarxes — Curs 2025-2026**  
**Grau en Enginyeria Informàtica**

---

## Base de dades de videojocs en línia

Una empresa de lloguer de videojocs té un ordinador amb una petita base de dades de videojocs. Qualsevol botiga de l'empresa hi hauria de poder accedir per consultar, afegir o eliminar videojocs. Actualment, el software de la base de dades (que va ser programat en Java) només es pot fer servir des d'un únic ordinador. Així, l'objectiu de la pràctica consisteix a adaptar el software per tal que funcioni en remot, amb un model client-servidor.

---

## La versió local

A la carpeta "Pràctica 1" de la secció de recursos de l'assignatura del campus virtual trobareu una versió local del software plenament funcional. Aquesta està basada en una pràctica de l'assignatura de Programació II que molts de vosaltres recordareu. Però no és exactament el mateix codi. Els canvis principals inclouen la regeneració de la base de dades d'exemple com un programa separat i que s'ha afegit l'opció d'inserir nous videojocs.

Tot i que la informació dels videojocs s'emmagatzema en el fitxer binari `videogamesDB.dat`, hi ha una carpeta (anomenada `VideoGames`) que conté uns quants fitxers de text amb informació de videojocs per tal que sigui possible regenerar la base de dades d'exemple còmodament.

Per regenerar la base de dades només cal que executeu la classe `GenerateVideoGamesDB`. Aquesta 'reseteja' la base de dades. Tot seguit, llegeix el fitxer `videogames.txt`, que conté el llistat dels fitxers de la carpeta `VideoGames`, i després llegeix cadascun dels fitxers per afegir els videojocs a la base de dades.

La classe `Main`, que també és executable, es limita a fer servir la base de dades tal com la troba. Si el fitxer `videogamesDB.dat` encara no existeix, el crearà buit.

La vostra feina consisteix a adaptar el programa `Main` per tal que funcioni en mode client-servidor. Així, haureu de separar la classe `Main.java` en dos (`Server.java` i `Client.java`). El programa `GenerateVideoGamesDB` se suposa que l'anirà a executar un treballador de l'empresa de forma local. Per tant, aquest no cal que l'adapteu (haurà d'estar a l'ordinador del servidor).

---

## Classes del projecte

Ara mateix el projecte consta de sis classes:

- **`VideoGameInfo`**: conté la informació d'un videojoc.
- **`VideoGameInfoReader`**: només té el mètode `readVideoGameFile` que llegeix el fitxer d'un videojoc.
- **`VideoGamesDB`**: conté els mètodes propis de la base de dades.
- **`PackUtils`**: eines d'empaquetat i desempaquetat de dades.
- **`GenerateVideoGamesDB`**: programa que regenera la base de dades.
- **`Main`**: programa principal amb les diverses opcions esmenades.

Vosaltres substituireu la classe `Main` per les dues classes:

- **`Server`**: espera ordres del Client i accedeix a la base de dades per complir-les.
- **`Client`**: mostra el menú d'opcions i es connecta al Server perquè les executi.

---

## Informació d'un videojoc

Tal com podeu veure a la classe `VideoGameInfo`, la informació d'un videojoc és:

- **`title`**: el títol, un `String` limitat a 24 caràcters.
- **`series`**: la sèrie, un `String` limitat a 19 caràcters.
- **`publisher`**: l'editor, un `String` limitat a 18 caràcters.
- **`year`**: l'any de publicació, que és un `short`.
- **`sales`**: la quantitat de vendes, que és un `int`.

Algunes de les funcionalitats del programa requeriran que envieu (o rebeu) la informació d'un videojoc per la xarxa. Per tal de fer-ho, podeu fer servir els mètodes `toBytes()` i `fromBytes(byte[])` de la classe `VideoGameInfo` que converteixen la informació del videojoc en un buffer de bytes, i a la inversa, i llavors enviar-ho amb el mètode `write(byte[])` o rebre-ho amb `readFully(byte[])`, de les classes `DataOutputStream` i `DataInputStream`, respectivament.

---

## Adaptació del programa

Si executeu el programa `Main` tal com està veureu que us dóna una sèrie d'opcions:
Menú d'opcions:
1 - Llista els títols dels videojocs.
2 - Mostra la informació d'un videojoc.
3 - Afegeix un videojoc.
4 - Elimina un videojoc.
5 - Sortir.
Escull una opció:

La vostra tasca és fer que sigui el `Client` qui mostri les opcions i el `Server` qui les executi. A l'hora d'adaptar el programa a un model client-servidor teniu dues opcions:

a) Si feu un **servidor concurrent**, haureu d'assegurar-vos que l'accés a la base de dades és excloent (podeu fer servir mètodes o blocs `synchronized`).

b) Si feu un **servidor interactiu**, llavors el client hauria d'obrir la connexió just abans d'enviar cada petició al servidor, i tancar-la tan bon punt arribi la resposta (per tal de tenir el servidor ocupat el menor temps possible).

El client ha de tractar l'error de servidor no disponible. Podeu donar un missatge (e.g. `"Impossible connectar amb el servidor."`) o que el mateix programa reintenti connectar-se cada poc temps.

Només el servidor podrà accedir a la base de dades. Per tant, podríeu començar per moure el codi del client cap a una nova carpeta. En aquesta carpeta posaríeu la classe `Client` i una còpia de les classes `VideoGameInfo` i `PackUtils`.

Quan l'usuari esculli una opció, l'heu d'enviar al servidor (podeu fer servir `writeInt` i `readInt`) juntament amb la informació necessària per a la seva execució. El servidor us enviarà una resposta (el format dependrà de cada cas i de l'èxit o no de la comanda), que imprimireu.

Per la seva banda, el servidor esperarà les peticions, les executarà i enviarà les respostes. Si voleu, podeu fer que imprimeixi informació per facilitar la depuració del codi.

### 1 - Llista els títols dels videojocs

El client envia l'opció `1`. El servidor respondrà amb la llista dels títols. Primer enviarà el nombre de videojocs i, tot seguit, tants `String`s com títols (feu servir `writeUTF` i `readUTF`).

### 2 - Mostra la informació d'un videojoc

Després de demanar el títol o part del títol del videojoc a l'usuari, el client enviarà l'opció `2` i el text a cercar. El servidor cercarà el títol a la base de dades, enviarà un missatge indicant si l'ha trobat o no (si opteu per fer servir un booleà, podeu usar `writeBoolean` i `readBoolean`), i, en cas afirmatiu, enviarà la informació del videojoc convenientment empaquetada (amb `toBytes`). El client rebrà el missatge que indica si el videojoc està a la base de dades. Si hi és, rebrà la informació del videojoc, la desempaquetarà i la mostrarà. En cas contrari mostrarà el missatge de `"Videojoc no trobat."`.

### 3 - Afegeix un videojoc

Després de demanar a l'usuari les dades del videojoc i crear l'objecte `VideoGameInfo` corresponent, el client enviarà l'opció `3` i la informació empaquetada. El servidor rebrà aquesta informació i intentarà inserir el videojoc. Respondrà amb un missatge indicant si ho ha pogut fer. En cas negatiu, el client imprimirà `"Aquest videojoc ja estava a la base de dades."`.

### 4 - Elimina un videojoc

Després de demanar el títol o part del títol del videojoc a l'usuari, el client enviarà l'opció `4` i el text que ha introduït l'usuari. El servidor intentarà esborrar aquest videojoc. Respondrà amb un missatge indicant si ho ha pogut fer. En cas negatiu, el client haurà d'imprimir `"Videojoc no trobat."`.

### 5 - Sortir

Si el vostre servidor és **concurrent** i teniu la connexió oberta tota l'estona, el client enviarà l'opció `5`, tancarà la connexió i sortirà del programa. El servidor, en rebre l'opció `5` també tancarà aquesta connexió, però no sortirà, ja que pot atendre altres clients.

Si heu fet un **servidor interactiu**, en aquest punt la connexió hauria d'estar tancada, per tant, el client pot sortir directament sense notificar res al servidor.

El servidor no té per què incloure cap mecanisme de sortida. La idea és que es quedi executant indefinidament fins que no el mateu amb un `^C` (control + C) o un `kill`.

---

## Avaluació

- La pràctica s'ha d'implementar en llenguatge **Java** i s'ha d'executar correctament en una plataforma **Linux**.
- La pràctica es lliurarà via Campus Virtual (CV), dins l'apartat Activitats.
- Es recomana posar comentaris dins els fitxers `.java` que ajudin a interpretar el codi.
- La pràctica s'ha de resoldre **individualment** o en **grups de màxim 2 persones**.
- Com a comentaris de l'activitat heu d'indicar com a mínim:
  - Si la pràctica s'ha realitzat de forma individual o en grup.
  - Els membres que componen el grup.
  - Comenteu breument l'estratègia emprada en la implementació.
  - Definiu si feu la connexió concurrent o interactiva.

---

## Aspectes a tenir en compte

Alguns aspectes que heu de tenir en compte a l'hora de realitzar les vostres pràctiques i que puntuaran negativament si no els teniu en compte, encara que la pràctica funcioni:

- Nitidesa en el codi (tabulació correcta, no fer càlculs innecessaris, utilització correcta dels recursos de la màquina...).
- Utilitzar estructures algorísmiques adients per als problemes a resoldre.
- Poseu noms de variables entenedors.
- Llegiu atentament l'enunciat i no implementeu funcionalitats diferents de les demanades.

Per poder enviar tots els fitxers sense problemes els podeu comprimir utilitzant la comanda `tar` de la següent forma:

Suposant que teniu el codi dins la carpeta `prac1` podeu fer:

```bash
cd prac1
tar cvzf prac1.tar.gz *
```

El resultat és el fitxer `prac1.tar.gz` que conté tots els fitxers de la carpeta `prac1`.

> Abans de comprimir la carpeta, esborreu els fitxers `.class`.

---

## Punt extra

Es valora amb **1 punt extra** l'ús i presentació de la pràctica via GitHub.

La publicació via aquest canal **NO** exclou la presentació via Campus Virtual.

Aquest punt extra se suma a la nota global de la pràctica essent com a màxim un **10** (no 11).

En cas de la realització de la pràctica en grup, només és necessari que el repositori estigui en un dels dos membres.

En cas de realització de la pràctica en grup, les aportacions de codi al repositori han de ser **equilibrades** entre els membres del grup.

El repositori ha de ser en tot moment de caràcter **privat** i pot contenir els commits que s'hagin anat realitzant durant el seu desenvolupament. No es valora (ni negativament ni positivament) qualsevol commit intermig.

No es permet la realització de commits posteriors a la data d'entrega de la pràctica. Aquest fet invalida directament el punt extra. Si es desitja fer-ho cal crear una nova branca que no sigui la de l'entrega.

Per aconseguir el punt extra cal complir:

- Una de les 2 accions:
  - Realitzar una invitació del repositori a [albert.rovira@udl.cat](mailto:albert.rovira@udl.cat) amb permisos d'administració abans de la data límit d'entrega de la pràctica.
  - En cas de no poder realitzar la invitació en mode administrador, cal fer la invitació igual i a part adjuntar al CV una captura de pantalla de la secció "Insights > Contributors" on es mostra la contribució de cada alumne al codi realitzat.
- Que el repositori sigui clonable i executable sense haver de configurar ni canviar cap fitxer.
- Que el repositori inclogui a l'arrel un fitxer `readme.md` formatejat correctament indicant la mateixa informació que en l'entrega de l'activitat dins el campus virtual.
