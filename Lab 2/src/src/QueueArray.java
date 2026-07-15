
package aed.collections; //remover o coment para entregar!!!

import aed.utils.TimeAnalysisUtils;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Arrays;


//usar array e nao fila de objectos!!!!
public class QueueArray<Item> implements Iterable<Item> {
    private Item[] items;
    private int first;
    private int size;

    @SuppressWarnings("unchecked")
    public QueueArray(int max) {
        if (max <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive");
        }
        this.items = (Item[]) new Object[max];
        this.first = 0;
        this.size = 0;
    }

    public void enqueue(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Null Argument");
        }

        if (size == items.length) {
            throw new OutOfMemoryError("Queue is Full");
        }

        int index = (first + size) % items.length;
        items[index] = item;
        size++;
    }

    public Item dequeue() {
        if (isEmpty()) {
            return null;
        } else {
            Item temp = items[first];
            items[first] = null;
            first = (first + 1) % items.length;
            size--;
            return temp;
        }
    }

    public Item peek() {
        return isEmpty() ? null : items[first];
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

    public QueueArray<Item> shallowCopy() {
        QueueArray<Item> temp = new QueueArray<>(items.length);
        temp.items = Arrays.copyOfRange(items, first, first + size);
        temp.size = size;

        return temp;
    }
        public Iterator<Item> iterator () {
            return new QueueIterator();
        }

        private class QueueIterator implements Iterator<Item> {
            private int iteratorIndex;

            public QueueIterator() {
                iteratorIndex = 0;
            }

            public boolean hasNext() {
                return iteratorIndex < size;
            }

            public Item next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No next elements in the queue");
                }
                Item result = items[(first + iteratorIndex) % items.length];
                iteratorIndex++;
                return result;
            }

            public void remove() {
                throw new UnsupportedOperationException("Iterator doesn't support removal");
            }
        }



    public static void testQueue() {
        System.out.println("testQueue_______________________");
        QueueArray<Integer> i = new QueueArray<>(100);
        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        i.enqueue(55);
        i.enqueue(7);
        i.enqueue(700);
        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        i.enqueue(14);
        i.enqueue(8);
        i.dequeue();
        i.dequeue();
        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        for (int j : i) {
            System.out.println("remaining " + j);
        }
        int result = 0;
        while (!i.isEmpty()) {
            i.dequeue();
            result++;
        }
        System.out.println("Is empty is ->" + i.isEmpty());
        System.out.println("had " + result + " items left.");
        System.out.println('\n');

    }

    public static void testQueueString() {
        System.out.println("testQueueString_____________");
        QueueArray<String> i = new QueueArray<>(6);
        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        i.enqueue("António");
        i.enqueue("Bela");

        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        for (String j : i) {
            System.out.println("item is " + j);
        }
        i.enqueue("Outuno");
        i.enqueue("Diego");
        i.enqueue("Primavera");
        i.enqueue("Laura");

        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        for (String j : i) {
            System.out.println("item is " + j);
        }
        i.dequeue();
        i.dequeue();
        i.dequeue();
        i.enqueue("Ivan");
        i.dequeue();
        System.out.println("size=" + i.size());
        System.out.println("top item is " + i.peek());
        for (String j : i) {
            System.out.println("item is " + j);
        }
        System.out.println('\n');

    }

    public static void testShallowCopy() {
        System.out.println("testShallowCopy_____________");
        QueueArray<String> i = new QueueArray<>(15);
        i.enqueue("Antonio");
        i.enqueue("Bela");
        i.enqueue("Diego");
        i.enqueue("Felizberto");
        i.enqueue("Octavio");
        i.enqueue("Marta");
        i.enqueue("Joana");
        i.dequeue();

        QueueArray<String> temp = i.shallowCopy();
        System.out.println("top is " + i.peek());
        for (String j : i) {
            System.out.println("inicial array " + j);
        }
        System.out.println("top is " + temp.peek());
        for (String j : temp) {
            System.out.println("shallow copy " + j);
        }
        System.out.println('\n');
    }

    public static void main(String[] args) {
        testQueue();
        testQueueString();
        testShallowCopy();


    }
}

