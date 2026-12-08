import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import AppEx1 from "./ex01_cycle_vie/AppEx1.jsx";
import AppEx2 from "./ex02_effet_sans_tableau/AppEx2.jsx";
import AppEx3 from "./ex03_montage/AppEx3.jsx";
import AppEx4 from "./ex04_panier/AppEx4.jsx";
import AppEx5 from "./ex05_nettoyage/AppEx5.jsx";
import AppEx7 from "./ex07_fetch_ok/AppEx7.jsx";
import AppEx8 from "./ex08_axios/AppEx8.jsx";

createRoot(document.getElementById("root")).render(
  <StrictMode>
    <AppEx8 />
  </StrictMode>,
);
