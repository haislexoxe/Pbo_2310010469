/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_2310010469;
/*import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;*/
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JRDesignViewer;
import net.sf.jasperreports.view.JasperViewer;

/*
 * @author Twizz
 */
public class penghulu {
    private String database ="pbo_2310010469";
    private String username ="root";
    private String password = "";
    private String url="jdbc:mysql://localhost/"+database;
    private Connection koneksidb;
    public String var_id, var_nama, var_alamat, var_telp = null;
    public boolean validasi = false;
    
    public penghulu(){
        try{
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksidb = DriverManager.getConnection(url,username,password);
            System.out.println("berhasil koneksi");
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "terjadi error : \n"+e.getMessage());
            
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah=koneksidb.createStatement();
            ResultSet ds=perintah.executeQuery(sql);
            ResultSetMetaData data=ds.getMetaData();
            int kolom=data.getColumnCount();
            DefaultTableModel model=new DefaultTableModel();
            
            //for (int i = 1 ; i < kolom; i++){
                //model.addColumn(data.getColumnName(i));
            //}
            
            model.addColumn("ID Penghulu");
            model.addColumn("Nama Penghulu");
            model.addColumn("Alamat");
            model.addColumn("No Telp");
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            
            while (ds.next()){
                Object[] baris=new Object[kolom];
                for (int j = 1; j <= kolom; j++){
                    baris[j-1]=ds.getObject(j);
                    
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
            
        } catch (Exception e) {
            
            
        }
    }
    
    public void SimpanAnggotaSTS(String id, String nama, String alamat, String telp){
        try{
            String sql="insert into penghulu (id_penghulu, nama, alamat, telp)"
                    +"value('"+id+"','"+nama+"','"+alamat+"','"+telp+"')";
            
            Statement perintah = koneksidb.createStatement();
            perintah.execute(sql);
            JOptionPane.showMessageDialog(null, "berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            
            this.validasi = false;
                this.var_id = null;
                this.var_nama = null;
                this.var_alamat = null;
                this.var_telp = null;
        }
    }
    
    public void SimpanAnggotaPST(String id, String nama, String alamat, String telp){
    try{
        // Urutan kolom: id_penghulu (1), nama (2), alamat (3), telp (4)
        String sql="insert into penghulu (id_penghulu, nama, alamat, telp) value(?,?,?,?)";
        String checkprimary ="select * from penghulu where id_penghulu = '"+id+"'";
        Statement checkdata = koneksidb.createStatement();
        ResultSet data = checkdata.executeQuery(checkprimary);
        
        if (data.next()){
            String isi = 
                    "\nNama :"+data.getString("nama")+
                    "\nAlamat :"+data.getString("alamat")+
                    "\nTelp :"+data.getString("telp");
            JOptionPane.showMessageDialog(null, "id_penghulu sudah terdaftar"+isi);
            
            this.validasi = true;
            this.var_nama = data.getString("nama");
            this.var_alamat = data.getString("alamat");
            this.var_telp = data.getString("telp");
        }
        else {
            PreparedStatement perintah = koneksidb.prepareStatement(sql);
            perintah.setString(1, id);     // id_penghulu
            perintah.setString(2, nama);   // nama
            perintah.setString(3, alamat); // alamat
            perintah.setString(4, telp);   // telp
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "berhasil disimpan");      
        }
    } catch (Exception e) {
        System.err.print(e.getMessage());
    }
}
    
    
    public void ubahAnggotaSTS(String id, String nama, String alamat, String telp){
    try {
        // Perbaikan: Tambahkan tanda '=' dan koma pemisah antar kolom
        String sqlUbah = "update penghulu SET nama = '"+nama+
                "', alamat = '" +alamat+
                "', telp = '" +telp+
                "' WHERE id_penghulu='"+id+"'";
               
        Statement ubah = koneksidb.createStatement();
        ubah.execute(sqlUbah);
       
        JOptionPane.showMessageDialog(null, "data berhasil diubah");
    } catch (Exception e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
     
    public void ubahAnggotaPRT(String id, String nama, String alamat, String telp){
        try {
            String sqlUbah = "UPDATE penghulu SET nama=?, alamat=?, telp=? WHERE id_penghulu=?";
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, nama);
            ubah.setString(2, alamat);
            ubah.setString(3, telp);
            ubah.setString(4, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }
    
    public void hapusAnggotaSTS(String id){
        try {
            String sqlhapus = "DELETE FROM penghulu WHERE id_penghulu ='" +id+ "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlhapus);
               
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }   
    }
    
    public void hapusAnggotaPRT(String id){
    try {
        String sqlhapus = "DELETE FROM penghulu WHERE id_penghulu=?";
        PreparedStatement hapus = koneksidb.prepareStatement(sqlhapus);
        hapus.setString(1, id); // Mengisi tanda tanya (?) dengan ID
        hapus.executeUpdate();
           
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
    } catch (Exception e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }   
}

 public void cetaklaporan(String filelaporan, String SQL){
       try {
          File laporan = new File(filelaporan);
          JasperDesign designlaporan = JRXmlLoader.load(laporan);
          JRDesignQuery querylaporan = new JRDesignQuery();
          querylaporan.setText(SQL);
          designlaporan.setQuery(querylaporan);
          JasperReport objeklaporan = JasperCompileManager.compileReport(designlaporan);
          JasperPrint obJasperPrint = JasperFillManager.fillReport(objeklaporan, null, this.koneksidb);
          JasperViewer.viewReport(obJasperPrint, false);
       } catch (Exception e) {
       }
   }
    
}
