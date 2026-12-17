import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PredatorPreyGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private final transient World world;
    private final GridPanel gridPanel;
    private final JLabel stepLabel;
    private final JLabel countsLabel;

    public PredatorPreyGUI(final World world) {
        super("2D Predator-Prey Simulation - ECEg3101");
        this.world = world;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 8));
        topPanel.setBorder(new EmptyBorder(6, 10, 0, 10));

        stepLabel = new JLabel();
        stepLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        countsLabel = new JLabel();
        countsLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        topPanel.add(stepLabel);
        topPanel.add(countsLabel);
        add(topPanel, BorderLayout.NORTH);

        gridPanel = new GridPanel();
        add(gridPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));
        bottomPanel.setBorder(new EmptyBorder(0, 12, 10, 12));

        JLabel legend = new JLabel(
                "X (Red) = Doodlebug   |   o (Blue) = Ant   |   Blank = Empty");
        legend.setFont(new Font("SansSerif", Font.PLAIN, 12));
        bottomPanel.add(legend, BorderLayout.WEST);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton resetButton = new JButton("Reset");
        JButton nextStepButton = new JButton("Next Step");
        nextStepButton.setFont(new Font("SansSerif", Font.BOLD, 13));

        nextStepButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                world.step();
                refreshDisplay();
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                world.populateInitialCritters();
                refreshDisplay();
            }
        });

        buttons.add(resetButton);
        buttons.add(nextStepButton);
        bottomPanel.add(buttons, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshDisplay();
        pack();
        setMinimumSize(new Dimension(640, 720));
        setLocationRelativeTo(null);
    }

    private void refreshDisplay() {
        stepLabel.setText("Time Step: " + world.getTimeStep());
        countsLabel.setText("Doodlebugs (X): " + world.countDoodlebugs()
                + "   |   Ants (o): " + world.countAnts());
        gridPanel.repaint();
    }

    private class GridPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private static final int CELL_SIZE = 30;

        GridPanel() {
            setPreferredSize(new Dimension(
                    World.GRID_SIZE * CELL_SIZE,
                    World.GRID_SIZE * CELL_SIZE));
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g2 = (Graphics2D) graphics.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                double cellWidth = (double) getWidth() / World.GRID_SIZE;
                double cellHeight = (double) getHeight() / World.GRID_SIZE;

                for (int row = 0; row < World.GRID_SIZE; row++) {
                    for (int col = 0; col < World.GRID_SIZE; col++) {
                        int x = (int) Math.round(col * cellWidth);
                        int y = (int) Math.round(row * cellHeight);
                        int width = (int) Math.round((col + 1) * cellWidth) - x;
                        int height = (int) Math.round((row + 1) * cellHeight) - y;

                        Organism organism = world.getAt(row, col);
                        if (organism instanceof Doodlebug) {
                            g2.setColor(new Color(255, 235, 238));
                            g2.fillRect(x, y, width, height);
                            drawOrganism(g2, organism, x, y, width, height);
                        } else if (organism instanceof Ant) {
                            g2.setColor(new Color(227, 242, 253));
                            g2.fillRect(x, y, width, height);
                            drawOrganism(g2, organism, x, y, width, height);
                        }

                        g2.setColor(new Color(205, 210, 215));
                        g2.drawRect(x, y, width, height);
                    }
                }
            } finally {
                g2.dispose();
            }
        }

        private void drawOrganism(Graphics2D g2, Organism organism,
                int x, int y, int width, int height) {
            int fontSize = Math.max(12, Math.min(width, height) - 8);
            g2.setColor(organism.getDisplayColor());
            g2.setFont(new Font("Monospaced", Font.BOLD, fontSize));

            String symbol = organism.getSymbol();
            FontMetrics metrics = g2.getFontMetrics();
            int textX = x + (width - metrics.stringWidth(symbol)) / 2;
            int textY = y + ((height - metrics.getHeight()) / 2)
                    + metrics.getAscent();
            g2.drawString(symbol, textX, textY);
        }
    }
}
