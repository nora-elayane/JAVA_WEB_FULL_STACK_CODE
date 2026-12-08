import { useEffect, useState } from "react";

export default function Panier() {
  const [quantity, setQuantity] = useState(0);
  const [price, setPrice] = useState(0);
  const [color, setColor] = useState();
  useEffect(() => {
    document.title = "total : " + price * quantity;
    console.log("effect");
  }, [price, quantity]);

  return (
    <>
      <input
        type="number"
        value={quantity}
        onChange={(e) => {
          setQuantity(e.target.value);
        }}
      />
      <input
        type="number"
        value={price}
        onChange={(e) => {
          setPrice(e.target.value);
        }}
      />
      <input
        type="color"
        value={color}
        onChange={(e) => {
          setColor(e.target.value);
        }}
      />
      <p>product : </p>
      <p>quantity : {quantity}</p>
      <p>price : {price}</p>
      <p>color : {color}</p>
      <p>total : {price * quantity}</p>
    </>
  );
}
