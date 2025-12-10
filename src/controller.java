import javax.swing.*;

public class controller {
    private videoview view;
    private mapa mapaActual;

    public controller(videoview view) {
        this.view = view;
        this.mapaActual = null;
        setupListeners();
    }

    private void setupListeners() {
        view.getNuevo().addActionListener(e -> generarMapa());
        
        view.getGuardar().addActionListener(e -> {
            try {
                if (mapaActual == null) {
                    JOptionPane.showMessageDialog(view.getVentana(), 
                        "No hay mapa generado. Presiona 'Nuevo' primero.", 
                        "Sin mapa", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                videoview.writeMapa(mapaActual);
                JOptionPane.showMessageDialog(view.getVentana(), 
                    "Mapa guardado correctamente.", 
                    "Guardado", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view.getVentana(), 
                    "Error al guardar: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        view.getAbrir().addActionListener(e -> {
            try {
                mapa m = videoview.readMapa();
                mapaActual = m;
                mostrarMapa(m);
                JOptionPane.showMessageDialog(view.getVentana(), 
                    "Mapa cargado correctamente.", 
                    "Abierto", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view.getVentana(), 
                    "Error al abrir: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        view.getSalir().addActionListener(e -> view.getVentana().dispose());

        view.getMostrar().addActionListener(e -> {
            if (mapaActual == null) {
                JOptionPane.showMessageDialog(view.getVentana(), 
                    "No hay mapa generado. Presiona 'Nuevo' primero.", 
                    "Sin mapa", JOptionPane.WARNING_MESSAGE);
                return;
            }
            mapaActual.getMapa();
            JOptionPane.showMessageDialog(view.getVentana(), 
                "Salida de consola impresa en terminal (getMapa).", 
                "Consola", JOptionPane.INFORMATION_MESSAGE);
        });

        view.getSobre().addActionListener(e -> {
            if (mapaActual == null) {
                JOptionPane.showMessageDialog(view.getVentana(),
                    "No hay un tablero generado. Presiona 'Nuevo' primero.",
                    "Sin tablero",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append("Equipo 1: ").append(mapaActual.getEquipo1()).append("\n\n");
            sb.append("Equipo 2: ").append(mapaActual.getEquipo2()).append("\n\n");
            sb.append(VideoJuego3.BuscarSoldadoVida(mapaActual, 1)).append("\n\n");
            sb.append(VideoJuego3.BuscarSoldadoVida(mapaActual, 2)).append("\n\n");
            sb.append(VideoJuego3.PromediodeVida(mapaActual,1)).append("\n\n");
            sb.append(VideoJuego3.PromediodeVida(mapaActual,2)).append("\n\n");
            sb.append(VideoJuego3.MostrardatosEquipo(mapaActual,1)).append("\n");
            sb.append(VideoJuego3.MostrardatosEquipo(mapaActual,2)).append("\n");
            sb.append(VideoJuego3.RankingDeSoldadosDeEquipo(mapaActual,1)).append("\n");
            sb.append(VideoJuego3.RankingDeSoldadosDeEquipo(mapaActual,2)).append("\n");

            JTextArea infoAreaDialog = new JTextArea(sb.toString());
            infoAreaDialog.setEditable(false);
            infoAreaDialog.setLineWrap(true);
            infoAreaDialog.setWrapStyleWord(true);
            infoAreaDialog.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
            JScrollPane infoScrollDialog = new JScrollPane(infoAreaDialog);
            infoScrollDialog.setPreferredSize(new java.awt.Dimension(600, 400));

            JOptionPane.showMessageDialog(view.getVentana(), infoScrollDialog, 
                "Datos del tablero", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private void generarMapa() {
        mapa m = new mapa();
        m.getMapa();
        mapaActual = m;
        mostrarMapa(m);
    }

    private void mostrarMapa(mapa m) {
        view.limpiarCentro();
        view.mostrarTablero(m);
        view.actualizarInfo(m);
    }
}