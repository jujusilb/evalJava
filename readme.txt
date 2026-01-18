evaluation java springbook

dependencies:
Lombok, jwttoken, MySQL drivers, spring web,
le visiteur se connecte au site, utilise pour cela une route qui est mappée a une methode d'un controlleur

cette methode, appelle un service pour pouvoir gerer une demande et le service va chercher le model en base et le renvois au controleur

une fois fait, le controleur le renvois a l'utilisateur via une vue dans le cadre d'un Template ou via un Json dans le cas d'une API

via la methode HTTP Post, l'utilisateur peut interagir avec l'application, il peut en effet créer un utilisateur (register) pour pouvoir ensuite s'y connecté (login)

une fois connecté a l'application, l'utilisateur recoit un "token" c'est un badge qui dispose de permission, lui ouvrant les porte de certaines zones de l'application

lorsqu'il fait une requete en tant qu'utilisateur connecté, il utilise le token dans le "header" de sa requete, afin de se signaler

l'application inspecte son token et lui ouvre (ou non) les acces aux méthode, le cas contraire, l'application lui renverra un code 403, lui signifiant qu'il n'a pas les acces.

le token participe a la securité de l'application mais aussi le système DTO
cela permet de créer des copie conforme des entité pour les envoyer a l'utilisateur, permettant ainsi qu'il ait toute les information mais en lui interdisant d'avoir acces en dur aux vraies entité

