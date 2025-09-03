public class Main {
    public static void main(String[] args) {
        try {
            ResultManager manager = new ResultManager();
            javax.swing.SwingUtilities.invokeLater(() -> {
                StudentResultGUI gui = new StudentResultGUI(manager);
                gui.setVisible(true);
            });
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
