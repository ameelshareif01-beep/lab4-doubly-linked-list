import java.util.Scanner;

public class TextEditorApp {

    // Doubly Linked List TextEditor
    static class TextEditor {
        private static class Node {
            String textState;
            Node prev;
            Node next;

            Node(String textState, Node prev, Node next) {
                this.textState = textState;
                this.prev = prev;
                this.next = next;
            }
        }

        private Node currentNode;

        public TextEditor() {
            // Initial empty text state
            currentNode = new Node("", null, null);
        }

        // Add new text (creates new history state)
        public void add(String newText) {
            // Combine current text + new text
            String updatedText = currentNode.textState + newText;

            // Clear redo history (cut off forward link)
            currentNode.next = null;

            // Create new node
            Node newNode = new Node(updatedText, currentNode, null);

            // Link it
            currentNode.next = newNode;
            currentNode = newNode;
        }

        // Undo one step
        public String undo() {
            if (currentNode.prev != null) {
                currentNode = currentNode.prev;
                return currentNode.textState;
            } else {
                return "Nothing to undo.";
            }
        }

        // Redo one step
        public String redo() {
            if (currentNode.next != null) {
                currentNode = currentNode.next;
                return currentNode.textState;
            } else {
                return "Nothing to redo.";
            }
        }

        // Print current state
        public void printCurrent() {
            System.out.println("Current Text: \"" + currentNode.textState + "\"");
        }
    }

    // Menu-driven app
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        while (true) {
            System.out.println("\n--- Text Editor Menu ---");
            System.out.println("1. Add Text");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Print Current Text");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter text to add: ");
                    String newText = sc.nextLine();
                    editor.add(newText);
                    break;

                case 2:
                    System.out.println("Undo result: " + editor.undo());
                    break;

                case 3:
                    System.out.println("Redo result: " + editor.redo());
                    break;

                case 4:
                    editor.printCurrent();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
