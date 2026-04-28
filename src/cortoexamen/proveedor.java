package cortoexamen;
import connection.CreateConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author paova
 */
public class proveedor extends javax.swing.JFrame {
   Statement stmt; // ejecucion de sentencias sql
    String qry; // alamecenar la sentencia de texto
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    CreateConnection conexionPostgres = new CreateConnection();
   

    public proveedor() throws SQLException {
        
            initComponents();
            con = conexionPostgres.getConnection();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        lblNomEmpresa = new javax.swing.JLabel();
        lblNit = new javax.swing.JLabel();
        lblContacto = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        lblProducto = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblIds = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtNit = new javax.swing.JTextField();
        txtContacto = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtProducto = new javax.swing.JTextField();
        txtFecha = new javax.swing.JTextField();
        txtIds = new javax.swing.JTextField();
        ButtonInsertar = new javax.swing.JButton();
        ButtonActualizar = new javax.swing.JButton();
        ButtonEliminar = new javax.swing.JButton();
        ButtonConsultar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblId.setText("ID:");

        lblNomEmpresa.setText("Nombre_Empresa:");

        lblNit.setText("NIT:");

        lblContacto.setText("Contacto:");

        lblTelefono.setText("Teléfono:");

        lblProducto.setText("Producto:");

        lblFecha.setText("Fecha_Contrato:");

        lblIds.setText("Ids:");

        txtNombre.addActionListener(this::txtNombreActionPerformed);

        ButtonInsertar.setText("Insertar");
        ButtonInsertar.addActionListener(this::ButtonInsertarActionPerformed);

        ButtonActualizar.setText("Actualizar");
        ButtonActualizar.addActionListener(this::ButtonActualizarActionPerformed);

        ButtonEliminar.setText("Eliminar");
        ButtonEliminar.addActionListener(this::ButtonEliminarActionPerformed);

        ButtonConsultar.setText("Consultar");
        ButtonConsultar.addActionListener(this::ButtonConsultarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ButtonInsertar)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonActualizar)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonConsultar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblIds, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(txtIds, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblNomEmpresa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblFecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(lblProducto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTelefono, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE)
                                .addComponent(lblContacto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(lblNit, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtContacto)
                            .addComponent(txtTelefono)
                            .addComponent(txtProducto, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(txtNit))))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNomEmpresa)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNit)
                    .addComponent(txtNit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblContacto)
                    .addComponent(txtContacto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProducto)
                    .addComponent(txtProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIds)
                    .addComponent(txtIds, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonInsertar)
                    .addComponent(ButtonActualizar)
                    .addComponent(ButtonEliminar)
                    .addComponent(ButtonConsultar))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void ButtonInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonInsertarActionPerformed
        try {
            String nombre = txtNombre.getText();
            String nit = txtNit.getText();
            String contacto = txtContacto.getText();
            String telefono = txtTelefono.getText();
            String producto = txtProducto.getText();
            String fecha = txtFecha.getText();
            String ids = txtIds.getText();

            qry = "INSERT INTO proveedor (nombre_empresa,nit,contacto,telefono,producto_principal,fecha_contrato,id_sucursal) VALUES (?,?,?,?,?,?,?)";
            ps = con.prepareStatement(qry);

            ps.setString(1, nombre);
            ps.setString(2, nit);
            ps.setString(3, contacto);
            ps.setString(4, telefono);
            ps.setString(5, producto);
            ps.setString(6, fecha);
            ps.setInt(7, Integer.parseInt(ids));

            int resultado = ps.executeUpdate();

            if (resultado == 1) {
                System.out.println("Ingresado exitosamente");
            } else {
                System.out.println("No fue ingresado exitosamente");
            }
        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

    }//GEN-LAST:event_ButtonInsertarActionPerformed

    private void ButtonActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonActualizarActionPerformed

        try {

            if (txtId.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Ingrese el ID");
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            String nit = txtNit.getText();
            String contacto = txtContacto.getText();
            String producto = txtProducto.getText();
            String telefono = txtTelefono.getText();
            String fecha = txtFecha.getText();
            String ids = txtIds.getText();

            qry = "UPDATE proveedor SET nombre_empresa=?, nit=?, contacto=?, telefono=?,producto_principal=?,fecha_contrato=?, id_sucursal=? WHERE id_proveedor=?";

            ps = con.prepareStatement(qry);
            ps.setString(1, nombre);
            ps.setString(2, nit);
            ps.setString(3, contacto);
            ps.setString(4, telefono);
            ps.setString(5, producto);
            ps.setString(6, fecha);
            ps.setInt(7, Integer.parseInt(ids));
            ps.setInt(8, id);

            int resultado = ps.executeUpdate();

            if (resultado == 1) {
                JOptionPane.showMessageDialog(null, "Registro actualizado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Registro no actualizado");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }//GEN-LAST:event_ButtonActualizarActionPerformed

    private void ButtonEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonEliminarActionPerformed

        try {
            String id = JOptionPane.showInputDialog("Registro a eliminar");
            qry = "DELETE from proveedor where id_proveedor = ?";
            ps = con.prepareStatement(qry);
            ps.setInt(1, Integer.parseInt(id));

            int resultado = ps.executeUpdate();

            if (resultado == 1) {
                lblId.setText("Registro Eliminado exitosamente");
            } else {
                lblId.setText("Registro no Eliminado");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser numérico");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }//GEN-LAST:event_ButtonEliminarActionPerformed

    private void ButtonConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonConsultarActionPerformed

        try {
            String id = JOptionPane.showInputDialog("Registro a consultar");

            qry = "SELECT * FROM proveedor WHERE id_proveedor = ?";
            ps = con.prepareStatement(qry);
            ps.setInt(1, Integer.parseInt(id));

            rs = ps.executeQuery();

            if (rs.next()) {
                txtNombre.setText(rs.getString(2));
                txtNit.setText(rs.getString(3));
                txtContacto.setText(rs.getString(4));
                txtProducto.setText(rs.getString(5));
                txtTelefono.setText(rs.getString(6));
                txtFecha.setText(rs.getString(7));
                txtIds.setText(rs.getString(8));

                if (rs.getInt("id_proveedor") == 1) {
                    txtId.setText("Alta");
                } else {
                    txtId.setText("Baja");
                }

            } else {
                JOptionPane.showMessageDialog(null, "Registro no encontrado");
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }//GEN-LAST:event_ButtonConsultarActionPerformed

    /**
     * @param args the command line arguments
     */
     public static void main(String args[]) {
          java.awt.EventQueue.invokeLater(() -> {
            try {
                new proveedor().setVisible(true);
            } catch (SQLException ex) {
                System.getLogger(proveedor.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonActualizar;
    private javax.swing.JButton ButtonConsultar;
    private javax.swing.JButton ButtonEliminar;
    private javax.swing.JButton ButtonInsertar;
    private javax.swing.JLabel lblContacto;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIds;
    private javax.swing.JLabel lblNit;
    private javax.swing.JLabel lblNomEmpresa;
    private javax.swing.JLabel lblProducto;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTextField txtContacto;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIds;
    private javax.swing.JTextField txtNit;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtProducto;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
