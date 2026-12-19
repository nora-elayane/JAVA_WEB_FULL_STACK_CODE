import "./Product.css";
export default function Carte({ nom, metier }) {
  return (
    <div className="card">
      <h3>{nom}</h3>
      <h3>{metier}</h3>
    </div>
  );
}
