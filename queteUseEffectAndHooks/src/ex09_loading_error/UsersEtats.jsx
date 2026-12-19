import { useEffect, useState } from "react";

export default function UserEtats() {
  const [data, setData] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  useEffect(() => {
    const getData = async () => {
      try {
        const response = await fetch(
          "https://jsonplaceholder.typicode.com/users",
        );

        if (!response.ok) throw new Error("Erreur http " + response.status);
        setData(await response.json());
      } catch (error) {
        setError(error.message);
      } finally {
        setLoading(false);
      }
    };
    getData();
  }, []);

  if (loading) return <p>chargement</p>;
  if (error) return <p>Erreur : {error}</p>;
  return (
    <>
      {data.map((a) => (
        <p key={a.id}>{a.username} from 9 </p>
      ))}
    </>
  );
}
