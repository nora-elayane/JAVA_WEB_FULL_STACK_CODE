import { usePosts } from "../hooks/usePosts";

export default function NombrePostes() {
  const nombre = usePosts().length;
  return (
    <>
      <h1>Nombre de posts : {nombre}</h1>
    </>
  );
}
