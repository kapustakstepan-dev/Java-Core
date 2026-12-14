const contenedor = document.getElementById("jugador");
const mensaje = document.getElementById("salidaCartas");

let baraja = [];
let jugadores = [];
let turno = 0;
let terminado = false;

function sacarCarta(baraja) {
  const id = Math.floor(Math.random() * baraja.length);
  return baraja.splice(id, 1)[0];
}

function crearBaraja() {
  const palos = ["P", "T", "C", "D"];
  const nueva = [];
  palos.forEach((i) => {
    for (let index = 1; index <= 13; index++) {
      switch (index) {
        case 11:
          nueva.push(new Card(`J${i}`));
          break;
        case 12:
          nueva.push(new Card(`Q${i}`));
          break;
        case 13:
          nueva.push(new Card(`K${i}`));
          break;
        default:
          nueva.push(new Card(`${index}${i}`));
      }
    }
  });
  return nueva;
}

function play() {
  baraja = crearBaraja();
  jugadores = [new Player("Jugador1"), new Player("Jugador2")];
  turno = 0;
  terminado = false;
  mensaje.innerHTML = `Turno de ${jugadores[turno].name}`;
  pintar();
}

function htmlCarta(carta) {
  return `<span class="badge text-bg-light border fs-5 me-1">${carta.representacion}</span>`;
}

function pintar() {
  contenedor.innerHTML = jugadores.map(htmlJugador).join("");
}

function htmlJugador(item, indice) {
  const suTurno = indice == turno && !terminado;
  return `<div class="col">
            <div class="card">
              <div class="card-body">
                <h5 class="card-title">${item.name}</h5>
                <div class="mb-2">${item.list.map(htmlCarta).join("")}</div>
                <span>Total: ${item.puntuacion} puntos</span>
                ${item.pasado() ? `<p class="text-danger">Se ha pasado de 21</p>` : ""}
                ${item.queda ? `<p class="text-success">Se planta</p>` : ""}
                <div class="mt-2">
                  <button class="btn btn-primary" onclick="pedir()" ${suTurno ? " " : "disabled"}>Pedir carta</button>
                  <button class="btn btn-secondary" onclick="plantarse()" ${suTurno ? " " : "disabled"}>Plantarse</button>
                </div>
              </div>
            </div>
          </div>`;
}

function pedir() {
  if (terminado) return;
  const jugador = jugadores[turno];
  const carta = sacarCarta(baraja);
  jugador.recibirCarta(carta);
  mensaje.innerHTML = `${jugador.name} recibe: ${carta.representacion}`;

  if (jugador.pasado()) {
    mensaje.innerHTML += `<br>${jugador.name} se ha pasado de 21`;
    siguienteTurno();
  }
  pintar();
}

function plantarse() {
  if (terminado) return;
  const jugador = jugadores[turno];
  jugador.queda = true;
  mensaje.innerHTML = `${jugador.name} se planta con ${jugador.puntuacion} puntos`;
  siguienteTurno();
  pintar();
}

function siguienteTurno() {
  turno++;
  if (turno >= jugadores.length) {
    terminado = true;
    mostrarResultados();
  } else {
    mensaje.innerHTML += `<br>Turno de ${jugadores[turno].name}`;
  }
}

function mostrarResultados() {
  const notPas = jugadores.filter((it) => !it.pasado());
  let resultado;

  if (notPas.length === 0) {
    resultado = "Los dos jugadores se han pasado de 21 puntos";
  } else {
    const masPuntos = Math.max(...notPas.map((it) => it.puntuacion));
    const ganador = notPas.filter((it) => it.puntuacion === masPuntos);
    if (ganador.length > 1) {
      resultado = `Empate entre ${ganador.map((it) => it.name).join(" y ")}`;
    } else {
      resultado = `Gana ${ganador[0].name} con ${masPuntos} puntos`;
    }
  }

  mensaje.innerHTML = `<strong>${resultado}</strong>`;
}
