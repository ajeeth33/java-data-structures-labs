import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedPositionalList<E> implements Iterable<E> {

    // ---------- Node (private) implements Position ----------
    private static class Node<E> implements Position<E> {
        private E element;
        private Node<E> prev;
        private Node<E> next;

        Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }

        public E getElement() {
            return element;
        }
    }

    private Node<E> header;
    private Node<E> trailer;
    private int size;

    public LinkedPositionalList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, header, null);
        header.next = trailer;
        size = 0;
    }

    // ---------- Utilities ----------
    private Node<E> validate(Position<E> p) {
        if (p == null) throw new IllegalArgumentException("Null position");
        if (!(p instanceof Node)) throw new IllegalArgumentException("Invalid position type");

        Node<E> node = (Node<E>) p;
        if (node.next == null) throw new IllegalArgumentException("Position no longer in list");
        return node;
    }

    private Position<E> position(Node<E> node) {
        if (node == header || node == trailer) return null;
        return node;
    }

    private Position<E> addBetween(E e, Node<E> pred, Node<E> succ) {
        Node<E> newest = new Node<>(e, pred, succ);
        pred.next = newest;
        succ.prev = newest;
        size++;
        return newest;
    }

    // ---------- Accessors ----------
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public Position<E> first() {
        return position(header.next);
    }

    public Position<E> last() {
        return position(trailer.prev);
    }

    public Position<E> before(Position<E> p) {
        Node<E> node = validate(p);
        return position(node.prev);
    }

    public Position<E> after(Position<E> p) {
        Node<E> node = validate(p);
        return position(node.next);
    }

    // ---------- Mutators ----------
    public Position<E> addFirst(E e) {
        return addBetween(e, header, header.next);
    }

    public Position<E> addLast(E e) {
        return addBetween(e, trailer.prev, trailer);
    }

    public Position<E> addBefore(Position<E> p, E e) {
        Node<E> node = validate(p);
        return addBetween(e, node.prev, node);
    }

    public Position<E> addAfter(Position<E> p, E e) {
        Node<E> node = validate(p);
        return addBetween(e, node, node.next);
    }

    public E set(Position<E> p, E e) {
        Node<E> node = validate(p);
        E old = node.element;
        node.element = e;
        return old;
    }

    public E remove(Position<E> p) {
        Node<E> node = validate(p);
        Node<E> pred = node.prev;
        Node<E> succ = node.next;

        pred.next = succ;
        succ.prev = pred;
        size--;

        E removed = node.element;
        // “deprecate” node
        node.element = null;
        node.prev = null;
        node.next = null;

        return removed;
    }

    // ---------- Custom Iterator ----------
    private class ElementIterator implements Iterator<E> {
        private Position<E> cursor = first();   // next position to report
        private Position<E> recent = null;      // last returned position (optional)

        @Override
        public boolean hasNext() {
            return cursor != null;
        }

        @Override
        public E next() {
            if (cursor == null) throw new NoSuchElementException();
            recent = cursor;
            E answer = cursor.getElement();
            cursor = after(cursor); // advance using after()
            return answer;
        }

        // Optional remove (not required unless instructor wants it)
        @Override
        public void remove() {
            if (recent == null) throw new IllegalStateException("Nothing to remove");
            LinkedPositionalList.this.remove(recent);
            recent = null;
        }
    }

    @Override
    public Iterator<E> iterator() {
        return new ElementIterator();
    }
}
