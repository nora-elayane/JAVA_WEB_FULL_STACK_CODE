import { useState } from "react";
import Minuteur from "./Minuteur";
import Largeur from "./Largeur";

export default function AppEx5() {
  const [visible, setVisible] = useState(true);
  return (
    <>
      <button onClick={() => setVisible(!visible)}>
        {visible ? "Masquer" : "Afficher"}
      </button>
      {visible && <Minuteur />}
      {visible && <Largeur />}
    </>
  );
}
