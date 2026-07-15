package aed.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class Cordel implements Iterable<String> {

    //Nesta implementação, iremos usar a própria classe Cordel como nó, em vez de termos uma classe separada para representar
    //os nós.
    //Há algumas razões para fazer isto, a mais importante é que pretendemos fazer uma implementação imutável (não destrutiva)
    //de cordeis, o que quer dizer que uma vez criado um cordel, os seus campos não vão mais ser alterados, e portanto
    //quer dizer que parte dos nossos métodos vão ter que retornar cordéis, pois é a única forma de conseguirmos construir
    //cordéis mais elaborados. Por exemplo, quando quero concatenar uma string a um cordel, vou ter que retornar um
    // novo cordel (não posso alterar o cordel original) que corresponde a um nó de concatenação entre o cordel original e um
    // novo cordel folha com a string recebida.

    //Devido a esta característica, e ao facto de toda a informação que precisamos estar guardada no nó, não
    //se justifica estar a criar uma classe interna Node, e fazer com que a Classe cordel tenha apenas um membro root
    // (iríamos gastar mais memória sem nenhuma vantagem).

    //Estes membros são declarados como final, para o compilador de Java garantir que uma vez definidos no construtor
    //nunca mais podem ser alterados.
    private final Cordel left;
    private final Cordel right;
    //Importante: normalmente, os cordéis implementam-se usando apenas informação sobre o tamanho da subárvore esquerda
    private final int leftLength;
    //Mas no nosso caso, queremos também guardar informação sobre o tamanho da subárvore direita para tornar a contatenação
    //ligeiramente mais eficiente (se não tivessemos este membro, teríamos de pagar O(log n) para calcular o tamanho do
    //lado direito)
    private final int rightLength;
    private final String string;

    //Cria e inicializa um cordel folha (LEAF) com a string s recebida
    //A string s não pode ser nula
    public Cordel(String s) {
        if (s == null) throw new IllegalArgumentException();

        this.left = null;
        this.right = null;
        this.leftLength = 0;
        this.rightLength = 0;
        this.string = s;
    }

    //Cria e inicializa um cordel que corresponde a um nó de concatenação (CONCAT)
    //e que concatena os dois cordéis recebidos
    public Cordel(Cordel left, Cordel right) {
        this.left = left;
        this.right = right;
        this.leftLength = left.length();
        this.rightLength = right.length();
        this.string = null;
    }

    //Retorna o tamanho de um cordel, ou seja, o número de caracteres total guardado no cordel.
    public int length() {
        return this.leftLength + this.rightLength + (this.string == null ? 0 : this.string.length());
        // adiciona o tamanho dos nos filho se houver e de uma string se nao for nula(CONCAT)
        //Se for no filho so vai ter string logo so se adiciona o tamanho do filho,
        //Se for no de CONCAT vai adicionar o tamanho dos nos filhos deste e a string é zero
    }

    //Dado uma string, retorna um novo cordel que corresponde à concatenação à direita da string recebida com o cordel.
    public Cordel append(String s) {

        Cordel appendedCordel = new Cordel(s);
        return new Cordel(this, appendedCordel);
    }

    //Dado um Cordel c, retorna um novo cordel que corresponde à concatenação à direita do cordel c recebido com o cordel.
    public Cordel append(Cordel c) {

        return new Cordel(this, c);
    }

    //Dado uma string, retorna um novo cordel que corresponde à concatenação à esquerda da string recebida com o cordel.
    public Cordel prepend(String s) {
        Cordel appendedCordel = new Cordel(s);
        return new Cordel(appendedCordel, this);
    }

    //Dado um Cordel c, retorna um novo cordel que corresponde à concatenação à esquerda do cordel c recebido com o cordel.
    public Cordel prepend(Cordel c) {

        return new Cordel(c, this);
    }

    //Imprime as strings guardadas dentro deste cordel, pela ordem da string mais à esquerda para a mais à direita.
    //Não imprime mudanças de linha.
    public void print() {
        if (this.string != null) {
            System.out.print(this.string);
        } else {
            if (this.left != null) {
                this.left.print();
            }
            if (this.right != null) {
                this.right.print();
            }
        }
    }

    //Igual ao anterior, mas imprime uma nova linha no fim
    public void println() {
        print();
        System.out.println();
    }

    //Imprime informação sobre cada um dos nós da árvore.
    public void printInfo() {
        if (this.string != null) {
            System.out.print("LEAF:\"" + this.string + "\"");
        } else {
            int leftLength = this.leftLength;
            int rightLength = this.rightLength;

            System.out.print("CONCAT[" + leftLength + "," + rightLength + "]:{");

            if (this.left != null) {
                // System.out.print("  ");
                this.left.printInfo();
            }

            System.out.print(",");

            if (this.right != null) {
                //System.out.print("  ");
                this.right.printInfo();
            }

            System.out.print("}");
        }
    }

    //igual ao anterior, mas imprime uma nova linha no fim
    public void printInfoNL() {
        this.printInfo();
        System.out.println();
    }

    //Dado um índice, devolve o caracter correspondente ao índice i do cordel.
    public char charAt(int i) {
        if (i < 0 || i >= this.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (this.string != null) {
            String s = this.string;
            return s.charAt(i);

        } else {
            int leftLength = this.leftLength;

            if (i < leftLength) {
                return this.left.charAt(i);
            } else {
                return this.right.charAt(i - leftLength);
            }
        }
    }

    //Dado um índice, parte o cordel em dois cordéis no índice i. É devolvido um array com 2 cordéis.
    // O primeiro cordel contém as strings com todos os caracteres desde o índice 0 até o índice i-1,
    // e o segundo cordel contém as strings com todos os caracteres desde o índice i até ao fim.
    public Cordel[] split(int i) {
        if (i < 0 || i > length()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        Cordel[] result = new Cordel[2];

        if (this.string != null) {
            // Caso 1: Nó folha
            String s1 = this.string.substring(0, i);
            String s2 = this.string.substring(i);
            result[0] = new Cordel(s1);
            result[1] = new Cordel(s2);
        } else {
            int leftLength = this.leftLength;
            //2)
            if (i == leftLength) {
                // Caso 2: Índice de divisão coincide com o tamanho da subárvore esquerda
                result[0] = this.left;
                result[1] = this.right;
                //3)
            } else if (i < leftLength) {
                // Caso 3: Índice menor que o tamanho da subárvore esquerda
                Cordel[] leftResult = this.left.split(i);
                result[0] = leftResult[0];
                result[1] = new Cordel(leftResult[1], this.right);
                //4)
            } else {
                // Caso 4: Índice maior que o tamanho da subárvore esquerda
                Cordel[] rightResult = this.right.split(i - leftLength);
                result[0] = new Cordel(this.left, rightResult[0]);
                result[1] = rightResult[1];
            }
        }
        return result;
    }

    //Dado um índice, e uma string que não pode ser nula, retorna um cordel que corresponde ao
    // resultado de inserirmos a string s, na posição i do cordel.
    public Cordel insertAt(int i, String s) {
        if (i == 0) {
            // Caso prepend
            Cordel newLeaf = new Cordel(s);
            return newLeaf.append(this);
        } else if (i == this.length()) {
            // Caso append
            Cordel newLeaf = new Cordel(s);
            return this.append(newLeaf);
        } else {
            // Caso geral
            Cordel[] splitResult = this.split(i);
            Cordel left = splitResult[0];
            Cordel right = splitResult[1];
            Cordel newLeaf = new Cordel(s);

            // Concatenar left com newLeaf e, em seguida, com right
            return left.append(newLeaf).append(right);
        }
    }

    //Dado um índice i, e um tamanho, apaga a partir do índice i do cordel
    // um número de caracteres correspondentes ao tamanho recebido.
    public Cordel delete(int i, int length) {
        if (i == 0) {
            // Caso i = 0, equivalent to returning the right part of the split
            Cordel[] splitResult = this.split(length);
            return splitResult[1];
        } else {
            // Caso geral
            Cordel[] splitResult1 = this.split(i);
            Cordel left = splitResult1[0];

            // Fazer novo split por i + length
            Cordel[] splitResult2 = splitResult1[1].split(length);
            Cordel middle = splitResult2[0];
            Cordel right = splitResult2[1];

            // Juntar a 1.ª parte do split inicial com a 2.ª parte do split final
            return left.append(right);
        }
    }


//Devolve um iterador que vai percorrer todas as strings guardadas em nós folha deste cordel,
// pela ordem correta (i.e. da esquerda para a direita).


    @Override
    public Iterator<String> iterator() {
        return new CordelIterator(this);
    }

    private static class CordelIterator implements Iterator<String> {
        private Stack<Cordel> stack;

        public CordelIterator(Cordel root) {
            this.stack = new Stack<>();
            initializeStack(root);
        }

        private void initializeStack(Cordel node) {
            if (node.string != null) {
                this.stack.push(node);
            } else {
                if (node.right != null) { //primeiro adiciona-se o valores a direita e depois a esquerda
                    initializeStack(node.right);
                }
                if (node.left != null) {
                    initializeStack(node.left);
                }


            }

        }


        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            Cordel current = stack.pop();

            while (current != null && current.string == null) {
                if (current.right != null) {
                    initializeStack(current.right);
                }
                current = current.left;
            }

            return (current != null) ? current.string : null;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Remove operation is not supported");
        }
    }


    //Dado um índice i, e um tamanho, imprime um número de caracteres do cordel igual ao tamanho recebido,
// a partir do índice i (inclusive).
    public void print(int i, int length) {
        String s = getString(this);

        int maxIndex = (i + length > this.length()) ? this.length() : i + length; //se o tamanho exeder o tamanho da string total nao ha nada a imprimir depois do tamanho total
        if (i > s.length()) return;//se o index é maior que a string total guardada, nao ha nada a imprimir

        for (; i < maxIndex; i++) {
            System.out.print(s.charAt(i));
        }

    }

    private String getString(Cordel current) {
        //A principal diferença entre StringBuilder e String é que StringBuilder é mutável, enquanto String é imutável.
        // complexidade pode variar de O(log n) a O(n), sendo n os nós na arvore
        // Se a árvore for equilibrada, e cada nó contiver uma string curta, a construção terá uma complexidade de O(n)
        StringBuilder s = new StringBuilder();
        if (current.string != null) {
            s.append(current.string);
        } else {
            if (current.left != null) {
                s.append(getString(current.left));
            }

            if (current.right != null) {
                s.append(getString(current.right));
            }
        }
        return s.toString();
    }


    public void println(int i, int length) {
        print(i, length);
        System.out.println();
    }

    private static void construtorTestes() {
        //TESTES AO CONSTRUTOR
        String s = "ola";
        Cordel cordel = new Cordel(s);
        System.out.println(cordel.string);

        String s1 = "teste";
        Cordel cordel1 = new Cordel(s1);
        System.out.println(cordel1.string);
        System.out.println("tamanho " + s1.length());

        String s2 = "boa[]sorte[]para[]o[]projeto.";
        Cordel cordel2 = new Cordel(s2);
        System.out.println(cordel2.string);
        System.out.println("tamanho " + s2.length());


        Cordel cordel3 = new Cordel(cordel2, cordel1);
        System.out.println(cordel3.leftLength + cordel3.rightLength);
        Cordel cordel4 = new Cordel(cordel3, cordel);
        System.out.println(cordel4.leftLength);
    }

    private static void printTestes() {
        //TESTES DE IMPRESSAO
        //criaçao de cordeis
        String s = "ola";
        Cordel cordel = new Cordel(s);
        String s1 = "teste";
        Cordel cordel1 = new Cordel(s1);
        String s2 = "boa[]sorte[]para[]o[]projeto.";
        Cordel cordel2 = new Cordel(s2);
        Cordel cordel3 = new Cordel(cordel2, cordel1);
        Cordel cordel4 = new Cordel(cordel3, cordel);

        //testes de metodos
        cordel4.println();

        cordel4.printInfoNL();
        cordel3.printInfoNL();
        cordel1.printInfoNL();
        cordel2.printInfoNL();

        //Testing CharFuntions
        System.out.println(cordel4.charAt(0));
        System.out.println(cordel4.charAt(1));
        System.out.println(cordel4.charAt(2));
        System.out.println(cordel1.charAt(1));

        //TESTING SPLIT
        Cordel[] result = cordel3.split(28);
        result[0].printInfoNL();
        result[1].printInfoNL();

        //TESTING PRINT(I,Length)
        System.out.println("TESTES DE PRINT(I,LENGTH)");
        // cordel.println(1, 1);
        cordel4.println(0, 300);
    }

    private static void measureCordelAppendPerformance() {
        int n = 1000;
        long startTime, endTime;

        for (int i = 1; i <= n; i *= 2) {
            Cordel cordel1 = generateCordelOfSize(i);
            Cordel cordel2 = generateCordelOfSize(i);

            startTime = System.nanoTime();
            Cordel result = cordel1.append(cordel2);
            endTime = System.nanoTime();

            System.out.println("Cordel Append - Size: " + i + ", Time: " + (endTime - startTime) + " ns");
        }
    }

    private static void measureCordelInsertAtPerformance() {
        int n = 1000;
        long startTime, endTime;

        for (int i = 1; i <= n; i *= 2) {
            Cordel cordel1 = generateCordelOfSize(i);
            String insertion = generateStringOfSize(i);

            startTime = System.nanoTime();
            Cordel result = cordel1.insertAt(i / 2, insertion);
            endTime = System.nanoTime();

            System.out.println("Cordel InsertAt - Size: " + i + ", Time: " + (endTime - startTime) + " ns");
        }
    }
    // Método para concatenar duas strings
    public static String concatenateStrings(String str1, String str2) {
        // Verifica se alguma das strings é nula e trata a concatenação
        if (str1 == null) {
            return (str2 == null) ? "" : str2;
        } else if (str2 == null) {
            return str1;
        }

        return str1.concat(str2);
    }

    private static void measureStringConcatenatePerformance() {
        int n = 1000;
        long startTime, endTime;

        for (int i = 1; i <= n; i *= 2) {
            String s1 = generateStringOfSize(i);
            String s2 = generateStringOfSize(i);

            startTime = System.nanoTime();
            String result =concatenateStrings(s1, s2);
            endTime = System.nanoTime();

            System.out.println("String Concatenate - Size: " + i + ", Time: " + (endTime - startTime) + " ns");
        }
    }

    private static void measureStringInsertAtPerformance() {
        int n = 1000;
        long startTime, endTime;

        for (int i = 1; i <= n; i *= 2) {
            String base = generateStringOfSize(i);
            String insertion = generateStringOfSize(i);

            startTime = System.nanoTime();
            String result = base.substring(0, i / 2) + insertion + base.substring(i / 2);
            endTime = System.nanoTime();

            System.out.println("String InsertAt - Size: " + i + ", Time: " + (endTime - startTime) + " ns");
        }
    }

    private static Cordel generateCordelOfSize(int size) {
        Cordel cordel = new Cordel("");
        for (int i = 0; i < size; i++) {
            cordel = cordel.append("a");
        }
        return cordel;
    }

    private static String generateStringOfSize(int size) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append("a");
        }
        return sb.toString();
    }



    public static void main(String[] args) {
        //construtorTestes();
        //printTestes();

        // Testes de razão dobrada

        //measureCordelAppendPerformance();

        //measureCordelInsertAtPerformance();

        //measureStringConcatenatePerformance();

        //measureStringInsertAtPerformance();
        //colocar aqui testes efetuados
    }
}
