//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BinarySearchTree<Integer>bst = new BinarySearchTree<>();

        bst.insert(80);
        bst.insert(50);
        bst.insert(100);
        bst.insert(30);
        bst.insert(40);
        bst.insert(90);
        bst.insert(120);
        bst.insert(55);
        bst.insert(85);

        System.out.println("Postorden");
        bst.transversal("postorden");

        System.out.println("\n\nInorden");
        bst.transversal("inorden");

        System.out.println("\n\nPreorden");
        bst.transversal("preorden");

        System.out.println("\n\nBuscando 65: " + (bst.search(65) != null));

        System.out.println("\n\nEliminando 30...");
        bst.remove(30);
        bst.transversal("inorden");


    }
    }
