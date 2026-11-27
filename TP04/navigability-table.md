# Part B – Table of navigability

| Association | Direction(s) retenue(s) | Needed by |
|---|---|---|
| Member – Loan | Member → Loan et Loan → Member | `Member.getLoans()` et retrouver le membre depuis un prêt |
| Copy – Loan | Copy → Loan et Loan → Copy | `Copy.getCurrentLoan()` et retrouver l'exemplaire depuis le prêt |
| Book – Copy | Book → Copy et Copy → Book | compter les exemplaires disponibles et retrouver le livre d'un exemplaire |
| Member – Reservation | Member → Reservation et Reservation → Member | consulter les réservations d'un membre et retrouver leur propriétaire |
| Book – Reservation | Book → Reservation et Reservation → Book | trouver la première réservation d'un livre et retrouver le livre réservé |
| Book – Author | Book ↔ Author | consulter les auteurs d'un livre et les livres d'un auteur |

Les associations sont bidirectionnelles dans l'implémentation lorsque les scénarios ont besoin d'accéder aux deux extrémités. Cela impose de synchroniser les deux côtés à chaque ajout ou création.
