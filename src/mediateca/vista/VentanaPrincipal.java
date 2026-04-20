package mediateca.vista;

import mediateca.controlador.MaterialDAO;
import mediateca.modelo.*;
import org.apache.log4j.Logger;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private static final Logger logger = Logger.getLogger(VentanaPrincipal.class);
    private final MaterialDAO dao = new MaterialDAO();
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VentanaPrincipal() {
        super("Sistema Mediateca");
        inicializarComponentes();
        cargarTabla();
        logger.info("Ventana principal iniciada.");
    }

    private void inicializarComponentes() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("  Sistema Mediateca", JLabel.LEFT);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(33, 97, 140));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(900, 50));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBotones.setBackground(new Color(214, 234, 248));

        JButton btnAgregar   = crearBoton("Agregar",   new Color(39, 174, 96));
        JButton btnModificar = crearBoton("Modificar",  new Color(41, 128, 185));
        JButton btnBorrar    = crearBoton("Borrar",    new Color(192, 57, 43));
        JButton btnBuscar    = crearBoton("Buscar",    new Color(142, 68, 173));
        JButton btnRefrescar = crearBoton("Listar",    new Color(22, 160, 133));
        JButton btnSalir     = crearBoton("Salir",     new Color(127, 140, 141));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnBorrar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnRefrescar);
        panelBotones.add(btnSalir);
        add(panelBotones, BorderLayout.SOUTH);

        String[] columnas = {"Código", "Tipo", "Título", "Unidades"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(25);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(174, 214, 241));
        tabla.getTableHeader().setForeground(Color.BLACK);
        tabla.setSelectionBackground(new Color(169, 204, 227));
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> abrirFormularioAgregar());
        btnModificar.addActionListener(e -> abrirFormularioModificar());
        btnBorrar.addActionListener(e -> borrarSeleccionado());
        btnBuscar.addActionListener(e -> abrirFormularioBuscar());
        btnRefrescar.addActionListener(e -> cargarTabla());
        btnSalir.addActionListener(e -> salir());
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Material> lista = dao.listarMateriales();
        for (Material m : lista) {
            modeloTabla.addRow(new Object[]{
                m.getCodigo(), m.getTipo(), m.getTitulo(), m.getUnidades()
            });
        }
        logger.info("Tabla actualizada: " + lista.size() + " registros.");
    }

    private void abrirFormularioAgregar() {
        FormularioAgregar form = new FormularioAgregar(this, dao);
        form.setVisible(true);
        cargarTabla();
    }

    private void abrirFormularioModificar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un material de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String codigo  = modeloTabla.getValueAt(fila, 0).toString();
        String titulo  = modeloTabla.getValueAt(fila, 2).toString();
        int unidades   = Integer.parseInt(modeloTabla.getValueAt(fila, 3).toString());

        JTextField txtTitulo   = new JTextField(titulo);
        JTextField txtUnidades = new JTextField(String.valueOf(unidades));

        Object[] campos = {"Nuevo Título:", txtTitulo, "Nuevas Unidades:", txtUnidades};
        int opcion = JOptionPane.showConfirmDialog(this, campos,
                "Modificar: " + codigo, JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String nuevoTitulo    = txtTitulo.getText().trim();
                int    nuevasUnidades = Integer.parseInt(txtUnidades.getText().trim());
                if (nuevoTitulo.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El título no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (dao.modificarMaterial(codigo, nuevoTitulo, nuevasUnidades)) {
                    JOptionPane.showMessageDialog(this, "Material modificado exitosamente.");
                    cargarTabla();
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo modificar.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Las unidades deben ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
                logger.error("Formato inválido en modificar.", ex);
            }
        }
    }

    private void borrarSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un material de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String codigo = modeloTabla.getValueAt(fila, 0).toString();
        String titulo = modeloTabla.getValueAt(fila, 2).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar: \"" + titulo + "\" (" + codigo + ")?",
                "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.borrarMaterial(codigo)) {
                JOptionPane.showMessageDialog(this, "Material eliminado correctamente.");
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void abrirFormularioBuscar() {
        String busqueda = JOptionPane.showInputDialog(this,
                "Ingresa el título a buscar:", "Buscar Material", JOptionPane.QUESTION_MESSAGE);
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            modeloTabla.setRowCount(0);
            List<Material> resultados = dao.buscarPorTitulo(busqueda.trim());
            for (Material m : resultados) {
                modeloTabla.addRow(new Object[]{
                    m.getCodigo(), m.getTipo(), m.getTitulo(), m.getUnidades()
                });
            }
            if (resultados.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron resultados para: \"" + busqueda + "\"");
            }
        }
    }

    private void salir() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Deseas salir del sistema?", "Salir", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            mediateca.db.ConexionDB.cerrarConexion();
            logger.info("Sistema cerrado.");
            System.exit(0);
        }
    }

    private JButton crearBoton(String texto, Color color) {
    JButton btn = new JButton(texto);
    btn.setBackground(color);
    btn.setForeground(Color.BLACK);
    btn.setFocusPainted(false);
    btn.setFont(new Font("Arial", Font.BOLD, 14));
    btn.setPreferredSize(new Dimension(130, 40));
    btn.setOpaque(true);
    btn.setBorderPainted(true);
    btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
    return btn;
}
}
