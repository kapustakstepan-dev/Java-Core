class Card {
  constructor(representacion) {
    this.representacion = representacion;
    this.palo = representacion.slice(-1);

    const numero = representacion.substring(0, representacion.length - 1);

    switch (numero) {
      case "J":
      case "Q":
      case "K":
        this.valor = 10;
        break;
      default:
        this.valor = parseInt(numero, 10);
    }
  }
}
