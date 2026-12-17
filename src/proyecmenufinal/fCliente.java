/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package proyecmenufinal;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * FORMULARIO 1 (Maestro): Clientes.
 * Guarda, lista, edita y elimina clientes en el archivo clientes.txt
 * Cada línea del archivo es: cedula;nombre;telefono;correo
 *
 * @author ENV
 */
public class fCliente extends javax.swing.JInternalFrame {

    // El "modelo" son las filas que se ven en la tabla
    DefaultTableModel modelo;

    /**
     * Creates new form fCliente
     */
    public fCliente() {
        initComponents();
        modelo = (DefaultTableModel) tblClientes.getModel();
        cargarArchivo();
    }

    // Lee clientes.txt y pone cada cliente como una fila en la tabla
    void cargarArchivo() {
        try {
            BufferedReader lector = new BufferedReader(new FileReader("clientes.txt"));
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");
                modelo.addRow(datos);
            }
            lector.close();
        } catch (Exception e) {
            // Si el archivo todavía no existe, la tabla queda vacía
        }
    }

    // Escribe todas las filas de la tabla en clientes.txt
    void guardarArchivo() {
        try {
            PrintWriter escritor = new PrintWriter(new FileWriter("clientes.txt"));
            for (int i = 0; i < modelo.getRowCount(); i++) {
                escritor.println(modelo.getValueAt(i, 0) + ";"
                        + modelo.getValueAt(i, 1) + ";"
                        + modelo.getValueAt(i, 2) + ";"
                        + modelo.getValueAt(i, 3));
            }
            escritor.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el archivo clientes.txt");
        }
    }

    // Revisa que los datos estén bien escritos. Devuelve true si todo está correcto
    boolean validar() {
        String cedula = txtCedula.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (cedula.isEmpty() || nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (cedula.length() != 10 || !cedula.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(this, "La cédula debe tener 10 números.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(this, "El nombre solo puede tener letras.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        // Ni muy corto ni muy largo
        if (nombre.length() < 3 || nombre.length() > 50) {
            JOptionPane.showMessageDialog(this, "El nombre debe tener entre 3 y 50 letras.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (telefono.length() != 10 || !telefono.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(this, "El teléfono debe tener 10 números.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        // Debe haber un nombre antes de la @ y terminar en gmail.com o hotmail.com
        if (!correo.toLowerCase().matches("[a-z0-9._-]+@(gmail|hotmail)\\.com")) {
            JOptionPane.showMessageDialog(this, "El correo debe ser de Gmail o Hotmail (ejemplo: ana@gmail.com).", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // BÚSQUEDA SECUENCIAL: revisa fila por fila.
    // Devuelve el número de la fila, o -1 si la cédula no existe
    int buscar(String cedula) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (modelo.getValueAt(i, 0).toString().equals(cedula)) {
                return i;
            }
        }
        return -1;
    }

    // ORDENAMIENTO BURBUJA: compara dos filas vecinas y,
    // si están al revés (de la Z a la A), las intercambia
    void ordenarPorNombre() {
        int n = modelo.getRowCount();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                String nombre1 = modelo.getValueAt(j, 1).toString();
                String nombre2 = modelo.getValueAt(j + 1, 1).toString();
                if (nombre1.compareToIgnoreCase(nombre2) > 0) {
                    modelo.moveRow(j + 1, j + 1, j);
                }
            }
        }
    }

    // Borra lo escrito en las cajas de texto
    void limpiar() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        tblClientes.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCedula = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnOrdenar = new javax.swing.JButton();
        lblAyuda = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Clientes");
        setPreferredSize(new java.awt.Dimension(790, 560));
        getContentPane().setLayout(null);

        lblCedula.setText("Cédula:");
        getContentPane().add(lblCedula);
        lblCedula.setBounds(20, 20, 80, 25);
        getContentPane().add(txtCedula);
        txtCedula.setBounds(110, 20, 220, 25);

        lblNombre.setText("Nombre:");
        getContentPane().add(lblNombre);
        lblNombre.setBounds(20, 55, 80, 25);
        getContentPane().add(txtNombre);
        txtNombre.setBounds(110, 55, 220, 25);

        lblTelefono.setText("Teléfono:");
        getContentPane().add(lblTelefono);
        lblTelefono.setBounds(20, 90, 80, 25);
        getContentPane().add(txtTelefono);
        txtTelefono.setBounds(110, 90, 220, 25);

        lblCorreo.setText("Correo:");
        getContentPane().add(lblCorreo);
        lblCorreo.setBounds(20, 125, 80, 25);
        getContentPane().add(txtCorreo);
        txtCorreo.setBounds(110, 125, 220, 25);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(20, 165, 110, 30);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEditar);
        btnEditar.setBounds(140, 165, 110, 30);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(260, 165, 110, 30);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(380, 165, 110, 30);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar);
        btnBuscar.setBounds(500, 165, 110, 30);

        btnOrdenar.setText("Ordenar A-Z");
        btnOrdenar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdenarActionPerformed(evt);
            }
        });
        getContentPane().add(btnOrdenar);
        btnOrdenar.setBounds(620, 165, 140, 30);

        lblAyuda.setText("Haga clic en un cliente de la tabla para editarlo o eliminarlo.");
        getContentPane().add(lblAyuda);
        lblAyuda.setBounds(20, 205, 500, 20);

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cédula", "Nombre", "Teléfono", "Correo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 230, 740, 280);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // GUARDAR: agrega un cliente nuevo
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!validar()) {
            return;
        }
        String cedula = txtCedula.getText().trim();

        // No se permite repetir la misma cédula
        if (buscar(cedula) != -1) {
            JOptionPane.showMessageDialog(this, "Ya existe un cliente con esa cédula.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] fila = {cedula, txtNombre.getText().trim(), txtTelefono.getText().trim(), txtCorreo.getText().trim()};
        modelo.addRow(fila);
        guardarArchivo();
        JOptionPane.showMessageDialog(this, "Cliente guardado correctamente.");
        limpiar();
    }//GEN-LAST:event_btnGuardarActionPerformed

    // EDITAR: cambia los datos del cliente seleccionado en la tabla
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int fila = tblClientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Primero seleccione un cliente en la tabla.");
            return;
        }
        if (!validar()) {
            return;
        }
        modelo.setValueAt(txtCedula.getText().trim(), fila, 0);
        modelo.setValueAt(txtNombre.getText().trim(), fila, 1);
        modelo.setValueAt(txtTelefono.getText().trim(), fila, 2);
        modelo.setValueAt(txtCorreo.getText().trim(), fila, 3);
        guardarArchivo();
        JOptionPane.showMessageDialog(this, "Cliente editado correctamente.");
        limpiar();
    }//GEN-LAST:event_btnEditarActionPerformed

    // ELIMINAR: borra el cliente seleccionado en la tabla
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblClientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Primero seleccione un cliente en la tabla.");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este cliente?");
        if (respuesta == JOptionPane.YES_OPTION) {
            modelo.removeRow(fila);
            guardarArchivo();
            JOptionPane.showMessageDialog(this, "Cliente eliminado.");
            limpiar();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    // LIMPIAR: deja las cajas de texto vacías
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    // BUSCAR: busca por cédula y muestra el cliente encontrado
    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        int fila = buscar(txtCedula.getText().trim());
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "No existe un cliente con esa cédula.");
            return;
        }
        tblClientes.setRowSelectionInterval(fila, fila);
        txtNombre.setText(modelo.getValueAt(fila, 1).toString());
        txtTelefono.setText(modelo.getValueAt(fila, 2).toString());
        txtCorreo.setText(modelo.getValueAt(fila, 3).toString());
    }//GEN-LAST:event_btnBuscarActionPerformed

    // ORDENAR: de la A a la Z por el nombre
    private void btnOrdenarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenarActionPerformed
        ordenarPorNombre();
        guardarArchivo();
        limpiar();
    }//GEN-LAST:event_btnOrdenarActionPerformed

    // Al hacer clic en una fila, sus datos pasan a las cajas de texto
    private void tblClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMouseClicked
        int fila = tblClientes.getSelectedRow();
        if (fila == -1) {
            return;
        }
        txtCedula.setText(modelo.getValueAt(fila, 0).toString());
        txtNombre.setText(modelo.getValueAt(fila, 1).toString());
        txtTelefono.setText(modelo.getValueAt(fila, 2).toString());
        txtCorreo.setText(modelo.getValueAt(fila, 3).toString());
    }//GEN-LAST:event_tblClientesMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnOrdenar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAyuda;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
