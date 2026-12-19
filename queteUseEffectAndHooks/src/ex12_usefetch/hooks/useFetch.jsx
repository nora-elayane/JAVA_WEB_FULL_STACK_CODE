import { useEffect, useState } from "react";

export default function useFetch(url) {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [erreur, setEreur] = useState(null);
  useEffect(() => {
    const getData = async () => {
      const response = await fetch(url);
      if (!response.ok) {
        setLoading(false);
        setEreur(response.status);
        return;
      }
      const data = await response.json();
      setData(data);
      setLoading(false);
    };
    getData();
    return () => {};
  }, [url]);
  return { data, loading, erreur };
}
