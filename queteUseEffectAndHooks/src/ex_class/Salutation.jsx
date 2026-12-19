import { useEffect, useState } from "react";

export default function Salutation() {
  const [nom, setNom] = useState("");
  const [prenom, setPrenom] = useState("");
  const [age, setAge] = useState();

  useEffect(() => {
    document.title = nom + " " + prenom;
  }, [nom, prenom]);

  return (
    <>
      <label>
        nom :
        <input
          type="text"
          value={nom}
          onChange={(e) => setNom(e.target.value)}
        />
      </label>
      <label>
        prenom :
        <input
          type="text"
          value={prenom}
          onChange={(e) => setPrenom(e.target.value)}
        />
      </label>
      <label>
        age :
        <input
          type="text"
          value={age}
          onChange={(e) => setAge(e.target.value)}
        />
      </label>

      <h2>Salutation : </h2>
      <p>
        Salut {nom} {prenom} votre age est : {age}{" "}
      </p>
    </>
  );
}
