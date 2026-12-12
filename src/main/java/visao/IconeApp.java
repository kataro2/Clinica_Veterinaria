package visao;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 * Aplica o logotipo da clínica (extraído da receita) como ícone das janelas.
 */
public final class IconeApp {

    private static final Image LOGO = carregar();

    private IconeApp() {
    }

    private static Image carregar() {
        URL url = IconeApp.class.getResource("/logo.png");
        return (url != null) ? new ImageIcon(url).getImage() : null;
    }

    /** Define o logotipo como ícone da janela informada. */
    public static void aplicar(JFrame janela) {
        if (LOGO != null) {
            janela.setIconImage(LOGO);
        }
    }
}
