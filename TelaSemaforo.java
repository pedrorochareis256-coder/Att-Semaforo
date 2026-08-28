import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;

public class TelaSemaforo extends JFrame {

    private final LogicaSemaforo logica;
    private final PainelSemaforo painelSemaforo;
    private final JLabel rotuloEstado;

    public TelaSemaforo() {
        logica = new LogicaSemaforo();

        setTitle("Semáforo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        painelSemaforo = new PainelSemaforo(logica);
        add(painelSemaforo, BorderLayout.CENTER);

        rotuloEstado = new JLabel(logica.estadoAtual(), SwingConstants.CENTER);
        rotuloEstado.setFont(new Font("Arial", Font.BOLD, 20));
        add(rotuloEstado, BorderLayout.NORTH);

        JButton botaoAvancar = new JButton("Avançar");
        botaoAvancar.addActionListener(e -> {
            logica.avancar();
            atualizarTela();
        });
        add(botaoAvancar, BorderLayout.SOUTH);
    }

    private void atualizarTela() {
        rotuloEstado.setText(logica.estadoAtual());
        painelSemaforo.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaSemaforo tela = new TelaSemaforo();
            tela.setVisible(true);
        });
    }
}
