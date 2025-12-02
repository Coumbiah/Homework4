import java.util.*;

public class CSLinkedList<E> extends AbstractList<E> {

  private static final class Node<E> {
    E data;
    Node<E> next;
    Node(E d, Node<E> n) { data = d; next = n; }
  }

  private final Node<E> head;
  private Node<E> tail;
  private int size;

  public CSLinkedList() {
    head = new Node<>(null, null);
    tail = null;
    size = 0;
  }

  @Override
  public int size() { return size; }

  public boolean isEmpty() { return size == 0; }

  private void checkElementIndex(int index) {
    if (index < 0 || index >= size)
      throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
  }

  private void checkPositionIndex(int index) {
    if (index < 0 || index > size)
      throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
  }

  private Node<E> nodeAt(int index) {
    checkElementIndex(index);
    Node<E> cur = head.next;
    for (int i = 0; i < index; i++) cur = cur.next;
    return cur;
  }
  public void moveToFront(E item) {
        int index = indexOf(item);

        // If the item does not exist, do nothing
        if (index == -1) return;

        // Remove the item from its current position
        remove(index);

        // Insert it at the front (after the dummy head)
        add(0, item);
  }
  public boolean addAfter(E target, E newItem) {
        int index = indexOf(target);

        // If target not found, do nothing
        if (index == -1) return false;

        // Insert newItem right after target
        add(index + 1, newItem);
        return true;
  }
  public boolean removeFirstOccurrence(E item) {
        Node<E> prev = head;
        Node<E> current = head.next;

        while (current != null) {
            if (item == null ? current.data == null : item.equals(current.data)) {
                // Remove current node
                prev.next = current.next;
                if (current == tail) {
                    tail = (prev == head && prev.next == null) ? null : prev;
                }
                size--;
                modCount++;
                return true; // removed successfully
            }
            prev = current;
            current = current.next;
        }

        return false; // item not found
  }
    public CSLinkedList<E> copy() {
        CSLinkedList<E> newList = new CSLinkedList<>();
        for (E item : this) { // uses your existing iterator
            newList.add(item);
        }
        return newList;
    }

    public void addInOrder(E item, Comparator<E> cmp) {
        Node<E> current = head.next;
        int index = 0;

        // Find the first node where item <= current.data
        while (current != null && cmp.compare(item, current.data) > 0) {
            current = current.next;
            index++;
        }

        // Insert the item at the found index
        add(index, item);
  }
  @Override
  public boolean add(E e) {
    Node<E> n = new Node<>(e, null);
    if (size == 0) {
      head.next = n;
      tail = n;
    } else {
      tail.next = n;
      tail = n;
    }
    size++;
    modCount++;
    return true;
  }

  @Override
  public void add(int index, E e) {
    checkPositionIndex(index);
    Node<E> prev = (index == 0) ? head : nodeAt(index - 1);
    Node<E> n = new Node<>(e, prev.next);
    prev.next = n;
    if (index == size) tail = n;
    size++;
    modCount++;
  }
  public boolean addIfAbsent(E item) {
        // If the item already exists, do nothing
        if (indexOf(item) != -1) {
            return false;
        }

        // Otherwise, add it normally
        add(item);
        return true;
  }

  @Override
  public E get(int index) {
    return nodeAt(index).data;
  }

  @Override
  public E set(int index, E e) {
    Node<E> n = nodeAt(index);
    E old = n.data;
    n.data = e;
    return old;
  }

  @Override
  public E remove(int index) {
    checkElementIndex(index);
    Node<E> prev = (index == 0) ? head : nodeAt(index - 1);
    Node<E> target = prev.next;
    prev.next = target.next;
    if (target == tail) {
      tail = (prev == head && prev.next == null) ? null : prev;
    }
    size--;
    modCount++;
    return target.data;
  }

  @Override
  public int indexOf(Object o) {
    int i = 0;
    for (Node<E> cur = head.next; cur != null; cur = cur.next, i++) {
      if (o == null ? cur.data == null : o.equals(cur.data)) return i;
    }
    return -1;
  }

  @Override
  public void clear() {
    head.next = null;
    tail = null;
    size = 0;
    modCount++;
  }

  @Override
  public Iterator<E> iterator() {
    return new Itr();
  }

  private final class Itr implements Iterator<E> {
    private Node<E> prev = head;
    private Node<E> cursor = head.next;
    private Node<E> lastPrev = null;
    private Node<E> lastRet = null;
    private int expectedMod = modCount;

    @Override
    public boolean hasNext() { return cursor != null; }

    @Override
    public E next() {
      checkForComod();
      if (cursor == null) throw new NoSuchElementException();
      lastPrev = prev;
      lastRet = cursor;
      prev = cursor;
      cursor = cursor.next;
      return lastRet.data;
    }

    @Override
    public void remove() {
      checkForComod();
      if (lastRet == null) throw new IllegalStateException();
      lastPrev.next = lastRet.next;
      if (lastRet == tail) {
        tail = (lastPrev == head && lastPrev.next == null) ? null : lastPrev;
      }
      size--;
      modCount++;
      expectedMod++;
      lastRet = null;
    }

    private void checkForComod() {
      if (expectedMod != modCount) throw new ConcurrentModificationException();
    }
  }
    public void printList() {
        Node<E> current = head.next; // Skip the dummy head
        int index = 0;

        if (current == null) {
            System.out.println("(playlist is empty)");
            return;
        }

        while (current != null) {
            System.out.println(index + ": " + current.data);
            current = current.next;
            index++;
        }
    }


}
