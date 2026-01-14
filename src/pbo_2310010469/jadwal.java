/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_2310010469;
/*import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Connection;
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
public class jadwal {
    private String database ="pbo_2310010469";
    private String username ="root";
    private String password = "";
    private String url="jdbc:mysql://localhost/"+database;
    private Connection koneksidb;
    public String var_idSuami, var_idIstri, var_tgl, var_tmp, var_idPenghulu = null;
    public boolean validasi = false;
    
    public jadwal(){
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
            
            model.addColumn("ID Jadwal");
            model.addColumn("ID Calon Suami");
            model.addColumn("ID Calon Istri");
            model.addColumn("Tgl Akad");
            model.addColumn("Tmp Akad");
            model.addColumn("ID Penghulu");
            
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
    
    public void SimpanAnggotaSTS(String id, String idSuami, String idIstri, String tgl, String tmp, String idPenghulu){
        try{
            String sql="insert into jadwal (id_jadwal, id_calonsuami, id_calonistri, tgl_akad, tmp_akad, id_penghulu)"
                    +"value('"+id+"','"+idSuami+"','"+idIstri+"','"+tgl+"','"+tmp+"','"+idPenghulu+"')";
            
            Statement perintah = koneksidb.createStatement();
            perintah.execute(sql);
            JOptionPane.showMessageDialog(null, "berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            
            this.validasi = false;
                this.var_idSuami = null;
                this.var_idIstri = null;
                this.var_tgl = null;
                this.var_tmp = null;
                this.var_idPenghulu = null;
        }
    }
    
    public void SimpanAnggotaPST(String id, String idSuami, String idIstri, String tgl, String tmp, String idPenghulu){
        try{
            String sql="insert into jadwal (id_jadwal, id_calonsuami, id_calonistri, tgl_akad, tmp_akad, id_penghulu) value(?,?,?,?,?,?)";
            String checkprimary ="select * from jadwal where id_jadwal = '"+id+"'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkprimary);
            if (data.next()){
                
                String isi = 
                        "\nCalonSuami :"+data.getString("id_calonsuami")+
                        "\nCalonIstri :"+data.getString("id_calonistri")+
                        "\nTgl_Akad :"+data.getString("tgl_akad")+
                        "\nTmp_Akad :"+data.getString("tmp_akad")+
                        "\nPenghulu :"+data.getString("id_penghulu");
                JOptionPane.showMessageDialog(null, "id_jadwal sudah terdaftar"+isi);
                
                this.validasi = true;
                this.var_idSuami = data .getString("id_calonsuami");
                this.var_idIstri = data .getString("id_calonistri");
                this.var_tgl = data .getString("tgl_akad");
                this.var_tmp = data .getString("tmp_akad");
                this.var_idPenghulu = data .getString("id_penghulu");
            }
            
            else {
                PreparedStatement perintah = koneksidb.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, idSuami);
                perintah.setString(3, idIstri);
                perintah.setString(4, tgl);
                perintah.setString(5, tmp);
                perintah.setString(6, idPenghulu);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "berhasil disimpan");      
            }
           
        } catch (Exception e) {
            //JOptionPane.showMessageDialog(null, e.getMessage());
            System.err.print(e.getMessage());
        }
    }
    
    
    public void ubahAnggotaSTS(String id, String idSuami, String idIstri, String tgl, String tmp, String idPenghulu) {
        try {
            String sqlUbah = "update jadwal SET "
                    + "id_calonsuami ='"+idSuami+ "', "
                    + "id_calonistri'" +idIstri+"', "
                    + "tgl_akad'" +tgl+"', "
                    + "tmp_akad'" +tmp+"', "
                    + "id_penghulu'"+idPenghulu+"' "
                    + "WHERE id_jadwal='"+id+"'";
                   
            Statement ubah = koneksidb.createStatement();
            ubah.execute(sqlUbah);
           
            JOptionPane.showMessageDialog(null, "data berhasil diubah:");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
     
    public void ubahAnggotaPRT(String id, String idSuami, String idIstri, String tgl, String tmp, String idPenghulu) {
        try {
            String sqlUbah = "update jadwal SET id_calonsuami = ?, id_calonistri =?, tgl_akad =?, tmp_akad =?, id_penghulu =? WHERE id_jadwal=?";
                   
            
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, idSuami);
            ubah.setString(2, idIstri);
            ubah.setString(3, tgl);
            ubah.setString(4, tmp);
            ubah.setString(5, idPenghulu);
            ubah.setString(6, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah:");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusAnggotaSTS(String id){
        try {
            String sqlhapus = "DELETE FROM jadwal WHERE id_jadwal='" +id+ "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlhapus);
               
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }   
    }
    
    public void hapusAnggotaPRT(String id){
        try {
            String sqlhapus = "DELETE FROM jadwal WHERE id_jadwal=?";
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
