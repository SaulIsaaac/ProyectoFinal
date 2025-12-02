public class Lista {
    private Nodo head; // Primer nodo de la lista

    private static class Nodo {
        Tarea tarea;
        Nodo next; // Siguiente nodo en la lista
        Nodo(Tarea t) { this.tarea = t; }
    }

    // Inserta al final de la lista
    public void insert(Tarea t) {
        Nodo n = new Nodo(t); // Nuevo nodo
        if (head == null) { 
            head = n; // Si esta vacia, este es el primero
            return; 
        }
        Nodo cur = head;
        while (cur.next != null) cur = cur.next; // Avanza al ultimo
        cur.next = n; // Inserta al final
    }

    // Elimina una tarea por id, retorna true si la encontro
    public boolean delete(int id) {
        if (head == null) return false; // Lista vacia
        if (head.tarea.getId() == id) { 
            head = head.next; // Elimina el primero
            return true;
        }
        Nodo prev = head;
        Nodo cur = head.next;
        while (cur != null) {
            if (cur.tarea.getId() == id) {
                prev.next = cur.next; // Salta el nodo eliminado
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false; // No se encontro
    }

    // Busca una tarea por id
    public Tarea find(int id) {
        Nodo cur = head;
        while (cur != null) {
            if (cur.tarea.getId() == id) return cur.tarea; // Encontrado
            cur = cur.next;
        }
        return null; // No encontrado
    }

    public java.util.List<Tarea> toList() {
        java.util.List<Tarea> list = new java.util.ArrayList<>(); // Convierte a lista
        Nodo cur = head;
        while (cur != null) {
            list.add(cur.tarea); // Agrega cada tarea
            cur = cur.next;
        }
        return list;
    }
}
