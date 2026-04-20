package mediateca.vista;

import mediateca.controlador.MaterialDAO;
import mediateca.modelo.*;
import org.apache.log4j.Logger;

import javax.swing.*;
import java.awt.*;

public class FormularioAgregar extends JDialog {

    private static final Logger logger = Logger.getLogger(FormularioAgregar.class);
    private final MaterialDAO dao;

    private JComboBox<String> cmbTipo;
    private JTextField txtTitulo, txtUnidades;
    private JPanel panelExtra;

    private JTextField txtISBN, txtAutor, txtPaginas, txtAnio, txtEditorial;
    private JTextField txtPeriodicidad, txtFecha, txtEditorialR;
    private JTextField txtArtista, txtCanciones, txtDuracionCD, txtGeneroCD;
    private JTextField txtDirector, txtDuracionDVD, txtGeneroDVD;

    public FormularioAgregar(Frame parent, MaterialDAO dao) {
        super(parent, "Agregar Material", true);
        this.dao = dao;
        setSize(500, 520);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        inicializar();
    }

    private void inicializar() {
        JPanel panelSup = new JPanel(new GridLayout(3, 2, 8, 8));
        panelSup.setBorder(BorderFactory.createTitledBorder("Datos Generales"));
        panelSup.setBackground(new Color(236, 240, 241));

        panelSup.add(new JLabel("Tipo de Material:"));
        cmbTipo = new JComboBox<>(new String[]{"LIBRO", "REVISTA", "CDAUDIO", "DVD"});
        panelSup.add(cmbTipo);

        panelSup.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        panelSup.add(txtTitulo);

        panelSup.add(new JLabel("Unidades:"));
        txtUnidades = new JTextField("1");
        panelSup.add(txtUnidades);

        add(panelSup, BorderLayout.NORTH);

        panelExtra = new JPanel();
        panelExtra.setBorder(BorderFactory.createTitledBorder("Datos Específicos"));
        add(new JScrollPane(panelExtra), BorderLayout.CENTER);

        cmbTipo.addActionListener(e -> actualizarPanelExtra());
        actualizarPanelExtra();

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar  = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.setBackground(new Color(39, 174, 96));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 13));
        btnCancelar.setBackground(new Color(192, 57, 43));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 13));

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void actualizarPanelExtra() {
        panelExtra.removeAll();
        String tipo = cmbTipo.getSelectedItem().toString();

        switch (tipo) {
            case "LIBRO":
                panelExtra.setLayout(new GridLayout(5, 2, 8, 8));
                panelExtra.add(new JLabel("Editorial:")); txtEditorial = new JTextField(); panelExtra.add(txtEditorial);
                panelExtra.add(new JLabel("ISBN:"));      txtISBN = new JTextField();      panelExtra.add(txtISBN);
                panelExtra.add(new JLabel("Autor:"));     txtAutor = new JTextField();     panelExtra.add(txtAutor);
                panelExtra.add(new JLabel("Páginas:"));   txtPaginas = new JTextField();   panelExtra.add(txtPaginas);
                panelExtra.add(new JLabel("Año Pub.:"));  txtAnio = new JTextField();      panelExtra.add(txtAnio);
                break;
            case "REVISTA":
                panelExtra.setLayout(new GridLayout(3, 2, 8, 8));
                panelExtra.add(new JLabel("Editorial:"));          txtEditorialR = new JTextField();   panelExtra.add(txtEditorialR);
                panelExtra.add(new JLabel("Periodicidad:"));       txtPeriodicidad = new JTextField(); panelExtra.add(txtPeriodicidad);
                panelExtra.add(new JLabel("Fecha (YYYY-MM-DD):")); txtFecha = new JTextField();        panelExtra.add(txtFecha);
                break;
            case "CDAUDIO":
                panelExtra.setLayout(new GridLayout(4, 2, 8, 8));
                panelExtra.add(new JLabel("Artista:"));        txtArtista = new JTextField();    panelExtra.add(txtArtista);
                panelExtra.add(new JLabel("Num. Canciones:")); txtCanciones = new JTextField();  panelExtra.add(txtCanciones);
                panelExtra.add(new JLabel("Duración (min):")); txtDuracionCD = new JTextField(); panelExtra.add(txtDuracionCD);
                panelExtra.add(new JLabel("Género:"));         txtGeneroCD = new JTextField();   panelExtra.add(txtGeneroCD);
                break;
            case "DVD":
                panelExtra.setLayout(new GridLayout(3, 2, 8, 8));
                panelExtra.add(new JLabel("Director:"));       txtDirector = new JTextField();    panelExtra.add(txtDirector);
                panelExtra.add(new JLabel("Duración (min):")); txtDuracionDVD = new JTextField(); panelExtra.add(txtDuracionDVD);
                panelExtra.add(new JLabel("Género:"));         txtGeneroDVD = new JTextField();   panelExtra.add(txtGeneroDVD);
                break;
        }
        panelExtra.revalidate();
        panelExtra.repaint();
    }

    private void guardar() {
        if (txtTitulo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El título es obligatorio.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.warn("Intento de guardar sin título.");
            return;
        }
        int unidades;
        try {
            unidades = Integer.parseInt(txtUnidades.getText().trim());
            if (unidades <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Las unidades deben ser un número mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tipo   = cmbTipo.getSelectedItem().toString();
        String titulo = txtTitulo.getText().trim();
        String codigo = dao.generarCodigo(tipo);
        boolean ok    = false;

        try {
            switch (tipo) {
                case "LIBRO":
                    if (txtEditorial.getText().trim().isEmpty() || txtAutor.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Editorial y Autor son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    ok = dao.agregarLibro(new Libro(codigo, titulo, unidades,
                            txtEditorial.getText().trim(), txtISBN.getText().trim(),
                            txtAutor.getText().trim(),
                            Integer.parseInt(txtPaginas.getText().trim()),
                            Integer.parseInt(txtAnio.getText().trim())));
                    break;
                case "REVISTA":
                    ok = dao.agregarRevista(new Revista(codigo, titulo, unidades,
                            txtEditorialR.getText().trim(),
                            txtPeriodicidad.getText().trim(),
                            txtFecha.getText().trim()));
                    break;
                case "CDAUDIO":
                    ok = dao.agregarCDAudio(new CDAudio(codigo, titulo, unidades,
                            Integer.parseInt(txtDuracionCD.getText().trim()),
                            txtGeneroCD.getText().trim(),
                            txtArtista.getText().trim(),
                            Integer.parseInt(txtCanciones.getText().trim())));
                    break;
                case "DVD":
                    ok = dao.agregarDVD(new DVD(codigo, titulo, unidades,
                            Integer.parseInt(txtDuracionDVD.getText().trim()),
                            txtGeneroDVD.getText().trim(),
                            txtDirector.getText().trim()));
                    break;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Revisa que los campos numéricos sean válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.error("Error de formato numérico al agregar.", e);
            return;
        }

        if (ok) {
            JOptionPane.showMessageDialog(this, "Material guardado correctamente.\nCódigo: " + codigo);
            logger.info("Material guardado: " + codigo + " - " + titulo);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el material.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
