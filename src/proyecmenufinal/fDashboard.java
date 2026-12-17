package proyecmenufinal;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * PANTALLA EXTRA (menú Dashboard): resumen general.
 * Muestra un resumen de la tienda leyendo los archivos
 * de los otros formularios.
 *
 * @author ENV
 */
public class fDashboard extends javax.swing.JInternalFrame {

    // El "modelo" son las filas que se ven en la tabla
    DefaultTableModel modelo;
    DefaultTableModel modeloTallas; // las filas de la segunda tabla

    // VECTOR con las tallas
    String[] tallas = {"S", "M", "L", "XL"};

    public fDashboard() {
        initComponents();
        modelo = (DefaultTableModel) tblResumen.getModel();
        modeloTallas = (DefaultTableModel) tblTallas.getModel();
        tblTallas.getColumnModel().getColumn(6).setPreferredWidth(200); // columna del gráfico más ancha
        mostrarResumen();
    }

    // Cuenta cuántas líneas tiene un archivo (cada línea es un registro)
    int contarLineas(String archivo) {
        int cantidad = 0;
        try {
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    cantidad++;
                }
            }
            lector.close();
        } catch (Exception e) {
            // Si el archivo no existe, la cantidad queda en 0
        }
        return cantidad;
    }

    // Suma el total (columna 6) de todas las ventas
    double sumarVentas() {
        double suma = 0;
        try {
            BufferedReader lector = new BufferedReader(new FileReader("ventas.txt"));
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length == 6) {
                    suma = suma + Double.parseDouble(datos[5]);
                }
            }
            lector.close();
        } catch (Exception e) {
            // Si todavía no hay ventas, la suma queda en 0
        }
        return Math.round(suma * 100) / 100.0;
    }

    // MATRIZ: lee existencias.csv (4 prendas x 4 tallas)
    int[][] leerExistencias() {
        int[][] matriz = new int[4][4];
        try {
            BufferedReader lector = new BufferedReader(new FileReader("existencias.csv"));
            lector.readLine(); // la primera línea son los títulos
            for (int i = 0; i < 4; i++) {
                String[] datos = lector.readLine().split(",");
                for (int j = 0; j < 4; j++) {
                    matriz[i][j] = Integer.parseInt(datos[j + 1]);
                }
            }
            lector.close();
        } catch (Exception e) {
            // Si el archivo no existe, la matriz queda en ceros
        }
        return matriz;
    }

    // BÚSQUEDA DEL MAYOR: revisa productos.txt y se queda con el más caro
    String buscarProductoMasCaro() {
        String nombre = "Ninguno";
        double mayorPrecio = 0;
        try {
            BufferedReader lector = new BufferedReader(new FileReader("productos.txt"));
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");
                double precio = Double.parseDouble(datos[3]);
                if (precio > mayorPrecio) {
                    mayorPrecio = precio;
                    nombre = datos[1] + " ($" + precio + ")";
                }
            }
            lector.close();
        } catch (Exception e) {
            // Si no hay productos, queda "Ninguno"
        }
        return nombre;
    }

    // Escribe el resumen en el archivo resumen.txt
    void guardarResumen() {
        try {
            PrintWriter escritor = new PrintWriter(new FileWriter("resumen.txt"));
            for (int i = 0; i < modelo.getRowCount(); i++) {
                escritor.println(modelo.getValueAt(i, 0) + ": " + modelo.getValueAt(i, 1));
            }
            escritor.close();
            JOptionPane.showMessageDialog(this, "Resumen guardado en resumen.txt");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el archivo resumen.txt");
        }
    }

    // Llena las dos tablas con el resumen de la tienda
    void mostrarResumen() {
        int[][] matriz = leerExistencias();

        // Recorrer la matriz por columnas: total de cada talla
        int[] totalTalla = new int[4];
        int totalBodega = 0;
        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 4; i++) {
                totalTalla[j] = totalTalla[j] + matriz[i][j];
            }
            totalBodega = totalBodega + totalTalla[j];
        }

        // BÚSQUEDA DEL MAYOR: la talla con más prendas
        int mayor = 0;
        for (int j = 1; j < 4; j++) {
            if (totalTalla[j] > totalTalla[mayor]) {
                mayor = j;
            }
        }

        modelo.setRowCount(0);
        modelo.addRow(new Object[]{"Clientes registrados", contarLineas("clientes.txt")});
        modelo.addRow(new Object[]{"Productos registrados", contarLineas("productos.txt")});
        modelo.addRow(new Object[]{"Ventas realizadas", contarLineas("ventas.txt")});
        modelo.addRow(new Object[]{"Dinero vendido ($)", sumarVentas()});
        modelo.addRow(new Object[]{"Prendas en bodega", totalBodega});
        modelo.addRow(new Object[]{"Talla con más prendas", tallas[mayor] + " (" + totalTalla[mayor] + ")"});
        modelo.addRow(new Object[]{"Producto más caro", buscarProductoMasCaro()});

        // Segunda tabla: cuántas prendas de cada tipo hay en cada talla,
        // con su total y una barra (una raya por cada prenda)
        modeloTallas.setRowCount(0);
        for (int j = 0; j < 4; j++) {
            String barra = "";
            for (int k = 0; k < totalTalla[j]; k++) {
                barra = barra + "|";
            }
            modeloTallas.addRow(new Object[]{tallas[j], matriz[0][j], matriz[1][j], matriz[2][j], matriz[3][j], totalTalla[j], barra});
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        btnActualizar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        lblTallas = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTallas = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResumen = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Dashboard");
        setPreferredSize(new java.awt.Dimension(790, 560));
        getContentPane().setLayout(null);

        lblTitulo.setText("Resumen de la Microtienda de Ropa");
        getContentPane().add(lblTitulo);
        lblTitulo.setBounds(20, 20, 400, 25);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(20, 55, 120, 30);

        btnGuardar.setText("Guardar resumen");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(150, 55, 150, 30);

        tblResumen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Indicador", "Valor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblResumen);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 100, 500, 150);

        lblTallas.setText("Prendas por talla y tipo");
        getContentPane().add(lblTallas);
        lblTallas.setBounds(20, 265, 300, 25);

        tblTallas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Talla", "Camiseta", "Pantalón", "Vestido", "Chaqueta", "Total", "Gráfico"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblTallas);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 295, 740, 100);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ACTUALIZAR: vuelve a leer los archivos
    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        mostrarResumen();
    }//GEN-LAST:event_btnActualizarActionPerformed

    // GUARDAR RESUMEN: crea el archivo resumen.txt
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarResumen();
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTallas;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblResumen;
    private javax.swing.JTable tblTallas;
    // End of variables declaration//GEN-END:variables
}
