import { useState } from "react";

export default function Form() {
  const [formData, setFormData] = useState({
    nom: "",
    prenom: "",
    email: "",
    password: "",
    genre: "",
    languages: { python: false, javascript: false, php: false, java: false },
    paye: "",
    comantaire: "",
  });
  function handlebox(event) {}
  return (
    <>
      <h3>Vos Informations : </h3>
      <form>
        <label>
          Nom :
          <input
            type="text"
            value={formData.nom}
            onChange={(e) => {
              setFormData({ ...formData, nom: e.target.value });
            }}
          />
        </label>
        <br />
        <label>
          Prenom :
          <input
            type="text"
            value={formData.prenom}
            onChange={(e) => {
              setFormData({ ...formData, prenom: e.target.value });
            }}
          />
        </label>
        <br />
        <label>
          Email :
          <input
            type="email"
            value={formData.email}
            onChange={(e) => {
              setFormData({ ...formData, email: e.target.value });
            }}
          />
        </label>
        <br />
        <label>
          Password :
          <input
            type="password"
            value={formData.password}
            onChange={(e) => {
              setFormData({ ...formData, password: e.target.value });
            }}
          />
        </label>
        <br />
        <label>
          Genre :
          <input
            type="radio"
            name="genre"
            value="homme"
            checked={formData.genre == "homme"}
            onChange={(e) => {
              setFormData({ ...formData, genre: e.target.value });
            }}
          />
          Homme
          <input
            type="radio"
            name="genre"
            value="femme"
            checked={formData.genre == "femme"}
            onChange={(e) => {
              setFormData({ ...formData, genre: e.target.value });
            }}
          />
          Femme
        </label>
        <br />
        <label>
          Languages :
          <input
            type="checkbox"
            value="python"
            checked={formData.languages.python}
            onChange={(e) =>
              setFormData({
                ...formData,
                languages: {
                  ...formData.languages,
                  python: !formData.languages.python,
                },
              })
            }
          />
          PYTHON
          <input
            type="checkbox"
            value="javascript"
            checked={formData.languages.javascript}
            onChange={(e) =>
              setFormData({
                ...formData,
                languages: {
                  ...formData.languages,
                  javascript: !formData.languages.javascript,
                },
              })
            }
          />{" "}
          JAVASCRIPT
          <input
            type="checkbox"
            value="php"
            checked={formData.languages.php}
            onChange={(e) =>
              setFormData({
                ...formData,
                languages: {
                  ...formData.languages,
                  php: !formData.languages.php,
                },
              })
            }
          />{" "}
          PHP
          <input
            type="checkbox"
            value="java"
            checked={formData.languages.java}
            onChange={(e) =>
              setFormData({
                ...formData,
                languages: {
                  ...formData.languages,
                  java: !formData.languages.java,
                },
              })
            }
          />{" "}
          JAVA
        </label>
        <br />
        <label>
          paye :
          <select
            value={formData.paye}
            onChange={(e) => setFormData({ ...formData, paye: e.target.value })}
          >
            <option value="maroc">Maroc</option>
            <option value="France">France</option>
            <option value="Spain">Spain</option>
          </select>
        </label>
        <br /> <br />
        <label>
          Comontaire :
          <textarea
            value={formData.comantaire}
            onChange={(e) =>
              setFormData({ ...formData, comantaire: e.target.value })
            }
          ></textarea>
        </label>
        <br />
        <button
          onClick={(e) => {
            e.preventDefault();
            console.log(formData);
          }}
        >
          Envoyer
        </button>
      </form>
    </>
  );
}
