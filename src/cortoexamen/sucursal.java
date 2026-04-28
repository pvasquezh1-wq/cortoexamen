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
public class sucursal extends javax.swing.JFrame {
    Statement stmt; // ejecucion de sentencias sql
    String qry; // alamecenar la sentencia de texto
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    CreateConnection conexionPostgres = new CreateConnection();
   
    public sucursal() throws SQLException {
        
            initComponents();
            con = conexionPostgres.getConnection();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        lblCiudad = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtCiudad = new javax.swing.JTextField();
        buttonInsertar = new javax.swing.JButton();
        buttonActualizar = new javax.swing.JButton();
        buttonEliminar = new javax.swing.JButton();
        buttonConsultar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblId.setText("ID:");

        lblNombre.setText("Nombre:");

        lblDireccion.setText("Dirección:");

        lblTelefono.setText("Teléfono:");

        lblCiudad.setText("Ciudad:");

        buttonInsertar.setText("Insertar");
        buttonInsertar.addActionListener(this::buttonInsertarActionPerformed);

        buttonActualizar.setText("Actualizar");
        buttonActualizar.addActionListener(this::buttonActualizarActionPerformed);

        buttonEliminar.setText("Eliminar");
        buttonEliminar.addActionListener(this::buttonEliminarActionPerformed);

        buttonConsultar.setText("Consultar");
        buttonConsultar.addActionListener(this::buttonConsultarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblDireccion, javax.swing.GroupLayout.DEFAULT_SIZE, 63, Short.MAX_VALUE)
                                    .addComponent(lblTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtId)
                                    .addComponent(txtNombre)
                                    .addComponent(txtDireccion)
                                    .addComponent(txtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtCiudad, javax.swing.GroupLayout.DEFAULT_SIZE, 241, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(buttonInsertar)
                        .addGap(18, 18, 18)
                        .addComponent(buttonActualizar)
                        .addGap(18, 18, 18)
                        .addComponent(buttonEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(buttonConsultar)))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDireccion)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCiudad)
                    .addComponent(txtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonInsertar)
                    .addComponent(buttonActualizar)
                    .addComponent(buttonEliminar)
                    .addComponent(buttonConsultar))
                .addContainerGap(64, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttonInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonInsertarActionPerformed
        try{    
        
            // String id=txtId.getText();
            String nombre = txtNombre.getText();
            String direccion = txtDireccion.getText();
            String telefono = txtTelefono.getText();
            String ciudad = txtCiudad.getText();

            qry = "INSERT into sucursal (nombre,direccion,telefono,ciudad) values (?,?,?,?)";
            ps = con.prepareStatement(qry);
            // ps.setString(1, id);
            ps.setString(1, nombre);
            ps.setString(2, direccion);
            ps.setString(3, telefono);
            ps.setString(4, ciudad);

            int resultado = ps.executeUpdate();

            if (resultado == 1) {
                System.out.println("Igresado exitosamente");
            } else {
                System.out.println("No fue ingresado exitosamente");
            }
            } catch (SQLException ex) {
                System.out.println("Error: " + ex.getMessage());
            }                                                 
    }//GEN-LAST:event_buttonInsertarActionPerformed

    private void buttonActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonActualizarActionPerformed
        try{ 
            int id =Integer.parseInt(txtId.getText());
            String nombre=txtNombre.getText();
            String direccion=txtDireccion.getText();
            String telefono=txtTelefono.getText();
            String ciudad=txtCiudad.getText();
            
            qry = "UPDATE sucursal set nombre=?,direccion=?,telefono=?,ciudad=? where id_sucursal=?";
        
            ps=con.prepareStatement(qry);
            ps.setString(1,nombre);
            ps.setString(2,direccion);
            ps.setString(3,telefono);
            ps.setString(4,ciudad);
            ps.setInt(5,id);
            int resultado= ps.executeUpdate();
            System.out.println("Guardado correctamente");

            if(resultado==1){
                JOptionPane.showMessageDialog(null,"Registro Actulizado correctamente");
            }else{
                JOptionPane.showMessageDialog(null,"registro no insertado");
            }
            
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }        
              
    }//GEN-LAST:event_buttonActualizarActionPerformed

    private void buttonEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonEliminarActionPerformed
       
        try {
        String id = JOptionPane.showInputDialog("Registro a eliminar");
        qry = "delete from sucursal where id_sucursal = ?";
        ps = con.prepareStatement(qry);
        ps.setInt(1, Integer.parseInt(id));

        int resultado = ps.executeUpdate();

        if (resultado == 1) {
            lblId.setText("Registro Eliminado exitosamente");
        } else {
            lblId.setText("Registro no Eliminado");
        }
              } catch (SQLException ex){
              System.out.println(ex.getMessage());
                }
    }//GEN-LAST:event_buttonEliminarActionPerformed

    private void buttonConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonConsultarActionPerformed

        try {
    String id = JOptionPane.showInputDialog("Registro a consultar");

    qry = "SELECT * FROM sucursal WHERE id_sucursal = ?";
    ps = con.prepareStatement(qry);
    ps.setInt(1, Integer.parseInt(id));

    rs = ps.executeQuery();

    if (rs.next()) {
        txtNombre.setText(rs.getString(2));
        txtDireccion.setText(rs.getString(3));
        txtTelefono.setText(rs.getString(4));
        txtCiudad.setText(rs.getString(5));

       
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


    }//GEN-LAST:event_buttonConsultarActionPerformed
    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            try {
                new sucursal().setVisible(true);
            } catch (SQLException ex) {
                System.getLogger(sucursal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonActualizar;
    private javax.swing.JButton buttonConsultar;
    private javax.swing.JButton buttonEliminar;
    private javax.swing.JButton buttonInsertar;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTextField txtCiudad;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
