import { useState } from "react";
import Horloge from "./Horloge";
import React from "react";

function AppEx1() {
  const [visible, setVisible] = useState(true);
  function handleVisible() {
    setVisible(!visible);
  }
  return (
    <>
      <button onClick={() => handleVisible()}>changer Etat</button>
      {visible && <Horloge />}
    </>
  );
}

export default AppEx1;
