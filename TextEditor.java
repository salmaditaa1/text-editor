 import java.util.Stack;

    public class TextEditor {

        private String currentText;
        private Stack<String> undoStack;
        private Stack<String> redoStack;

        // Constructor
        public TextEditor() {
            currentText = "";
            undoStack = new Stack<>();
            redoStack = new Stack<>();
        }

        // write: menambahkan teks
        public void write(String text) {
            undoStack.push(currentText);
            currentText += text;
            redoStack.clear();
        }

        // undo: kembali ke teks sebelumnya
        public void undo() {
            if (!undoStack.isEmpty()) {
                redoStack.push(currentText);
                currentText = undoStack.pop();
            } else {
                System.out.println("Tidak ada aksi untuk undo.");
            }
        }

        // redo: memulihkan teks yang di-undo
        public void redo() {
            if (!redoStack.isEmpty()) {
                undoStack.push(currentText);
                currentText = redoStack.pop();
            } else {
                System.out.println("Tidak ada aksi untuk redo.");
            }
        }

        // show: menampilkan teks
        public void show() {
            System.out.println("Isi Text Editor:");
            System.out.println(currentText);
        }


        public static void main(String[] args) {
            TextEditor editor = new TextEditor();

            editor.write("Halo ");
            editor.write("silmi");
            editor.show();

            editor.undo();
            editor.show();

            editor.redo();
            editor.show();
        }
    }


