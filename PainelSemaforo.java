import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class PainelSemaforo extends JPanel {

    private final LogicaSemaforo logica;

    private static final int DIAMETRO = 80;
    private static final int ESPACAMENTO = 30;

    public PainelSemaforo(LogicaSemaforo logica) {
        this.logica = logica;
        setBackground(new Color(30, 30, 30));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        String estado = logica.estadoAtual();

        int larguraPainel = getWidth();
        int x = (larguraPainel - DIAMETRO) / 2;
        int y = ESPACAMENTO;

        desenharCirculo(g2, x, y, "VERMELHO".equals(estado), Color.RED);
        y += DIAMETRO + ESPACAMENTO;
        desenharCirculo(g2, x, y, "AMARELO".equals(estado), Color.YELLOW);
        y += DIAMETRO + ESPACAMENTO;
        desenharCirculo(g2, x, y, "VERDE".equals(estado), Color.GREEN);
    }

    private void desenharCirculo(Graphics2D g2, int x, int y, boolean aceso, Color corAcesa) {
        g2.setColor(aceso ? corAcesa : Color.GRAY);
        g2.fillOval(x, y, DIAMETRO, DIAMETRO);
        g2.setColor(Color.BLACK);
        g2.drawOval(x, y, DIAMETRO, DIAMETRO);
    }
}
