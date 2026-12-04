export default function FilterTask({ filtring }) {
  return (
    <>
      <label>
        Completed
        <input
          type="radio"
          name="filter"
          value="Completed"
          onChange={() => filtring("Completed")}
        />
      </label>
      <label>
        Active
        <input
          type="radio"
          name="filter"
          value="Active"
          onChange={() => filtring("Active")}
        />
      </label>
      <label>
        All
        <input
          type="radio"
          name="filter"
          value="All"
          onChange={() => filtring("All")}
        />
      </label>
    </>
  );
}
