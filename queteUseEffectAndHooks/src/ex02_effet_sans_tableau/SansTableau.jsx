import { useEffect, useState } from "react";

export default function SansTableau() {
  const [compteur, setCompteur] = useState(0);
  const [texte, setTexte] = useState("");
  useEffect(() => {
    console.log("effect" + compteur + texte);
  }, [compteur, texte]);
  return (
    <>
      <button
        onClick={() => {
          setCompteur((compteur) => compteur + 1);
        }}
      >
        Compteur
      </button>
      <p>{compteur}</p>
      <input
        onChange={(e) => setTexte(e.target.value)}
        type="text"
        value={texte}
      />
      <p>{texte}</p>
    </>
  );
}
