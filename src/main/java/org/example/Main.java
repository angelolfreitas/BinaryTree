package org.example;

import org.example.implementation.AVLTree;
import org.example.structure.BinaryTree;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        AVLTree tree = new AVLTree();
        System.out.println("oi");
        tree.add(30.0, 20.0, 40.0, 10.0, 25.0, 35.0, 50.0, 5.0, 15.0);

        tree.search(
                n -> System.out.print(n.getValue() + " "),
                (n)->{}
        );

        tree.search(
                (n)->{},
                n -> System.out.print(n.getValue() + " ")
        );

    }
}