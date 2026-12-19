import { usePosts } from "../hooks/usePosts";

export default function ListePosts() {
  const posts = usePosts();
  console.log(usePosts());
  if (posts.length == 0) return <p>No posts found</p>;

  return (
    <>
      {posts.map((elem) => (
        <h4 key={elem.id}>{elem.title}</h4>
      ))}
    </>
  );
}
