import { useEffect, useState } from "react";

export default function ListeUsers() {
  const [data, setData] = useState([]);
  useEffect(() => {
    const getData = async () => {
      try {
        const response = await fetch(
          "https://jsonplaceholder.typicode.com/users",
        );
        if (!response.ok) {
          throw new Error("erreur http");
        }
        const res = await response.json();
        setData(res);
      } catch (error) {
        console.log(error.message);
      }
    };
    getData();
  }, []);

  return (
    <>
      {data.map((a) => {
        return <p key={a.id}>{a.name}</p>;
      })}
    </>
  );
}
