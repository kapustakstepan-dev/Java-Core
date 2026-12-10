//const btnAdd = document.getElementsByTagName("button")

const btnAdd = document.querySelector("#btn-add");
const btnAddDel = document.querySelector("#btn-del");
const btnAddClear = document.querySelector("#btn-clear");
const btnAddOption = document.querySelector("#btn-option");
const listUl = document.querySelector("ul");
var contador = 0;

btnAdd.addEventListener("click", (event) => {
  //agragar un nodo a al ul
  //listUl.innerHTML += `<li class='list-group-item animate__animated animate__fadeInRight'>Elemento ${contador}</li>`;

  let nodoLi = createNodo(
    "li",
    "list-group-item animate__animated animate__fadeInRight",
    `Elemento ${contador}`,
  );
  let nodoBtn = createNodo(
    "button",
    "btn-solid btn-styled theme-success col ms-4",
    "Eliminar",
    () => {
      /*  setTimeout(() => {
        console.log("Ejecucion correcta");
      }, 2000); */
      /*  let interno = 0;


      let intervalo = setInterval(() => {
        console.log(`Ejecucion del elemento ${nodoBtn.textContent}`);
        interno++;
        if (interno == 10) {
          clearInterval(intervalo);
        }
      }, 3000);

      //nodoLi.remove();
    },
  ); */

      /*  setTimeout(() => {
        console.log("Ejecucion correcta");
      }, 2000); */
      /*  let interno = 0;


      let intervalo = setInterval(() => {
        console.log(`Ejecucion del elemento ${nodoBtn.textContent}`);
        interno++;
        if (interno == 10) {
          clearInterval(intervalo);
        }
      }, 3000);

      //nodoLi.remove();
    },
  ); */

      nodoLi.classList.remove("animate__fadeInRight");
      nodoLi.classList.add("animate__swing");
      setTimeout(() => {
        nodoLi.classList.remove("animate__swing");
        nodoLi.classList.add("animate__fadeOutRight");
        setTimeout(() => {
          nodoLi.remove();
        }, 500);
      }, 700);
    },
    //nodoBtn.innerText = "Eliminar";
  );
  (nodoLi.append(nodoBtn), listUl.append(nodoLi));
  contador++;
});

btnAddClear.addEventListener("click", (event) => {
  listUl.innerHTML = " ";
});

btnAddDel.addEventListener("click", (event) => {
  listUl.remove();
});

function createNodo(type, classList, text, listener) {
  let nodo = document.createElement(type);
  nodo.classList.add(
    "list-group-item",
    "animate__animated",
    "animate__fadeInRight",
  );
  nodo.className = classList;
  nodo.innerText = text;
  if (listener != null) {
    nodo.addEventListener("click", listener);
  }
  return nodo;
}
