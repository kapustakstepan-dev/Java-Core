class Card {
  constructor(num) {
    this.num = num;
    this.valor = valor;
    this.palo = palo;
  }
}

// para sacar el numero de la coloda
const numero = num.substring(0, num.lenght() - 1);

switch (numero) {
  case ("J", "Q", "K"):
    this.valor = 10;
    break;
  default:
    this.valor = parseInt(numero, 10);
}
