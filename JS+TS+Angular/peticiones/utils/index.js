const btn = document.querySelector("#btnUser");
const input = document.querySelector("#inputUser");
const colMusc = document.querySelector("#colMusc");
const colFem = document.querySelector("#colFem");

let URL = "https://randomuser.me/api/?results=";

btn.addEventListener("click", () => {
  colFem.innerHTML = "";
  colMusc.innerHTML = "";
  let numberUser = input.value;
  fetch(URL + numberUser)
    .then(data, data.json())
    .then(dataJSON, () => {
      dataJSON.results.forEach((item) => {
        let nodo = `<div class="col">
            <div class="card">
            <h4 class="card-title>${item.name.first} > ${item.name.last} </h4>
            <img src="${item.picture.medium}" class="card-img-top" alt="..."></img>
            <span>${item.email}</span>
            <button class='btn'>Fav</button>
            </div>
            </div>`;

        if (item.gender == "male") {
          colMusc.innerHTML += nodo;
        } else {
          colFem.innerHTML += nodo;
        }
      });
    });
});
