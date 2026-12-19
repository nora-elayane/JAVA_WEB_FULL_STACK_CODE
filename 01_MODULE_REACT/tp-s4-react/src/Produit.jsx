import "./Produit.css";
export default function Produit() {
  var produits = [
    { id: 1, nom: "Clavier", prix: 150, stock: 12, promo: false },
    { id: 2, nom: "Souris", prix: 80, stock: 0, promo: false },
    { id: 3, nom: "Écran", prix: 1200, stock: 5, promo: true },
    { id: 4, nom: "Casque", prix: 300, stock: 3, promo: true },
    { id: 5, nom: "Webcam", prix: 250, stock: 0, promo: false },
  ];

  return (
    <>
      {produits.map(function (item) {
        return (
          <ol key={produits.indexOf(item)}>
            <li>{item.nom}</li>
            <li className={item.promo ? "barre" : null}>{item.prix} DH</li>
            {item.promo ? (
              <li className="promo">{item.prix - item.prix * 0.2} DH</li>
            ) : null}
            <li className="repture">
              {item.stock == 0
                ? "______________Repture de stock"
                : "_______________"}
            </li>
          </ol>
        );
      })}
    </>
  );
}
