public class Cola {
    private Nodo head; // Apunta al primer elemento de la cola
    private Nodo tail; // Apunta al ultimo elemento de la cola

    private static class Nodo {
        Tarea tarea;
        Nodo next; // Enlace al siguiente nodo

        Nodo(Tarea t) { 
            this.tarea = t; // Guarda la tarea
        }
    }

    public void enqueue(Tarea t) {
        Nodo n = new Nodo(t); // Crea un nuevo nodo
        if (tail != null) tail.next = n; // Enlaza al final si hay elementos
        tail = n; // Actualiza el ultimo nodo
        if (head == null) head = tail; // Si estaba vacia, head tambien apunta aquí
    }

    public Tarea dequeue() {
        if (head == null) return null; // Cola vacia
        Tarea t = head.tarea; // Tarea a devolver
        head = head.next; // Avanza al siguiente nodo
        if (head == null) tail = null; // Si quedo vacia, tail también
        return t;
    }

    public Tarea front() {
        return head == null ? null : head.tarea; // Devuelve la primera tarea sin quitarla
    }

    public boolean isEmpty() { 
        return head == null; // Cola vacia si no hay head
    }

    public java.util.List<Tarea> toList() {
        java.util.List<Tarea> list = new java.util.ArrayList<>(); // Lista para devolver
        Nodo cur = head; // Empieza desde head
        while (cur != null) {
            list.add(cur.tarea); // Agrega cada tarea
            cur = cur.next; // Avanza
        }
        return list;
    }
}
