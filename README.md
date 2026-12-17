# EETAC Escape · Insígnies del jugador (backend)

Aniol Cortada
Segon mínim de DSA 
Exercici 1

## Implementació

El servei `BadgeService` ens dona la ruta `GET /user/{userId}/badges/`. Retorna una llista JSON amb el nom de cada insígnia i l’URL de la imatge.

El servidor tria una de dues llistes fictícies segons l’identificador del jugador. La consulta no accedeix a la base de dades.

## Proves amb Swagger

Les dues peticions han retornat HTTP 200.

`GET /dsaApp/user/2/badges/` — Mestre de les pistes i Explorador del campus.
`GET /dsaApp/user/1/badges/` — Expert en cafè i Caçador de fragments.



