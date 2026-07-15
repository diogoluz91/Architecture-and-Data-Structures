package aed.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Optional;

import aed.collections.UNode;

public class StingyList<Item> implements Iterable<Item> {
    private static final long NULL = 0L;

    private int size;
    private long first;
    private long last;

    public StingyList() {

        first = NULL;
        last = NULL;
        size = 0;
    }


    // Embora não seja obrigatório, aconselho-vos a implementar estes 3 métodos seguintes, pois o código da StingyList pode
    // ser implementado de forma simples com base nestes métodos.

    // Dado um long que representa o endereço do nó atual (node), e um segundo long que representa o endereço do nó
    // de onde viemos numa sequência antes de chegar ao nó atual, devolve uma referência para o nó onde queremos ir a seguir.
    // Este método funciona quer estejamos a "viajar" da esquerda para a direita, ou da direita para a esquerda,
    // como podemos ver no seguinte diagrama:
    //       from -- to --> Node -- to --> beyond
    //       beyond <-- to -- Node <-- to -- from
    //
    private static long getBeyond(long nodeAddr, long fromAddr) {
        if (nodeAddr == NULL) {
            throw new IllegalArgumentException();
        }
        try {

            long prevNextAddrNode = UNode.get_prev_next_addr(nodeAddr);
            long prevNextAddrFrom = UNode.get_prev_next_addr(fromAddr);
            return prevNextAddrNode ^ prevNextAddrFrom;

        } catch (NullPointerException e) {
            throw new IllegalArgumentException();
        }
    }


    // Atualiza uma das referências do nó (pode ser usado para atualizar o previous ou o next).
    // Recebe como argumento um endereço para o nó, um endereço para a ligação que queremos atualizar (previous ou next),
    // e o novo endereço a usar. Se passármos o previous, este método atualiza apenas o ponteiro para o previous
    // mantendo o ponteiro para o next, e vice-versa.
    private static void updateNodeReference(long nodeAddr, long oldAddr, long newAddr) {
        if (nodeAddr == NULL) {
            throw new IllegalArgumentException();
        }
        try {
            long prevNextAddr = UNode.get_prev_next_addr(nodeAddr);
            if (prevNextAddr != NULL) {
                long updatedPrevNextAddr = (prevNextAddr ^ oldAddr) ^ newAddr;
                UNode.set_prev_next_addr(nodeAddr, updatedPrevNextAddr);
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    //Atualiza ambas as referências do nó em simultâneo (previous e next). Útil quando queremos atualizar ambas,
    //e já temos as referências para o novo previous e o novo next. Recebe como argumentos o novo nó previous para o
    // qual queremos apontar, e o novo nó next para o qual queremos apontar.
    private static void updateBothNodeReferences(long nodeAddr, long prevAddr, long nextAddr) {
        if (nodeAddr == NULL) {
            throw new IllegalArgumentException();
        }
        try {
            long prevNextAddr = prevAddr ^ nextAddr;
            UNode.set_prev_next_addr(nodeAddr, prevNextAddr);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }


    //Stingy List Methods
    private long getNodeAtIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        long currentNodeAddr;
        long nextNodeAddr;
        if (index <= size / 2) {
            currentNodeAddr = first;
            nextNodeAddr = getBeyond(currentNodeAddr, last);
            for (int i = 0; i < index; i++) {
                long temp = currentNodeAddr;
                currentNodeAddr = nextNodeAddr;
                nextNodeAddr = getBeyond(currentNodeAddr, temp);
            }
        } else {
            currentNodeAddr = last;
            nextNodeAddr = getBeyond(currentNodeAddr, first);
            for (int i = size - 1; i > index; i--) {
                long temp = currentNodeAddr;
                currentNodeAddr = nextNodeAddr;
                nextNodeAddr = getBeyond(currentNodeAddr, temp);
                System.out.println("size/2 is here");
            }
        }

        return currentNodeAddr;

    }
  

    public void add(Item item) {
        if (item == null)
            throw new IllegalArgumentException();
        //long nextAddr=getBeyond(last,getBeyond(last,first));
        long newNodeAddr = UNode.create_node(item, NULL, NULL);
        try {
            if (newNodeAddr != NULL) {
                if (isEmpty()) {
                    first = newNodeAddr;
                } else {
                    long newAddr = getBeyond( newNodeAddr,last);
                    updateBothNodeReferences(last,newNodeAddr,newAddr);
                    //System.out.println("Added item is " + UNode.get_item(newNodeAddr));
                }

                last = newNodeAddr;
                //System.out.println("Last item is " + UNode.get_item(last));

                size++;
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        }

    }


    public Item remove() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        Item item = UNode.get_item(last);
        long prevAddr = last;
        UNode.free_node(last);
        if (last != NULL) {

            last = getBeyond(last, first);
            updateNodeReference(last, prevAddr, NULL);
            size--;
        }
        return item;
    }


    public Item get() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return UNode.get_item(last);
    }

    public Item get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        long nodeAddr = getNodeAtIndex(i);
        return UNode.get_item(nodeAddr);

    }


    public Item getSlow(int i) {
        if (i < 0 || i >= size) {
                throw new IllegalArgumentException();
        }

        long currentNodeAddr = first;

        long nextNodeAddr = getBeyond(currentNodeAddr, last);
        for (int index = 0; index < i; index++) {
            currentNodeAddr = nextNodeAddr;
            nextNodeAddr = getBeyond(nextNodeAddr, last);
        }
        UNode.free_node(nextNodeAddr);
        return UNode.get_item(currentNodeAddr);
    }


    public void addAt(int i, Item item) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException();
        }

        if (i == size) {
            add(item);
        } else {
            long currentNodeAddr = getNodeAtIndex(i);
            long nextNodeAddr = getBeyond(currentNodeAddr, last);
            long newNodeAddr = UNode.create_node(item, currentNodeAddr, nextNodeAddr);

            updateBothNodeReferences(currentNodeAddr, UNode.get_prev_next_addr(currentNodeAddr) ^ nextNodeAddr, newNodeAddr);
            updateBothNodeReferences(nextNodeAddr, UNode.get_prev_next_addr(nextNodeAddr), newNodeAddr);
            size++;
        }

    }


    public Item removeAt(int i) {
        if (isEmpty() || i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (i == size - 1) {
            return remove();
        } else {
            long currentNodeAddr = getNodeAtIndex(i);
            long prevNodeAddr = UNode.get_prev_next_addr(currentNodeAddr);
            long nextAddr = getBeyond(currentNodeAddr, last);

            if (prevNodeAddr != NULL) {
                updateBothNodeReferences(prevNodeAddr, currentNodeAddr, nextAddr);
            } else {
                // Se removemos o primeiro elemento, atualizamos o first
                first = nextAddr;
            }

            size--;

            Item removedItem = UNode.get_item(currentNodeAddr);
            UNode.free_node(currentNodeAddr);
            return removedItem;
        }
    }


    public void reverse() {
        if (size <= 1) {
            throw new IndexOutOfBoundsException();
        }

        long currentNodeAddr = first;
        long prevAddr = NULL;
        long nextAddr;

        while (currentNodeAddr != NULL) {
            nextAddr = getBeyond(currentNodeAddr, prevAddr);
            updateBothNodeReferences(currentNodeAddr, prevAddr, nextAddr);
            prevAddr = currentNodeAddr;
            currentNodeAddr = nextAddr;
        }


        last = first;
        first = prevAddr;
    }


    public StingyList<Item> reversed() {
        /*StingyList<Item> list = new StingyList<Item>();
        list.first = this.last;
        list.last = this.first;
        if (size > 0) {
            long currentNodeAddr = last;
            long nextNodeAddr = getBeyond(last, first);
            long tempAddr = NULL;
            for (int index = 0; index < size; index++) {
                list.add(UNode.get_item(currentNodeAddr));
                tempAddr = currentNodeAddr;
                currentNodeAddr = nextNodeAddr;
                nextNodeAddr = getBeyond(nextNodeAddr, tempAddr);
            }
        }
        return list;
    */
        StingyList<Item> list = new StingyList<Item>();
        list.first = this.last;
        list.last = this.first;

        for (int index = size - 1; index >= 0; index--) {
            long nodeAddr = getNodeAtIndex(index);
            list.add(UNode.get_item(nodeAddr));
        }

        return list;
    }

    public void clear() {
        while (!isEmpty()) {
            UNode.free_node(first);
        }
        first = NULL;
        last = NULL;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public Object[] toArray() {
        Object[] array = new Object[size];
        long currentNodeAddr = first;

        for (int index = 0; index < size; index++) {
            if (currentNodeAddr == NULL) {
                throw new NullPointerException();
            }
            array[index] = UNode.get_item(currentNodeAddr);
            currentNodeAddr = getBeyond(currentNodeAddr, last);
        }

        return array;
    }


    @Override
    public Iterator<Item> iterator() {
        return new StingyListIterator();
    }

    private class StingyListIterator implements Iterator<Item> {
        private long currentNodeAddr = first;

        @Override
        public boolean hasNext() {
            return currentNodeAddr != NULL;
        }

        @Override
        public Item next() {
            if (!hasNext()) {
                return null;
            }

            Item item = UNode.get_item(currentNodeAddr);
            long prevNodeAddr = UNode.get_prev_next_addr(currentNodeAddr);
            currentNodeAddr = getBeyond(currentNodeAddr, prevNodeAddr);

            return item;
        }

    }


    public static void testAddString() {
        StingyList<Integer> list = new StingyList<Integer>();
        list.add(10);
        list.add(1999);
        list.add(43);
        list.add(21);
        list.add(753);
        list.add(47);
        list.add(4);
        list.add(5);
        list.add(4447);
        list.add(1231);
        list.add(12);
        list.add(23);
        list.add(4);
        list.add(47);
        list.add(2222);
        Object[] array = list.toArray();
        int i = 0;
        while (i < list.size) {
            System.out.println(array[i++]);
        }
        System.out.println(("size is=" + list.size()));
        System.out.println("item " + " = " + list.get(5));

        for (int in = 0; in < list.size; in++)
            System.out.println("item " + in + " = " + list.get(in));

        System.out.println("first is:" + list.first + "////   last is=" + list.last);

    }

    public static void main(String[] args) {
        testAddString();

    }

}






