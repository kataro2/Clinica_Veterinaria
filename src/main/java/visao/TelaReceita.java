package visao;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.time.format.DateTimeFormatter;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import modelo.Animal;
import modelo.Consulta;
import modelo.Tutor;
import modelo.Veterinario;

/**
 * Tela de emissão de receita veterinária. O médico preenche a área de
 * prescrição e o documento é exibido no formato do modelo (Receita.pdf)
 * para impressão posterior.
 */
public class TelaReceita extends javax.swing.JFrame {

    /** Largura x altura aproximadas de uma folha A4 em pixels (96 dpi). */
    private static final int LARGURA_PAGINA = 794;
    private static final int ALTURA_PAGINA = 1123;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Consulta consulta;
    private JTextArea txtPrescricao;
    private PainelReceita painelReceita;

    public TelaReceita(Consulta consulta) {
        this.consulta = consulta;
        initComponents();
        IconeApp.aplicar(this);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Receita - Emissão e Impressão");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // Área de digitação da prescrição
        txtPrescricao = new JTextArea(8, 40);
        txtPrescricao.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        txtPrescricao.setLineWrap(true);
        txtPrescricao.setWrapStyleWord(true);
        txtPrescricao.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                atualizarPrevia();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                atualizarPrevia();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                atualizarPrevia();
            }
        });

        JScrollPane scrollPrescricao = new JScrollPane(txtPrescricao);
        scrollPrescricao.setPreferredSize(new Dimension(100, 170));
        scrollPrescricao.setBorder(javax.swing.BorderFactory.createTitledBorder(
                "Prescrição (medicamentos, dosagem e posologia)"));

        JPanel painelEntrada = new JPanel(new BorderLayout());
        painelEntrada.add(scrollPrescricao, BorderLayout.CENTER);

        // Pré-visualização da receita
        painelReceita = new PainelReceita(consulta);
        painelReceita.setPreferredSize(new Dimension(LARGURA_PAGINA, ALTURA_PAGINA));
        JScrollPane scrollPrevia = new JScrollPane(painelReceita);
        scrollPrevia.setBorder(javax.swing.BorderFactory.createTitledBorder("Pré-visualização"));

        JButton btnImprimir = new JButton("Imprimir");
        btnImprimir.addActionListener(evt -> imprimir());

        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(evt -> dispose());

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelBotoes.add(btnImprimir);
        painelBotoes.add(btnFechar);

        getContentPane().setLayout(new BorderLayout(6, 6));
        getContentPane().add(painelEntrada, BorderLayout.NORTH);
        getContentPane().add(scrollPrevia, BorderLayout.CENTER);
        getContentPane().add(painelBotoes, BorderLayout.SOUTH);

        setSize(900, 960);
        SwingUtilities.invokeLater(() -> txtPrescricao.requestFocusInWindow());
    }

    /** Sincroniza o texto digitado com a área de receituário da prévia. */
    private void atualizarPrevia() {
        painelReceita.setPrescricao(txtPrescricao.getText());
    }

    /** Envia a receita para a impressora, ajustando o conteúdo à área imprimível. */
    private void imprimir() {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(new Printable() {
            @Override
            public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
                if (pageIndex > 0) {
                    return Printable.NO_SUCH_PAGE;
                }
                Graphics2D g2 = (Graphics2D) graphics;
                double escala = Math.min(
                        pageFormat.getImageableWidth() / painelReceita.getWidth(),
                        pageFormat.getImageableHeight() / painelReceita.getHeight());
                g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
                g2.scale(escala, escala);
                painelReceita.printAll(g2);
                return Printable.PAGE_EXISTS;
            }
        });

        if (job.printDialog()) {
            try {
                job.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao imprimir: " + ex.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Componente que desenha a receita seguindo os campos e o layout do modelo
     * Receita.pdf, com a área de receituário preenchida com o texto digitado.
     */
    private static class PainelReceita extends JComponent {

        private static final int MARGEM = 60;

        private final Consulta consulta;
        private String prescricao = "";

        PainelReceita(Consulta consulta) {
            this.consulta = consulta;
            setBackground(Color.WHITE);
            setOpaque(true);
        }

        void setPrescricao(String prescricao) {
            this.prescricao = (prescricao != null) ? prescricao : "";
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int largura = getWidth();
            int linhaFim = largura - MARGEM;

            Animal animal = consulta.getAnimal();
            Veterinario veterinario = consulta.getVeterinario();
            Tutor tutor = (animal != null) ? animal.getTutor() : null;
            String data = (consulta.getData() != null) ? consulta.getData().format(FORMATO_DATA) : "";

            // Cabeçalho (letterhead)
            g2.setColor(Color.BLACK);
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
            centralizar(g2, "Animal Clínica Veterinária", largura, 70);

            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            centralizar(g2, "Dra. Claudia Derussi de Souza — Médica Veterinária — CRMV/PR 12798", largura, 96);

            g2.drawLine(MARGEM, 116, linhaFim, 116);

            // Campos do tutor/animal
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            FontMetrics fm = g2.getFontMetrics();
            int y = 150;
            int passo = fm.getHeight() + 6;
            int colMeio = MARGEM + (largura - 2 * MARGEM) / 2;

            campo(g2, "Tutor:", valor(tutor != null ? tutor.getNome() : null), MARGEM, y, colMeio);
            campo(g2, "Endereço:", valor(tutor != null ? tutor.getEndereco() : null), MARGEM, y + passo, linhaFim);

            campo(g2, "Animal:", valor(animal != null ? animal.getNome() : null), MARGEM, y + passo * 2, colMeio);
            campo(g2, "Raça:", valor(animal != null ? animal.getRaca() : null), colMeio, y + passo * 2, linhaFim);

            campo(g2, "Espécie:", valor(animal != null ? animal.getEspecie() : null), MARGEM, y + passo * 3, colMeio);
            campo(g2, "Idade:", (animal != null && animal.getIdade() > 0) ? String.valueOf(animal.getIdade()) : null,
                    colMeio, y + passo * 3, linhaFim);

            g2.drawString("Sexo:  ( ) Macho    ( ) Fêmea", MARGEM, y + passo * 4);
            campo(g2, "Data:", data, colMeio, y + passo * 4, linhaFim);

            // Área de receituário (preenchida pelo médico)
            int topoBox = y + passo * 4 + 34;
            int baseBox = ALTURA_PAGINA - 250;
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            g2.drawString("Receituário", MARGEM, topoBox - 8);
            g2.drawRect(MARGEM, topoBox, largura - 2 * MARGEM, baseBox - topoBox);

            // Texto da prescrição (com quebra de linha e recorte na área da caixa)
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            java.awt.Shape recorte = g2.getClip();
            g2.clipRect(MARGEM + 6, topoBox + 4, largura - 2 * MARGEM - 12, baseBox - topoBox - 8);
            desenharTextoQuebrado(g2, prescricao, MARGEM + 10, topoBox + 18, largura - 2 * MARGEM - 20);
            g2.setClip(recorte);

            // Assinatura
            int yAssinatura = baseBox + 60;
            g2.setColor(Color.BLACK);
            int centro = largura / 2;
            g2.drawLine(centro - 140, yAssinatura, centro + 140, yAssinatura);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            centralizar(g2, valor(veterinario != null ? veterinario.getNome() : null), largura, yAssinatura + 18);
            centralizar(g2, "Médico(a) Veterinário(a)", largura, yAssinatura + 34);

            // Rodapé de contato
            int yRodape = ALTURA_PAGINA - 90;
            g2.drawLine(MARGEM, yRodape - 16, linhaFim, yRodape - 16);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            centralizar(g2, "(46) 3262-3935 / (46) 98412-1515  |  claudiaderussi@gmail.com  |  @animaletmedvet",
                    largura, yRodape);
            centralizar(g2, "Av. Clevelândia 1226, Centro - 85690-035 - Palmas, Paraná", largura, yRodape + 18);
        }

        /** Desenha "rótulo: valor" a partir de x, limitando a largura até xMax. */
        private void campo(Graphics2D g2, String rotulo, String valor, int x, int y, int xMax) {
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            g2.drawString(rotulo, x, y);
            int deslocamento = g2.getFontMetrics().stringWidth(rotulo) + 6;
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            FontMetrics fm = g2.getFontMetrics();
            String texto = valor;
            int larguraDisponivel = xMax - (x + deslocamento) - 6;
            if (fm.stringWidth(texto) > larguraDisponivel) {
                texto = encurtar(texto, larguraDisponivel, fm);
            }
            g2.drawString(texto, x + deslocamento, y);
        }

        private String encurtar(String texto, int largura, FontMetrics fm) {
            String resultado = texto;
            while (resultado.length() > 1 && fm.stringWidth(resultado + "…") > largura) {
                resultado = resultado.substring(0, resultado.length() - 1);
            }
            return resultado + "…";
        }

        private void centralizar(Graphics2D g2, String texto, int largura, int y) {
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(texto, (largura - fm.stringWidth(texto)) / 2, y);
        }

        /** Desenha o texto com quebra de linha por palavra, respeitando os "\n". */
        private void desenharTextoQuebrado(Graphics2D g2, String texto, int x, int y, int larguraMax) {
            FontMetrics fm = g2.getFontMetrics();
            int alturaLinha = fm.getHeight();
            int linhaY = y;
            for (String paragrafo : texto.split("\n", -1)) {
                StringBuilder linha = new StringBuilder();
                for (String palavra : paragrafo.split(" ")) {
                    String teste = (linha.length() == 0) ? palavra : linha + " " + palavra;
                    if (fm.stringWidth(teste) > larguraMax && linha.length() > 0) {
                        g2.drawString(linha.toString(), x, linhaY);
                        linhaY += alturaLinha;
                        linha.setLength(0);
                        linha.append(palavra);
                    } else {
                        if (linha.length() > 0) {
                            linha.append(' ');
                        }
                        linha.append(palavra);
                    }
                }
                g2.drawString(linha.toString(), x, linhaY);
                linhaY += alturaLinha;
            }
        }

        private String valor(String texto) {
            return (texto == null || texto.isBlank()) ? "" : texto;
        }
    }
}
