import "/src/products.css";
export default function Search({ handleSearch }) {
  return (
    <>
      <label htmlFor="">
        Search
        <input
          className="search-input"
          type="search"
          placeholder="Search for a product By Name "
          onChange={(e) => handleSearch(e.target.value)}
        />
      </label>
    </>
  );
}
