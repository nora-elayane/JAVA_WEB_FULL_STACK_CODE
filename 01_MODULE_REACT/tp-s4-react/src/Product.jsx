import "./Product.css";
export default function Product() {
  const products = [
    {
      id: 1,
      title: "PC Portable Gamer HP VICTUS",
      price: "7490 DH",
      thumbnail: "src/img1.webp",
    },
    {
      id: 2,
      title: "PC Portable Gamer HP VICTUS",
      price: "2190 DH",
      thumbnail: "src/img2.webp",
    },
    {
      id: 3,
      title: "Pc Portable Chromebook Acer",
      price: "3640 DH",
      thumbnail: "src/img3.webp",
    },
    {
      id: 4,
      title: "PC Portable - HUAWEI",
      price: "1270 DH",
      thumbnail: "src/img4.webp",
    },
  ];
  return products.map(function (product) {
    return (
      <div className="card" key={products.indexOf(product)}>
        <img
          style={{ width: "300px", height: "250px" }}
          src={product.thumbnail}
          alt={product.title}
        />
        <h4>{product.title}</h4>
        <p>{product.price}</p>
        <button>Ajouter au Panier</button>
      </div>
    );
  });
}
