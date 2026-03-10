import { addProduct, getAllProducts } from "../../services/api.js";
/*
 * query selector permite seleccionar por un selector css
 * solo selecciona el primer elemento que cumpla esta regla.
 * */
const productForm = document.querySelector("form");
const productsDiv = document.querySelector(".container");

console.log(productsDiv);
productForm.addEventListener("submit", async (event) => {
  event.preventDefault();
  //para usar el formdata es importante que nuestras etiqueas input html tengan
  // el atributo name
  const data = Object.fromEntries([...new FormData(productForm)]);
  try {
    const response = await addProduct(data);
    productsDiv.innerHTML = "";
    renderProducts(getAllProducts());
    console.log(response);
    console.log(response.ok);
  } catch (error) {
    console.error(eror);
  }
});

const renderProducts = async (productsArray) => {
  const arrData = await productsArray;
  console.log(arrData);
  arrData.map((producto) => {
    const cardProduct = `
  <div class="card" style="width: 18rem;">
    <div class="card-body">
      <h5 class="card-title">${producto.name}</h5>
      <p class="card-text">${producto.description}</p>
      <a href="#" class="card-link">Cantidad: ${producto.quantity}</a>
      <a href="#" class="card-link">Price: ${producto.price}</a>
    </div>
  </div>
    `;
    productsDiv.insertAdjacentHTML("afterbegin", cardProduct);
  });
};
