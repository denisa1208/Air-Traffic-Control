## Bonus

Aceasta propunere introduce o noua functionalitate in Sistemul de Control al Traficului Aerian 
prin definirea unei clase `Checkpoints`. Aceasta functionalitate ofera urmarirea in timp real 
a locatiei avionului de-a lungul rutei, incluzand tarile si orasele prin care trece. Scopul 
imbunatatirii este de a oferi utilizatorului o vizualizare detaliata a pozitiei curente a avionului
si informatii mai precise despre ruta.


### Atribute clasa Checkpoints

Clasa Checkpoints va include urmatoarele atribute:

- Lista de Rute: Monitorizeaza traseele predefinite ale avioanelor, incluzand punctele de origine si destinatie.

- Orele de Decolare si Aterizare: Ofera informatii despre orele planificate si reale, pentru o urmarire mai precisa.

- Intarzieri: Inregistreaza orice devieri de la program, pentru o transparenta mai mare.


### Clasa interna Country

Clasa Country reprezinta tarile prin care trece avionul. Aceasta va retine o lista a avioanelor care traverseaza
teritoriul tarii respective.


### Clasa derivata `Cities`

Clasa Cities, derivata din clasa Country, retine toate orasele prin care trec avioanele. Pentru fiecare oras, 
se va pastra o lista de avioane asociate.

### Metode implementate

Ca metode, am putea implementa:

- Afisarea informatiilor despre statusul avionului: ofera detalii precum tara si orasul in care se 
afla avionul la un moment dat.


- Calcularea timpului estimat pana la aterizare: determina timpul ramas pana la destinatie, pe baza
rutei si a vitezei curente.