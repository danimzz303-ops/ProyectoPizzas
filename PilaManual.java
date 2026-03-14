// Clase Nodo: El eslabón que permite la lista ligada
class Nodo {
    Pizza dato;
    Nodo siguiente; // Este es el "puntero" al siguiente elemento

    public Nodo(Pizza pizza) {
        this.dato = pizza;
        this.siguiente = null;
    }
}

public class PilaManual {
    private Nodo tope; // Puntero al elemento superior de la pila

    public PilaManual() {
        this.tope = null;
    }

    // Método Push: Inserta en el tope
    public void push(Pizza pizza) {
        Nodo nuevo = new Nodo(pizza);
        nuevo.siguiente = tope; 
        tope = nuevo;
    }

    // Método Pop: Retira y devuelve el tope
    public Pizza pop() {
        if (isEmpty()) return null;
        Pizza valor = tope.dato;
        tope = tope.siguiente; 
        return valor;
    }

    public Pizza peek() {
        return (isEmpty()) ? null : tope.dato;
    }

    public boolean isEmpty() {
        return tope == null;
    }
}