import { useState } from "react";
import useFetch from "./hooks/useFetch";

export default function PostId() {
  const [url, setUrl] = useState("");
  const { data, loading, erreur } = useFetch(
    "https://jsonplaceholder.typicode.com/posts/" + url,
  );
  return (
    <>
      Post id :{" "}
      <input type="text" value={url} onChange={(e) => setUrl(e.target.value)} />
      <h3>{loading ? "loading" : null}</h3>
      <h3>{erreur === null ? null : erreur}</h3>
      <h3>{data === null ? null : data.title}</h3>
    </>
  );
}
