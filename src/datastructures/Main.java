package datastructures;

public class Main {

    public static void main(String[] args) {

        MyHashTable<Student, Integer> table = new MyHashTable<>();

        for (int i = 0; i < 10000; i++) {
            Student s = new Student("Student" + i, i);
            table.put(s, i);
        }
        BST<Integer, String> tree = new BST<>();

        tree.put(5, "A");
        tree.put(2, "B");
        tree.put(7, "C");

        System.out.println(tree.get(2));
        System.out.println("Finished adding 10000 elements");
    }

}