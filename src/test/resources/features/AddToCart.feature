Feature: Add to cart

Scenario: vérification Ajout au panier 

Given la page du produit est affichée

When cliquer sur "Ajouter au panier"

And acceder a la page de la caisse cliquer sur "Passer à la caisse"

Then Vérifier le produit "Pc De Bureau Gamer Lightgaming AMD Ryzen 5 8Go 256Go SSD GT610" est ajouter a la liste "Panier"
 