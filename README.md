[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/tCLXqlpe)
# Tema2POO-2024-schelet
#### Readme


### Introducere
Pentru a realiza un sistem Air Traffic Control am creat urmatoarele clase:

* clasa parinte ``Airplane``, urmata de clasele copil ``NarrowBodyAirplane`` si ``WideBodyAirplane``

* clasa ``Runway`` in care am implementat comenzile, si cu ajutorul acestei clase am organizat
pistele de avion in functie de tipul de avion, in functie de urgenta de aterizare/decolare si
tot aici am ordonat avioanele in functie de prioritati

* clasa ``Main`` in care am apelat metodele create, si pentru a accesa mai usor elementele din
clasa ``Runway`` am folosit o `colectie de tip mapa`. Astfel, puteam sa accesez usor elementele
in functie de ce aveam eu nevoie, mi-a fost mult mai usor sa le selectez pe categorii.


### Comenzile implementate

1. Comanda `add_runway_in_use`

In momentul in care citeam din fisierul de input separam id-ul, utilitatea si tipul de avion, 
apoi in functie de ce tip de avion era (wide sau narrow body), stabileam tipul de comparator pentru
fiecare (daca era landing sau takeoff). Apoi cream o noua pista si o adaugam la colectia mea de piste.


2. Comanda `allocate_plane`

Separam odata cu citirea id-ul avionului, modelul, id-ul de zbor, punctul de plecare, destinatia si
id-ul pistei. Apoi trebuia sa stabilesc daca avionul decoleaza sau aterizeaza, si in functie de tipul
de avion (wide sau narrow) `id_plane.equals("wide body")`, cream un nou obiect de tipul `WideBodyAirplane`
sau `NarrowBodyAirplane` 
(` airplane = new WideBodyAirplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_LANDING, 0);`).
De asemenea, daca trebuia sa aterizeze sau sa decoleze de urgenta, marcam campul emergency cu 1.
In final, adaugam avionul la pista corespunzatoare id-ului astfel: `runway.addAirplane(airplane, timestamp);`.
In cazul in care adaugarea esua, tratam exceptiile si la plasam intr-un fisier cu erori. (Am folosit structura `Try catch`)


3. Comanda `flight_info`

Pentru aceasta comanda am apelat metoda `flight_info` din clasa `Runway`. 
Ca sa gasesc id-ul corespunzator zborului, parcurgeam colectia de piste, apoi dupa ce gaseam pista
corespunzatoare, cautam avionul cu id-ul respectiv si adaugam in output informatiile necesare.


4. Comanda `runway_info`

Pentru aceasta comanda am apelat metoda `Runway_Info` din clasa `Runway`.
Gaseam pista in functie de id-ul cesteia, apoi trebuia sa ma asigur daca este libera sau ocupata,
si marcam statusul cu `FREE` sau `OCCUPIED`, si afisam informatiile despre avioanele care aveau
statusul `Waiting_for_landing` sau `Waiting_for_takeoff`.


5. Comanda `permission_for_maneuver`

Pentru aceasta comanda am gasit pista in colectia de piste dupa id-ul acesteia, apoi am tratat
cazurile de exceptii si am apelat metoda `Runway_permission`.
Daca pista era pentru aterizare, trebuia sa atribui campului `permission_time` timestamp-ul initial
plus inca 10 minute, iar daca pista era de decolare, timestamp-ul plus 5 minute. 
Totoadata, prioritate aveau avioanele care trebuiau sa aterizeze/decoleze de urgenta, si odata ce le
selectam, setam statusul in functie de ce fel de pista era (aterizat/decolat).
De asemenea, trebuia sa ma asigur ca in timpul aterizarii, decolarii, pista este libera.









