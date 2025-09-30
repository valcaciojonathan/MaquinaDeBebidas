// ESta classe abtrata é o nosso "molde". não se pode criar uma "Bebida" genérica.
// ele representa o CONCEITO de uma bebida que pode ser preparada.
public abstract class Bebida {

    // Este metodo é o "contrato". Ele não tem implementação
    // Ele OBRIGA toda classe que herdar de Bebidda e ter seu proprio
    // Metodo "preparar()"
    public abstract void preparar();
}
