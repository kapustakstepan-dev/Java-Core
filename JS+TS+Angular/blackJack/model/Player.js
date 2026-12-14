class Player {
  constructor(name) {
    this.name = name;
    this.puntuacion = 0;
    this.list = [];
    this.queda = false;
  }

  recibirCarta(card) {
    this.list.push(card);
    let sumaPuntos = 0;
    this.list.forEach((i) => {
      sumaPuntos += i.valor;
    });
    this.puntuacion = sumaPuntos;
  }

  pasado() {
    return this.puntuacion > 21;
  }
  textoMano() {
    const cartas = this.list.map((i) => i.representacion).join(", ");
    return `${cartas || "sin cartas"} (${this.puntuacion} puntos)`;
  }
  mostrarManos() {
    console.log(`${this.name}`);
    this.list.forEach((i) => {
      console.log(`${i.representacion}`);
    });
    console.log(`Total de puntos -> ${this.puntuacion}`);
  }
}
