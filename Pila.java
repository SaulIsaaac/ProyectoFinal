public class Pila {
    private Nodo top; // Nodo superior de la pila

    private static class Nodo {
        Tarea tarea;
        Nodo next; // Apunta al nodo de abajo
        Nodo(Tarea t) { this.tarea = t; }
    }

    public void push(Tarea t) {
        Nodo n = new Nodo(t); // Nuevo nodo
        n.next = top; // Se coloca encima del top actual
        top = n; // Ahora es el nuevo top
    }

    public Tarea pop() {
        if (top == null) return null; // Pila vacia
        Tarea t = top.tarea; // Tarea a remover
        top = top.next; // Se baja un nivel
        return t;
    }

    public Tarea peek() {
        return top == null ? null : top.tarea; // Devuelve la cima sin quitarla
    }

    public boolean isEmpty() { 
        return top == null; // True si no hay elementos
    }

    // Convierte la pila en lista para mostrarla
    public java.util.List<Tarea> toList() {
        java.util.List<Tarea> list = new java.util.ArrayList<>();
        Nodo cur = top;
        while (cur != null) {
            list.add(cur.tarea); // Agrega cada tarea
            cur = cur.next; // Baja por la pila
        }
        return list;
    }
}
