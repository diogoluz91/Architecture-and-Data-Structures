package aed.tables;

import java.math;
import java.util.HashMap;
import java.util.Objects;

public class ForgettingCuckooHashTable<Key, Value> implements ISymbolTable<Key, Value> {


    private static int[] primesTable0 = {
            7, 17, 37, 79, 163, 331,
            673, 1361, 2729, 5471, 10949,
            21911, 43853, 87719, 175447, 350899,
            701819, 1403641, 2807303, 5614657,
            11229331, 22458671, 44917381, 89834777, 179669557
    };

    private static int[] primesTable1 = {
            11, 19, 41, 83, 167, 337,
            677, 1367, 2731, 5477, 10957,
            21929, 43867, 87721, 175453, 350941,
            701837, 1403651, 2807323, 5614673,
            11229341, 22458677, 44917399, 89834821, 179669563
    };
    private int[] m;
    private int primeIndex;
    private int[] size;
    private float[] loadFactor;
    private HashMap<Key, Value> h0;
    private HashMap<Key, Value> h1;


    @SuppressWarnings("unchecked")
    public ForgettingCuckooHashTable(int primeIndex) {
        this.primeIndex = primeIndex;
        this.m = new int[2];
        this.m[0] = primesTable0[primeIndex];
        this.m[1] = primesTable1[primeIndex + 1];
        this.size = new int[2];
        this.size[0] = 0;
        this.size[1] = 0;
        this.loadFactor = new float[2];
        this.loadFactor[0] = 0.75f;
        this.loadFactor[1] = 0.75f;
        this.h0 = new HashMap<>(this.m[0]);
        this.h1 = new HashMap<>(this.m[1]);


    }
    // Função de dispersão h0
    private int h0(Object key) {
        // Implementação simples usando o método hashCode()
        int hash = Objects.hashCode(key);
        return Math.abs(hash) % this.m[0];
    }

    // Função de dispersão h1
    private int h1(Object key) {
        int hash = Objects.hashCode(key);
        return Math.abs(hash) % this.m[1];
    }
    public ForgettingCuckooHashTable() {
        this(0);
    }

    public int size() {
        return this.size[0] + this.size[1];
    }

    @Override
    public boolean isEmpty() {

        return (this.size[0] + this.size[1]) == 0;
    }

    public int getCapacity() {
        return this.m[0] + this.m[1];
    }

    public float getLoadFactor() {
        if (this.isEmpty()) return 0.0f;
        float result = (float) (this.size[0] + this.size[1]) / (this.m[0] + this.m[1]); //adicionando o float antes da conta, garante que o resultado seja float. Importante porque a a divisao envolve inteiros.
        return result;
    }

    public boolean containsKey(Key k) {
        // Verifica se a chave está na primeira tabela (h0)
        if (h0.containsKey(k)) {
            return true;
        }

        // Verifica se a chave está na segunda tabela (h1)
        if (h1.containsKey(k)) {
            return true;
        }

        // Se a chave não estiver em nenhuma das tabelas
        return false;
    }

    public Value get(Key k) {
        if (h0.containsKey(k)) {
            return this.h0.get(k);
        } else if (h1.containsKey(k)) {
            return this.h1.get(k);
        }
        return null;
    }

    public void put(Key k, Value v) {
        if (h0.containsKey(k) && !h1.containsKey(k)) {
            h1.put(k,h0.get(k));
            h0.put(k, v);
        } else if (h0.containsKey(k) && h1.containsKey(k)) {
            return;
        } else {
            // Se a chave não estiver em nenhuma das tabelas
            if (h0.size() < m[0]) {
                // Adiciona à tabela h0 se h0 não estiver cheia
                h0.put(k, v);
            } else if (h1.size() < m[1]) {
                // Adiciona à tabela h1 se h1 não estiver cheia
                h1.put(k, v);
            } else {
                // Se ambas as tabelas estiverem cheias, você precisa lidar com realocação ou tratamento adequado.
                System.out.println("Tabelas cheias, implemente lógica de realocação ou tratamento adequado.");
            }
        }
        // Atualiza os tamanhos e fatores de carga
        size[0] = h0.size();
        size[1] = h1.size();
        loadFactor[0] = (float) size[0] / m[0];
        loadFactor[1] = (float) size[1] / m[1];
    }



    public void delete(Key k) {
        //TODO: implement
    }

    public Iterable<Key> keys() {
        return new KeyIterator();
    }

    private class KeyIterator implements Iterator<Key>, Iterable<Key> {
        //TODO: implement

        KeyIterator() {
            //TODO: implement
        }

        public boolean hasNext() {
            //TODO: implement
            return false;
        }

        public Key next() {
            return null;
            //TODO: implement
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
