import { useState } from "react";
let index = 4;
export default function Crud() {
  const [element, setElement] = useState("");
  const [products, setProducts] = useState([
    { id: 1, name: "clavier" },
    { id: 2, name: "ecran" },
    { id: 3, name: "chargeur" },
  ]);
  function ajouter(index) {
    setProducts([...products, { id: index, name: element }]);
  }
  function deleteElem(id) {
    setProducts(products.filter((elem) => elem.id != id));
  }

  function modifyElem(product) {
    setElement(product.name);
    setProducts(products.filter((elem) => elem.id != product.id));
  }
  return (
    <>
      <input
        type="text"
        value={element}
        onChange={(e) => setElement(e.target.value)}
      />{" "}
      <button onClick={() => ajouter(index++)}>Ajouter</button>
      <ul>
        {products.map((product) => (
          <li key={product.id}>
            {" "}
            <button onClick={() => deleteElem(product.id)}>Delete</button>
            <button onClick={() => modifyElem(product)}>Modifier</button>
            {product.name}
          </li>
        ))}
      </ul>
    </>
  );
}
