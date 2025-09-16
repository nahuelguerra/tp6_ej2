package detodo.vista;

import detodo.modelo.GestionProductos;
import detodo.modelo.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;

public class ConsultaRubroInternalFrame extends JInternalFrame {
    private JComboBox<String> comboRubro;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public ConsultaRubroInternalFrame() {
        super("Consulta por Rubro", true, true, true, true);
        initComponents();
        cargarTodosLosProductos();
    }

    private void initComponents() {
        setSize(700, 500);
        setLayout(new BorderLayout());

        // Panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel("Listado por Rubro", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelSuperior.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.add(new JLabel("Rubro:"));

        comboRubro = new JComboBox<>(new String[]{"Todos", "Perfumería", "Comestible", "Limpieza"});

        // Usar ItemStateChanged como sugiere el PDF
        comboRubro.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    filtrarPorRubro();
                }
            }
        });

        panelFiltro.add(comboRubro);
        panelSuperior.add(panelFiltro, BorderLayout.CENTER);

        add(panelSuperior, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {"Código", "Descripción", "Precio", "Categoría", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        add(scrollPane, BorderLayout.CENTER);

        // Cargar todos los productos inicialmente
        cargarTodosLosProductos();
    }

    private void filtrarPorRubro() {
        String rubroSeleccionado = (String) comboRubro.getSelectedItem();
        modeloTabla.setRowCount(0); // Limpiar tabla

        List<Producto> productos;
        if ("Todos".equals(rubroSeleccionado)) {
            productos = GestionProductos.listarProductos();
        } else {
            productos = GestionProductos.buscarPorRubro(rubroSeleccionado);
        }

        for (Producto p : productos) {
            Object[] fila = {
                p.getCodigo(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getRubro(),
                p.getStock()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void cargarTodosLosProductos() {
        modeloTabla.setRowCount(0);
        List<Producto> productos = GestionProductos.listarProductos();
        for (Producto p : productos) {
            Object[] fila = {
                p.getCodigo(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getRubro(),
                p.getStock()
            };
            modeloTabla.addRow(fila);
        }
    }
}