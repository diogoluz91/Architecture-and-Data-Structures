package aed.tables;


import java.util.*;

public class ForgettingCuckooHashTable<Key, Value> implements ISymbolTable<Key, Value> {

    private static int[] primesTable0 = {7, 17, 37, 79, 163, 331, 673, 1361, 2729, 5471, 10949, 21911, 43853, 87719, 175447, 350899, 701819, 1403641, 2807303, 5614657, 11229331, 22458671, 44917381, 89834777, 179669557};

    private static int[] primesTable1 = {11, 19, 41, 83, 167, 337, 677, 1367, 2731, 5477, 10957, 21929, 43867, 87721, 175453, 350941, 701837, 1403651, 2807323, 5614673, 11229341, 22458677, 44917399, 89834821, 179669563};
    private int[] m;  // Tamanho das tabelas T0 e T1
    private int primeIndex;  // Índice para selecionar tamanhos de tabela de primos
    private int[] size;  // Tamanho atual das tabelas T0 e T1
    private float loadFactor;  // Fator de carga atual das tabelas T0 e T1
    private Pair[] h0;  // Tabela T0 como array
    private Pair[] h1;  // Tabela T1 como array

    class Pair {
        private Key key;
        private Value value;

        public Pair(Key key, Value value) {
            this.key = key;
            this.value = value;
        }

        public Key getKey() {
            return key;
        }

        public Value getValue() {
            return value;
        }
    }

    private int hash(Key key, int tableIndex) {
        return (key.hashCode() & 0x7fffffff) % m[tableIndex];
    }

    private int hash0(Key key) {
        return hash(key, 0);
    }

    private int hash1(Key key) {
        return hash(key, 1);
    }

    @SuppressWarnings("unchecked")
    public ForgettingCuckooHashTable(int primeIndex) {
        this.primeIndex = primeIndex;
        this.m = new int[2];
        this.m[0] = primesTable0[primeIndex];
        this.m[1] = primesTable1[primeIndex];
        this.size = new int[2];
        this.size[0] = 0;
        this.size[1] = 0;
        this.loadFactor = 0.125f;
        this.h0 = new ForgettingCuckooHashTable.Pair[m[0]];
        this.h1 = new ForgettingCuckooHashTable.Pair[m[1]];
    }

    public ForgettingCuckooHashTable() {
        this(0);
    }

    public int size() {
        return (this.size[0] + this.size[1]);
    }

    @Override
    public boolean isEmpty() {
        return (this.size[0] + this.size[1]) == 0;
    }

    public int getCapacity() {
        return (this.m[0] + this.m[1]);
    }

    public float getLoadFactor() {
        int totalSize = this.size[0] + this.size[1];
        int totalCapacity = this.m[0] + this.m[1];
        this.loadFactor = (float) totalSize / totalCapacity;
        return this.loadFactor;
    }

    public boolean containsKey(Key k) {
        for (Pair pair : h0) {
            if (pair != null && pair.getKey().equals(k)) {
                return true;
            }
        }
        for (Pair pair : h1) {
            if (pair != null && pair.getKey().equals(k)) {
                return true;
            }
        }
        return false;
    }


    public Value get(Key k) {
        if (!containsKey(k)) return null;
        for (Pair pair : h0) {
            if (pair != null && pair.getKey().equals(k)) {
                return pair.getValue();
            }
        }
        for (Pair pair : h1) {
            if (pair != null && pair.getKey().equals(k)) {
                return pair.getValue();
            }
        }
        return null;
    }


    public void put(Key k, Value v) {
        if (k == null) {
            throw new IllegalArgumentException();
        }
        if (v == null) {
            delete(k);
            return;
        }

        Pair newPair = new Pair(k, v);
        int count = 0;
        for (int i = 0; i < 2; i++) {
            Pair[] currentTable = (i == 0) ? h0 : h1;
            Pair[] nextTable = (i == 0) ? h1 : h0;
            int tempHash = (i == 0) ? hash0(k) : hash1(k);

            Pair displacedPair = currentTable[tempHash];

            if (displacedPair != null) {
                currentTable[tempHash] = newPair;
                nextTable[(i == 1) ? hash0(k) : hash1(k)] = displacedPair;
                this.size[(i == 0) ? 1 : 0]++;
                return;
            }
            int index = tempHash;
            if (currentTable[index] == null) {
                // Posição vazia, faz a inserção
                currentTable[index] = newPair;
                this.size[i]++;
                return;
            }
            if (i == 0) {
                h0 = currentTable;
            } else {
                h1 = currentTable;
            }
        }
        if (hash0(k) == hash1(k)) count++;
        if (count > 2) {
            return;
        }

        // Se chegou aqui, é porque atingiu o número máximo de trocas
        if (getLoadFactor() < 0.5f) {
            this.primeIndex++;
            resizeTables(primesTable0[this.primeIndex], primesTable1[this.primeIndex]);
        }
        put(k, v); // Tenta inserir novamente após o redimensionamento
    }/*
    public void put(Key k, Value v) {
        if (k == null) {
            throw new IllegalArgumentException();
        }
        if (v == null) {
            delete(k);
            return;
        }

        Pair newPair = new Pair(k, v);

        int tempHash0 = hash0(k);
        Pair displacedPair0 = h0[tempHash0];

        int tempHash1 = hash1(k);
        Pair displacedPair1 = h1[tempHash1];
        if (tempHash1 == tempHash0 && tempHash1 == hash0(displacedPair1.getKey())) return;

        if (h0[tempHash0] == null) {
            h0[tempHash0] = newPair;
            size[0]++;
        } else if (h0[tempHash0] != null && h1[tempHash1] == null) {
            h0[tempHash0] = newPair;
            h1[tempHash1] = displacedPair0;
            size[1]++;
        } else {
            // Verifica se a chave está presente nas duas tabelas e atualiza ambas
            if (containsKey(k)) {
                h0[hash0(newPair.getKey())] = newPair;
                h1[hash1(displacedPair0.getKey())] = displacedPair0;
                put(displacedPair1.getKey(), displacedPair1.getValue());
            } else {
                put(displacedPair1.getKey(), displacedPair1.getValue());
            }
        }

        if (getLoadFactor() > 0.75f) {
            primeIndex++;
            resizeTables(primesTable0[primeIndex], primesTable1[primeIndex]);
        }
    }
*/

    @SuppressWarnings("unchecked")
    private void resizeTables(int newH0Size, int newH1Size) {
        Pair[] newH0 = new ForgettingCuckooHashTable.Pair[newH0Size];
        Pair[] newH1 = new ForgettingCuckooHashTable.Pair[newH1Size];
        this.m[0] = newH0Size;
        this.m[1] = newH1Size;
        for (Pair pair : h0) {
            if (pair != null) {
                int index = hash0(pair.getKey());
                newH0[index] = pair;
            }
        }

        for (Pair pair : h1) {
            if (pair != null) {
                int index = hash1(pair.getKey());
                newH1[index] = pair;
            }
        }

        h0 = newH0;
        h1 = newH1;
        getLoadFactor();
    }

    public void delete(Key k) {
        if (!containsKey(k)) {
            return;
        } else {
            for (int i = 0; i < m[0]; i++) {
                if (h0[i] != null && h0[i].getKey().equals(k)) {
                    h0[i] = null;
                    size[0]--;
                    return;
                }
            }

            for (int i = 0; i < m[1]; i++) {
                if (h1[i] != null && h1[i].getKey().equals(k)) {
                    h1[i] = null;
                    size[1]--;
                    return;
                }
            }
        }
    }


    public Iterable<Key> keys() {
        return new KeyIterator();
    }

    private class KeyIterator implements Iterator<Key>, Iterable<Key> {
        private int h0Index = 0;
        private int h1Index = 0;

        public boolean hasNext() {
            return h0Index < h0.length || h1Index < h1.length;
        }

        public Key next() {
            if (h0Index < h0.length && h0[h0Index] != null) {
                return h0[h0Index++].getKey();
            } else if (h1Index < h1.length && h1[h1Index] != null) {
                return h1[h1Index++].getKey();
            } else {
                throw new NoSuchElementException("Não há mais chaves.");
            }
        }

        public void remove() {
            throw new UnsupportedOperationException("Iterator doesn't support removal");
        }

        @Override
        public Iterator<Key> iterator() {
            return this;
        }

    }


    public void setSwapLogging(boolean state) {
        //TODO: implement
    }

    public float getSwapAverage() {
        //TODO: implement
        return 0.0f;
    }

    public float getSwapVariation() {
        //TODO: implement
        return 0.0f;
    }

    public void advanceTime(int hours) {
        //TODO: implement
    }


}
