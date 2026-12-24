import { useState } from "react";
import useFetch from "../ex12_usefetch/hooks/useFetch";

export default function AppEx14() {
  const [recherche, setRecherche] = useState("");
  const url = "https://jsonplaceholder.typicode.com/users/" + recherche;
  const { data, loading, erreur } = useFetch(url);

  if (loading === true) return <p>Loading</p>;
  if (erreur !== null) return <p>erreur : {erreur}</p>;

  return (
    <>
      rechercher{" "}
      <input
        type="text"
        value={recherche}
        onChange={(e) => setRecherche(e.target.value)}
      />
      {data.map((elem) => (
        <p key={elem.id}>{elem.name}</p>
      ))}
    </>
  );
}
