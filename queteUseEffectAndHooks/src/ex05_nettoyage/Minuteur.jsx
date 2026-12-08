import { useEffect, useState } from "react";

export default function Minuteur() {
  const [mins, setMins] = useState(0);

  useEffect(() => {
    const timer = setInterval(() => {
      setMins(mins + 1);
    }, 1000);
    console.log("mins");
    return () => clearInterval(timer);
  }, [mins]);

  return (
    <>
      <h1>{mins}</h1>
    </>
  );
}
