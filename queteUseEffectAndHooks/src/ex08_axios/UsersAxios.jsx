import axios from "axios";
import { useEffect, useState } from "react";
export default function UsersAxios() {
  const [data, setData] = useState([]);
  useEffect(() => {
    const response = async () => {
      try {
        const res = await axios.get(
          "https://jsonplaceholder.typicode.com/users",
        );
        setData(res.data);
      } catch (error) {
        console.log(error.message);
      }
    };
    response();
  }, []);
  return (
    <>
      {data.map((a) => {
        return <p key={a.id}>{a.name}</p>;
      })}
    </>
  );
}
