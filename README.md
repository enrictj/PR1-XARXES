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

La vostra feina consisteix a adaptar el programa `Main` per tal que funcioni en mode client-servidor. Així, haureu de separar la classe `
