import "/src/products.css";
export default function CheckCategory({ toogle, check }) {
  const categories = [
    "Audio",
    "Peripherals",
    "Accessories",
    "Furniture",
    "Displays",
  ];

  return (
    <>
      <div className="category-group">
        <label>Categories :</label> <br />
        {categories.map((category) => {
          const isChecked = check.includes(category);

          return (
            <label key={category} className="category-label">
              {category}
              <input
                type="checkbox"
                name={category}
                value={category}
                checked={isChecked}
                onChange={(e) => toogle(e.target.checked, e.target.value)}
              />
            </label>
          );
        })}
      </div>
    </>
  );
}
