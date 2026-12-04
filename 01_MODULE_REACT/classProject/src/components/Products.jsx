import { useState } from "react";
import { products } from "../Data/productsData";
import DisplayProducts from "./DisplayProducts";
import Search from "./Search";
import CheckCategory from "./CheckCategory";
import PriceSearch from "./PriceSearch";
import "/src/products.css";

export default function Products() {
  const [search, setSearch] = useState("");

  const [check, setCheck] = useState([]);

  const [price, setPrice] = useState();

  const [choicePrice, setchoicePrice] = useState("sup");

  function handlePrice(price) {
    setPrice(price);
  }

  function handleChoice(choice) {
    setchoicePrice(choice);
  }

  function addCheck(ch) {
    setCheck([...check, ch]);
  }

  function removeCheck(ch) {
    setCheck([...check.filter((elem) => elem !== ch)]);
  }

  function toogle(ischecked, ch) {
    if (ischecked) {
      addCheck(ch);
    }
    if (!ischecked) {
      removeCheck(ch);
    }
  }

  function handleSearch(search) {
    setSearch(search);
  }

  const productsFiltred = products.filter((product) => {
    let tr =
      check.length > 0 ? check.some((elem) => elem === product.category) : true;
    console.log(price);
    if (price === undefined || price === null || isNaN(price) || price === "") {
      return (
        product.name.toLocaleLowerCase().includes(search.toLocaleLowerCase()) &&
        tr
      );
    } else if (price !== "") {
      if (choicePrice === "sup") {
        return (
          product.name
            .toLocaleLowerCase()
            .includes(search.toLocaleLowerCase()) &&
          tr &&
          product.price > price
        );
      } else if (choicePrice === "inf") {
        return (
          product.name
            .toLocaleLowerCase()
            .includes(search.toLocaleLowerCase()) &&
          tr &&
          product.price < price
        );
      }
    }
  });

  return (
    <>
      <div className="filters-bar">
        <Search handleSearch={handleSearch} />
        <br />
        <CheckCategory toogle={toogle} check={check} />
        <br />
        <PriceSearch handlePrice={handlePrice} handleChoice={handleChoice} />
      </div>
      <DisplayProducts products={productsFiltred} />
    </>
  );
}
