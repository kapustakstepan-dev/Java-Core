const fieldText = document.querySelector("#fieldText");
const btnBuscar = document.querySelector("#btnBuscar");
const columMale = document.querySelector("#columMale");
const columFemale = document.querySelector("#columFamale");

btnBuscar.addEventListener("click", () => configurarBusqueda());

function configurarBusqueda() {
  let url = `https://randomuser.me/api/?results=${fieldText.value}`;

  fetch(url)
    .then((data) => data.json())
    .then((dataJSON) => {
      dataJSON.results.forEach((element) => {
        //createCard(element);
        let nodo = `<div class="card" style="width: 18rem;">
  <div class="card-body">
    <center><h5 class="mt-2 mb-0">${element.name.first}</h5></center>
    <img src="${element.picture.medium}" class="card-img" alt="...">
    
    <p class="card-text fg-2">${element.email}</p>
  </div>
</div>`;

        if (element.gender == "male") {
          columMale.innerHTML += nodo;
        } else if (element.gender == "female") {
          columFemale.innerHTML += nodo;
        }
      });
    })
    .catch(() => {
      console.log("Contestacion incorrecta");
    });
}



"results": [
{
"gender": "male",
"name": {
"title": "Mr",
"first": "Tracy",
"last": "Jennings"
},