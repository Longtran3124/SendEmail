package database;

import model.SanPham;
import model.TacGia;
import model.TheLoai;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SanPhamDAO implements DAOInterface<SanPham> {

    @Override
    public ArrayList<SanPham> selectAll() {
        ArrayList<SanPham> ketQua = new ArrayList<SanPham>();
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * FROM sanpham";
            PreparedStatement st = con.prepareStatement(sql);

            System.out.println(sql);
            ResultSet rs = st.executeQuery();

            while(rs.next()) {
                String maSanPham = rs.getString("masanpham");
                String tenSanPham = rs.getString("tensanpham");
                String maTacGia = rs.getString("matacgia");
                int namXuatBan = rs.getInt("namxuatban");
                double giaNhap = rs.getDouble("gianhap");
                double giaGoc = rs.getDouble("giagoc");
                double giaBan = rs.getDouble("giaban");
                int soLuong = (int) rs.getInt("soluong");
                String maTheLoai = rs.getString("matheloai");
                String ngonNgu = rs.getString("ngonngu");
                String moTa = rs.getString("mota");

                TacGia tacGia = (new TacGiaDAO().selectById(new TacGia(maTacGia, "", null, "")));
                TheLoai theLoai = (new TheLoaiDAO().selectById(new TheLoai(maTheLoai, "")));

                SanPham sp = new SanPham(maSanPham, tenSanPham, tacGia, namXuatBan, giaNhap, giaGoc, giaBan, soLuong, theLoai, ngonNgu, moTa);
                ketQua.add(sp);
            }
            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public SanPham selectById(SanPham t) {
        SanPham ketQua = null;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * FROM sanpham WHERE masanpham = ? ";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaSanPham());

            System.out.println(sql);
            ResultSet rs = st.executeQuery();

            while(rs.next()) {
                String maSanPham = rs.getString("masanpham");
                String tenSanPham = rs.getString("tensanpham");
                String maTacGia = rs.getString("matacgia");
                int namXuatBan = rs.getInt("namxuatban");
                double giaNhap = rs.getDouble("gianhap");
                double giaGoc = rs.getDouble("giagoc");
                double giaBan = rs.getDouble("giaban");
                int soLuong = (int) rs.getInt("soluong");
                String maTheLoai = rs.getString("matheloai");
                String ngonNgu = rs.getString("ngonngu");
                String moTa = rs.getString("mota");

                TacGia tacGia = (new TacGiaDAO().selectById(new TacGia(maTacGia, "", null, "")));
                TheLoai theLoai = (new TheLoaiDAO().selectById(new TheLoai(maTheLoai, "")));

                ketQua = new SanPham(maSanPham, tenSanPham, tacGia, namXuatBan, giaNhap, giaGoc, giaBan, soLuong, theLoai, ngonNgu, moTa);
                break;

            }
            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int insert(SanPham t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "INSERT INTO sanpham (masanpham, tensanpham, matacgia, namxuatban, gianhap, giagoc, giaban, soluong, matheloai, ngonngu, mota) " +
                    " VALUES (?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaSanPham());
            st.setString(2, t.getTenSanPham());
            st.setString(3, t.getTacGia().getMaTacGia());
            st.setInt(4, t.getNamXuatBan());
            st.setDouble(5, t.getGiaNhap());
            st.setDouble(6, t.getGiaGoc());
            st.setDouble(7, t.getGiaBan());
            st.setInt(8, t.getSoLuong());
            st.setString(9, t.getTheLoai().getMaTheLoai());
            st.setString(10, t.getNgonNgu());
            st.setString(11, t.getMoTa());

            ketQua = st.executeUpdate();

            System.out.println("Bạn đã thực thi: " + sql);
            System.out.println("Có " + ketQua + " dòng bị thay đổi!");

            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public int insertAll(ArrayList<SanPham> arr) {
        int count = 0;
        for (SanPham sanPham : arr) {
            count+= insert(sanPham);
        }
        return count;
    }

    @Override
    public int delete(SanPham t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "DELETE FROM sanpham " +
                    "WHERE masanpham = ? ";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaSanPham());

            System.out.println(sql);
            ketQua = st.executeUpdate();

            System.out.println("Bạn đã thực thi: " + sql);
            System.out.println("Có " + ketQua + " dòng bị thay đổi!");

            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int deleteAll(ArrayList<SanPham> arr) {
        int count = 0;
        for (SanPham sanPham : arr) {
            count+= delete(sanPham);
        }
        return count;
    }

    @Override
    public int update(SanPham t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "UPDATE sanpham " + "SET " +
                    "tensanpham=?, matacgia=?, namxuatban=?, "
                    + " gianhap=?, giagoc=?, giaban=?, soluong=?, matheloai=?, ngonngu=?, mota=?" + " WHERE masanpham=?";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getTenSanPham());
            st.setString(2, t.getTacGia().getMaTacGia());
            st.setInt(3, t.getNamXuatBan());
            st.setDouble(4, t.getGiaNhap());
            st.setDouble(5, t.getGiaGoc());
            st.setDouble(6, t.getGiaBan());
            st.setInt(7, t.getSoLuong());
            st.setString(8, t.getTheLoai().getMaTheLoai());
            st.setString(9, t.getNgonNgu());
            st.setString(10, t.getMoTa());
            st.setString(11, t.getMaSanPham());

            System.out.println(sql);
            ketQua = st.executeUpdate();

            System.out.println("Bạn đã thực thi: " + sql);
            System.out.println("Có " + ketQua + " dòng bị thay đổi!");

            JDBCUtil.closeConnection(con);

        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }
}
