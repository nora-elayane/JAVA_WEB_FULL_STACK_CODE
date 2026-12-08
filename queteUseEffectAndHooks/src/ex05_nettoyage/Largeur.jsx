import { use, useEffect, useState } from "react";

export default function Largeur() {
  const [largeur, setLargeur] = useState(window.innerWidth);

  useEffect(() => {
    function mag() {
      setLargeur(window.innerWidth);
    }
    window.addEventListener("resize", mag);
    return () => {
      window.removeEventListener("resize", mag);
      console.log("lar");
    };
  }, [largeur]);
  return (
    <>
      <h2>{largeur}</h2>
    </>
  );
}
