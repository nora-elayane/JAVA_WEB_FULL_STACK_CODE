import "/src/products.css";
export default function PriceSearch({ handlePrice, handleChoice }) {
  return (
    <>
      <div className="price-group">
        <input
          className="price-input"
          type="number"
          onChange={(e) => handlePrice(e.target.value)}
          min={0}
        />
        <select
          onChange={(e) => handleChoice(e.target.value)}
          className="price-select"
        >
          <option value="sup">Superior</option>
          <option value="inf">Inferior</option>
        </select>
      </div>{" "}
    </>
  );
}
