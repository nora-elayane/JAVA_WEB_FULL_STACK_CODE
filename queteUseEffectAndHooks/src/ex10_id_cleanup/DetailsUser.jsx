import { useEffect, useState } from "react";

export default function DetailsUser() {
  const [data, setData] = useState(null);
  const [id, setId] = useState(1);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    let actif = true;
    setLoading(true);
    const getData = async () => {
      try {
        const response = await fetch(
          `https://jsonplaceholder.typicode.com/users/${id}`,
        );
        if (!response.ok) throw new Error("error");
        if (actif) {
          setData(await response.json());
          setLoading(false);
        }
      } catch (error) {
        console.log(error.message);
      }
    };

    getData();
    return () => {
      actif = false;
    };
  }, [id]);
  return (
    <>
      <input type="text" onChange={(e) => setId(e.target.value)} value={id} />
      {loading ? (
        <p>"Loading"</p>
      ) : data && data.name ? (
        <div>
          <h3>{data.name}</h3>
          <p>email : {data.email}</p>
          <p>ville : {data.address.city}</p>
        </div>
      ) : (
        "svp choisir un id valid!!!"
      )}
    </>
  );
}
