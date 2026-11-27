# Questions – Answers

**(a) Why is the constructor of Loan not public?**

Le constructeur de `Loan` a une visibilité package-private. Ainsi, la création d'un prêt passe par `Member.borrow(Copy, LocalDate)`, qui vérifie d'abord la limite de prêts du membre et la disponibilité de l'exemplaire. Si n'importe quelle classe pouvait créer un prêt directement, elle pourrait contourner ces règles et produire des relations incohérentes.

**(b) How does your code guarantee the multiplicity 1..* of the authors of a book? Which multiplicity cannot be guaranteed by constructors?**

Le constructeur de `Book` exige un premier auteur non nul (`firstAuthor`), puis ajoute éventuellement d'autres auteurs. Un livre possède donc au moins un auteur dès sa création. En revanche, la multiplicité `0..*` des livres pour un auteur ne peut pas être garantie par le constructeur : un auteur peut exister sans livre. On peut la vérifier au niveau métier ou par une validation dédiée.

**(c) Why do the getters return unmodifiable views?**

Les getters renvoient `Collections.unmodifiableList(...)` pour empêcher le code externe de modifier directement les collections internes. Les liens entre les objets restent ainsi cohérents et les modifications passent par les méthodes prévues (`addAuthor`, `borrow`, `reserve`, etc.).

**(d) Figure 1 has isLate() : Boolean, your code is isLate(LocalDate today). Why? Is the diagram wrong?**

La méthode dépend de la date à laquelle on vérifie le retard. Le paramètre `today` rend cette date explicite et permet des tests reproductibles, sans dépendre de l'horloge réelle de l'ordinateur. Le diagramme du domaine reste une vue conceptuelle simplifiée ; il n'est pas nécessairement faux, mais le diagramme de conception peut préciser ce paramètre.

**(e) What happens when a student becomes a teacher? Propose another design.**

Avec l'héritage `StudentMember` / `TeacherMember`, un objet étudiant ne devient pas automatiquement enseignant : sa classe et sa limite de prêts (5 ou 10) sont déterminées par son type. Une autre conception consiste à séparer le membre de son statut ou de son profil d'emprunt, par exemple avec une stratégie `LoanPolicy` (`StudentLoanPolicy`, `TeacherLoanPolicy`). On peut alors remplacer la politique sans remplacer l'objet membre.

**(f) Which associations did you make bidirectional? What does a bidirectional association cost?**

Les associations Book–Author, Book–Copy, Copy–Loan, Member–Loan, Book–Reservation et Member–Reservation sont navigables dans les deux sens dans cette solution. Le coût est la complexité de maintenance : chaque création ou suppression doit mettre à jour les deux extrémités, sinon les objets peuvent présenter des informations contradictoires. Cela augmente aussi le nombre de références conservées en mémoire.
