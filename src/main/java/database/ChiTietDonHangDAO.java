package database;

import model.ChiTietDonHang;
import model.DonHang;
import model.SanPham;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ChiTietDonHangDAO implements DAOInterface<ChiTietDonHang> {

    @Override
    public ArrayList<ChiTietDonHang> selectAll() {
        ArrayList<ChiTietDonHang> ketQua = new ArrayList<>();
        Connection con = JDBCUtil.getConnection();
        String sql = "SELECT * FROM chitietdonhang";

        try {
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String maChiTietDonHang = rs.getString("machitietdonhang");
                String maDonHang = rs.getString("madonhang");
                String maSanPham = rs.getString("masanpham");
                double soLuong = rs.getDouble("soluong");
                double giaGoc = rs.getDouble("giagoc");
                double giamGia = rs.getDouble("giamgia");
                double giaBan = rs.getDouble("giaban");
                double thueVAT = rs.getDouble("thuevat");
                double tongTien = rs.getDouble("tongtien");

                DonHang donHang = new DonHangDAO().selectById(new DonHang(maDonHang, null, null, null, null, null, null, 0, 0, null, null));
                SanPham sanPham = new SanPhamDAO().selectById(new SanPham(maSanPham, "", null, 0, 0, 0, 0, 0, null, "", ""));

                ChiTietDonHang ctdh = new ChiTietDonHang(maChiTietDonHang, donHang, sanPham, soLuong, giaGoc, giamGia, giaBan, thueVAT, tongTien);
                ketQua.add(ctdh);
            }

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public ChiTietDonHang selectById(ChiTietDonHang t) {
        ChiTietDonHang ketQua = null;
        Connection con = JDBCUtil.getConnection();
        String sql = "SELECT * FROM chitietdonhang WHERE machitietdonhang = ?";

        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaChiTietDonHang());

            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                String maChiTietDonHang = rs.getString("machitietdonhang");
                String maDonHang = rs.getString("madonhang");
                String maSanPham = rs.getString("masanpham");
                double soLuong = rs.getDouble("soluong");
                double giaGoc = rs.getDouble("giagoc");
                double giamGia = rs.getDouble("giamgia");
                double giaBan = rs.getDouble("giaban");
                double thueVAT = rs.getDouble("thuevat");
                double tongTien = rs.getDouble("tongtien");

                DonHang donHang = new DonHangDAO().selectById(new DonHang(maDonHang, null, null, null, null, null, null, 0, 0, null, null));
                SanPham sanPham = new SanPhamDAO().selectById(new SanPham(maSanPham, "", null, 0, 0, 0, 0, 0, null, "", ""));

                ketQua = new ChiTietDonHang(maChiTietDonHang, donHang, sanPham, soLuong, giaGoc, giamGia, giaBan, thueVAT, tongTien);
            }

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public int insert(ChiTietDonHang t) {
        int ketQua = 0;
        Connection con = JDBCUtil.getConnection();

        String sql = "INSERT INTO chitietdonhang(machitietdonhang, madonhang, masanpham, soluong, giagoc, giamgia, giaban, thuevat, tongtien) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaChiTietDonHang());
            st.setString(2, t.getDonHang().getMaDonHang());
            st.setString(3, t.getSanPham().getMaSanPham());
            st.setDouble(4, t.getSoLuong());
            st.setDouble(5, t.getGiaGoc());
            st.setDouble(6, t.getGiamGia());
            st.setDouble(7, t.getGiaBan());
            st.setDouble(8, t.getThueVAT());
            st.setDouble(9, t.getTongTien());

            ketQua = st.executeUpdate();

            System.out.println("Ban da thuc thi: " + sql);
            System.out.println("Co " + ketQua + " dong bi thay doi!");

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public int insertAll(ArrayList<ChiTietDonHang> arr) {
        int ketQua = 0;
        for (ChiTietDonHang chiTietDonHang : arr) {
            ketQua += insert(chiTietDonHang);
        }
        return ketQua;
    }

    @Override
    public int delete(ChiTietDonHang t) {
        int ketQua = 0;
        Connection con = JDBCUtil.getConnection();
        String sql = "DELETE FROM chitietdonhang WHERE machitietdonhang = ?";

        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaChiTietDonHang());

            ketQua = st.executeUpdate();

            System.out.println("Ban da thuc thi: " + sql);
            System.out.println("Co " + ketQua + " dong bi thay doi!");

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public int deleteAll(ArrayList<ChiTietDonHang> arr) {
        int ketQua = 0;
        for (ChiTietDonHang chiTietDonHang : arr) {
            ketQua += delete(chiTietDonHang);
        }
        return ketQua;
    }

    @Override
    public int update(ChiTietDonHang t) {
        int ketQua = 0;
        Connection con = JDBCUtil.getConnection();

        String sql = "UPDATE chitietdonhang SET "
                + "madonhang=?, masanpham=?, soluong=?, giagoc=?, giamgia=?, giaban=?, thuevat=?, tongtien=? "
                + "WHERE machitietdonhang=?";

        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getDonHang().getMaDonHang());
            st.setString(2, t.getSanPham().getMaSanPham());
            st.setDouble(3, t.getSoLuong());
            st.setDouble(4, t.getGiaGoc());
            st.setDouble(5, t.getGiamGia());
            st.setDouble(6, t.getGiaBan());
            st.setDouble(7, t.getThueVAT());
            st.setDouble(8, t.getTongTien());
            st.setString(9, t.getMaChiTietDonHang());

            ketQua = st.executeUpdate();

            System.out.println("Ban da thuc thi: " + sql);
            System.out.println("Co " + ketQua + " dong bi thay doi!");

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ketQua;
    }
}
