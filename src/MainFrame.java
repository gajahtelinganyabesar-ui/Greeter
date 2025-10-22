import javax.swing.*;
import java.awt.event.ActionListener; // Tidak wajib, tapi baik untuk kejelasan

public class MainFrame extends JFrame {

    // Deklarasi komponen sebagai field kelas
    // Ini penting agar komponen bisa diakses di luar constructor (jika dibutuhkan),
    // meskipun dalam contoh ini, kita menggunakan lambda di dalam constructor.
    private final JLabel nameLabel = new JLabel("Enter your name:");
    private final JTextField nameField = new JTextField(15);
    private final JButton greetButton = new JButton("Say Hello");
    private final JLabel greetingLabel = new JLabel(" "); // Label kosong untuk hasil

    public MainFrame() {

        // --- FRAME SETUP (Slide 14) ---

        setTitle("My First GUI");
        setSize(400, 200);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        // --- COMPONENTS & PANEL SETUP (Slide 16) ---


        JPanel panel = new JPanel();


        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(greetButton);
        panel.add(greetingLabel);


        this.add(panel);

        // --- ACTION LISTENER (Slide 17) ---

        // Menambahkan ActionListener ke tombol

        greetButton.addActionListener(e -> {

            String name = nameField.getText();


            greetingLabel.setText("Hello, " + name + "!");
        });

        // Catatan: Anda tidak perlu memanggil setVisible(true) di sini.
        // setVisible(true) dipanggil di kelas Main.java setelah objek dibuat.
    }
}