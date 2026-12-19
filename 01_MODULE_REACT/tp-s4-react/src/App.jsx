import { useState } from "react";
import heroImg from "./assets/hero.png";
import reactLogo from "./assets/react.svg";
import viteLogo from "./assets/vite.svg";
import "./App.css";
import Product from "./Product";
import Carte from "./Carte";
import Produit from "./Produit";

function App() {
  return (
    <>
      <h1>TP PRODUCTS</h1>
      <div className="products">
        <Product />
      </div>
      <div className="products">
        <Carte nom="Nora" metier="Développeuse Digital" />
        <Carte nom="Youssef" metier="Formateur" />
      </div>
      <Produit />
    </>
  );
}

export default App;
