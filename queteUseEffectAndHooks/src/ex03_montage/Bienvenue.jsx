import { useEffect, useState } from "react";

export default function Bienvenue() {
  const [compt, setComp] = useState(0);
  useEffect(() => {
    document.title = "BienVenue Rami";
    console.log("monté");
  }, []);
  return (
    <>
      <button
        onClick={() => {
          setComp(compt + 1);
        }}
      >
        +
      </button>
      <p>{compt}</p>
    </>
  );
}
