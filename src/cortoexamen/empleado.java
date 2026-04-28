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
public class empleado extends javax.swing.JFrame {
   Statement stmt; // ejecucion de sentencias sql
    String qry; // alamecenar la sentencia de texto
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    CreateConnection conexionPostgres = new CreateConnection();
   

    public empleado() throws SQLException {
        
            initComponents();
            con = conexionPostgres.getConnection();
    }




    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblDpi = new javax.swing.JLabel();
        lblPuesto = new javax.swing.JLabel();
        lblSalario = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblIdsucursal = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtDpi = new javax.swing.JTextField();
        txtPuesto = new javax.swing.JTextField();
        txtSalario = new javax.swing.JTextField();
        txtFecha = new javax.swing.JTextField();
        txtIds = new javax.swing.JTextField();
        ButtonInsertar = new javax.swing.JButton();
        ButtonActualizar = new javax.swing.JButton();
        ButtonEliminar = new javax.swing.JButton();
        ButtonConsultar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblId.setText("ID:");

        lblNombre.setText("Nombre: ");

        lblDpi.setText("DPI:");

        lblPuesto.setText("Puesto:");

        lblSalario.setText("Salario:");

        lblFecha.setText("Fecha:");

        lblIdsucursal.setText("IDS:");

        txtId.addActionListener(this::txtIdActionPerformed);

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
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ButtonInsertar)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonActualizar)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonConsultar))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lblDpi, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblPuesto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblSalario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtNombre)
                                .addComponent(txtDpi)
                                .addComponent(txtPuesto)
                                .addComponent(txtSalario)))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(32, 32, 32)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblIdsucursal)
                                    .addGap(34, 34, 34))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblFecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGap(5, 5, 5)))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtFecha)
                                .addComponent(txtIds)))))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDpi)
                    .addComponent(txtDpi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPuesto)
                    .addComponent(txtPuesto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSalario)
                    .addComponent(txtSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIdsucursal)
                    .addComponent(txtIds, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonInsertar)
                    .addComponent(ButtonActualizar)
                    .addComponent(ButtonEliminar)
                    .addComponent(ButtonConsultar))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void ButtonInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonInsertarActionPerformed
       try {    
    String nombre = txtNombre.getText();
    String dpi = txtDpi.getText();
    String puesto = txtPuesto.getText();
    String salario = txtSalario.getText();
    String fecha = txtFecha.getText();
    String ids = txtIds.getText();

    qry = "INSERT INTO empleado (nombre,dpi,puesto,salario,fecha_contratacion,id_sucursal) VALUES (?,?,?,?,?,?)";
    ps = con.prepareStatement(qry);

    ps.setString(1, nombre);
    ps.setString(2, dpi);
    ps.setString(3, puesto);
    ps.setDouble(4, Double.parseDouble(salario));
    ps.setString(5, fecha);
    ps.setInt(6, Integer.parseInt(ids));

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
    String dpi = txtDpi.getText();
    String puesto = txtPuesto.getText();
    String salario = txtSalario.getText();
    String fecha = txtFecha.getText();
    String ids = txtIds.getText();

    qry = "UPDATE empleado SET nombre=?, dpi=?, puesto=?, salario=?, fecha_contratacion=?, id_sucursal=? WHERE id_empleado=?";

    ps = con.prepareStatement(qry);
    ps.setString(1, nombre);
    ps.setString(2, dpi);
    ps.setString(3, puesto);
    ps.setDouble(4, Double.parseDouble(salario));
    ps.setString(5, fecha);
    ps.setInt(6, Integer.parseInt(ids));
    ps.setInt(7, id);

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
            qry = "DELETE from empleado where id_empleado = ?";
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

        qry = "SELECT * FROM empleado WHERE id_empleado = ?";
        ps = con.prepareStatement(qry);
        ps.setInt(1, Integer.parseInt(id));

        rs = ps.executeQuery();

        if (rs.next()) {
             txtNombre.setText(rs.getString(2));
             txtDpi.setText(rs.getString(3));
             txtPuesto.setText(rs.getString(4));
             txtSalario.setText(rs.getString(5));
             txtFecha.setText(rs.getString(6));
             txtIds.setText(rs.getString(7));

            if (rs.getInt("id_sucursal") == 1) {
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
                new empleado().setVisible(true);
            } catch (SQLException ex) {
                System.getLogger(empleado.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonActualizar;
    private javax.swing.JButton ButtonConsultar;
    private javax.swing.JButton ButtonEliminar;
    private javax.swing.JButton ButtonInsertar;
    private javax.swing.JLabel lblDpi;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdsucursal;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPuesto;
    private javax.swing.JLabel lblSalario;
    private javax.swing.JTextField txtDpi;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIds;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPuesto;
    private javax.swing.JTextField txtSalario;
    // End of variables declaration//GEN-END:variables
}
