import { useEffect, useState } from "react";

export function usePosts() {
  const [posts, setPosts] = useState([]);
  useEffect(() => {
    const getData = async () => {
      const response = await fetch(
        "https://jsonplaceholder.typicode.com/posts",
      );
      const data = await response.json();
      if (!response.ok) {
        alert("erreur");
      }
      setPosts(data);
    };
    getData();
  }, []);
  return posts;
  console.log(posts);
}
