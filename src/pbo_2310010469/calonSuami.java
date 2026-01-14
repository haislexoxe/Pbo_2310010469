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
public class calonSuami {
    private String database ="pbo_2310010469";
    private String username ="root";
    private String password = "";
    private String url="jdbc:mysql://localhost/"+database;
    private Connection koneksidb;
    public String var_nama, var_lahir, var_kerja, var_alamat, var_telp = null;
    public boolean validasi = false;
    
    public calonSuami(){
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
            
            model.addColumn("ID Calon Suami");
            model.addColumn("Nama");
            model.addColumn("Tgl Lahir");
            model.addColumn("Pekerjaan");
            model.addColumn("Alamat");
            model.addColumn("Telp");
            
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
    
    public void SimpanAnggotaSTS(String id, String nm, String lahir, String kerja, String alamat, String telp){
        try{
            String sql="insert into calon_suami (id_calonsuami, nama, tgl_lahir, pekerjaan, alamat, telp)"
                    +"value('"+id+"','"+nm+"','"+lahir+"','"+kerja+"','"+alamat+"','"+telp+"')";
            
            Statement perintah = koneksidb.createStatement();
            perintah.execute(sql);
            JOptionPane.showMessageDialog(null, "berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            
            this.validasi = false;
                this.var_nama = null;
                this.var_lahir = null;
                this.var_kerja = null;
                this.var_alamat = null;
                this.var_telp = null;
        }
    }
    
    public void SimpanAnggotaPST(String id, String nm, String lahir, String kerja, String alamat, String telp){
        try{
            String sql="insert into calon_suami (id_calonsuami, nama, tgl_lahir, pekerjaan, alamat, telp) value(?,?,?,?,?,?)";
            String checkprimary ="select * from calon_suami where id_calonsuami = '"+id+"'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkprimary);
            if (data.next()){
                
                String isi = 
                        "\nNama :"+data.getString("nama")+
                        "\nTgl_lahir :"+data.getString("tgl_lahir")+
                        "\nPekerjaan :"+data.getString("pekerjaan")+
                        "\nAlamat :"+data.getString("alamat")+
                        "\nTelpon :"+data.getString("telp");
                JOptionPane.showMessageDialog(null, "id_calonsuami sudah terdaftar"+isi);
                
                this.validasi = true;
                this.var_nama = data .getString("nama");
                this.var_lahir = data .getString("tgl_Lahir");
                this.var_kerja = data .getString("pekerjaan");
                this.var_alamat = data .getString("alamat");
                this.var_telp = data .getString("telp");
            }
            
            else {
                PreparedStatement perintah = koneksidb.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, nm);
                perintah.setString(3, lahir);
                perintah.setString(4, kerja);
                perintah.setString(5, alamat);
                perintah.setString(6, telp);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "berhasil disimpan");      
            }
           
        } catch (Exception e) {
            //JOptionPane.showMessageDialog(null, e.getMessage());
            System.err.print(e.getMessage());
        }
    }
    
    
    public void ubahAnggotaSTS(String id, String nm, String lahir, String kerja, String alamat, String telp) {
        try {
            String sqlUbah = "update calon_suami SET nama ='"+nm+
                    "', tgl_lahir'" +lahir+"',pekerjaan'" +kerja+"',alamat'" +alamat+"',telp'"+telp+"' WHERE id_calonsuami='"+id+"'";
                   
            Statement ubah = koneksidb.createStatement();
            ubah.execute(sqlUbah);
           
            JOptionPane.showMessageDialog(null, "data berhasil diubah:");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
     
    public void ubahAnggotaPRT(String id, String nm, String lahir, String kerja, String alamat, String telp) {
        try {
            String sqlUbah = "update calon_suami SET nama = ?, tgl_lahir =?, pekerjaan =?, alamat =?, telp =? WHERE id_calonsuami=?";
                   
            
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, nm);
            ubah.setString(2, lahir);
            ubah.setString(3, kerja);
            ubah.setString(4, alamat);
            ubah.setString(5, telp);
            ubah.setString(6, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah:");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusAnggotaSTS(String id){
        try {
            String sqlhapus = "DELETE FROM calon_suami WHERE id_calonsuami='" +id+ "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlhapus);
               
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }   
    }
    
    public void hapusAnggotaPRT(String id){
        try {
            String sqlhapus = "DELETE FROM calon_suami WHERE id_calonsuami=?";
            PreparedStatement hapus = koneksidb.prepareStatement(sqlhapus);
            hapus.execute(sqlhapus);
               
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        }catch (Exception e){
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
