# Pràctica 1 - Xarxes 2025-2026

## Membres del grup
- Enric Tomàs Julià
- Pau Ribalta Gabarró

## Modalitat
Pràctica realitzada en grup.

## Estratègia d'implementació
Hem separat la classe Main en dues classes: Client i Server.
El Client mostra el menú a l'usuari i envia les peticions al servidor.
El Server rep les peticions, accedeix a la base de dades i retorna els resultats.

## Tipus de connexió
Hem implementat un servidor interactiu. El client obre la connexió
just abans d'enviar cada petició i la tanca quan rep la resposta.