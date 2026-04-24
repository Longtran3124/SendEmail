package database;

import model.TacGia;

import java.sql.*;
import java.util.ArrayList;

public class TacGiaDAO implements DAOInterface<TacGia> {
    @Override
    public ArrayList<TacGia> selectAll() {
        ArrayList<TacGia> ketQua = new ArrayList<TacGia>();
        try {
            // Buoc 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Buoc 2: tao ra doi tuong statement
            String sql = "SELECT * FROM tacgia";
            PreparedStatement st = con.prepareStatement(sql);

            // Buoc 3: thuc thi cau lenh sql
            System.out.println(sql);
            ResultSet rs = st.executeQuery();

            // Buoc 4:
            while(rs.next()) {
                String maTacGia = rs.getString("matacgia");
                String hoVaTen = rs.getString("hovaten");
                Date ngaySinh = rs.getDate("ngaysinh");
                String tieuSu = rs.getString("tieusu");

                TacGia tacGia = new TacGia(maTacGia, hoVaTen, ngaySinh, tieuSu);
                ketQua.add(tacGia);
            }

            // Buoc 5:
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public TacGia selectById(TacGia t) {
        TacGia ketQua = null;
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection con = JDBCUtil.getConnection();

            // Bước 2: tạo ra đối tượng statement
            String sql = "SELECT * FROM tacgia WHERE matacgia=?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaTacGia());

            // Bước 3: thực thi câu lệnh SQL
            System.out.println(sql);
            ResultSet rs = st.executeQuery();

            // Bước 4:
            while(rs.next()) {
                String maTacGia = rs.getString("matacgia");
                String hoVaTen = rs.getString("hovaten");
                Date ngaySinh = rs.getDate("ngaysinh");
                String tieuSu = rs.getString("tieusu");

                ketQua = new TacGia(maTacGia, hoVaTen, ngaySinh, tieuSu);
                break;
            }
            // Bước 5:
            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return ketQua;
    }


    @Override
    public int insert(TacGia t) {
        int ketQua = 0;
        try {
            // Buoc 1: tao ket noi den csdl
            Connection con = JDBCUtil.getConnection();

            // Buoc 2: tao ra doi tuong Statement
            String sql = "INSERT INTO tacgia (matacgia, hovaten, ngaysinh, tieusu) " +
                    "VALUES (?,?,?,?)";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaTacGia());
            st.setString(2, t.getHoVaTen());
            st.setDate(3, t.getNgaySinh());
            st.setString(4, t.getTieuSu());

            // Buoc 3: thuc thi cau lenh SQL
            ketQua = st.executeUpdate();

            // Buoc 4:
            System.out.println("Ban da thuc thi: "+ sql);
            System.out.println("Co "+ ketQua +" dong bi thay doi");

            // Buoc 5:
            JDBCUtil.closeConnection(con);

        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public int insertAll(ArrayList<TacGia> arr) {
        int dem = 0;
        for (TacGia tacGia : arr) {
            dem+= insert(tacGia);
        }
        return dem;
    }


    @Override
    public int delete(TacGia t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "DELETE FROM tacgia " +
                    "WHERE matacgia = ?";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaTacGia());

            ketQua = st.executeUpdate();

            System.out.println("Ban da thuc thi: "+ sql);
            System.out.println("Co "+ ketQua +" dong bi thay doi");
            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }


    @Override
    public int deleteAll(ArrayList<TacGia> arr) {
        int dem = 0;
        for (TacGia tacGia : arr) {
            dem+= delete(tacGia);
        }
        return dem;
    }


    @Override
    public int update(TacGia t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "UPDATE tacgia " +
                    " SET " +
                    " hovaten = ?," +
                    " ngaysinh = ?," +
                    " tieusu = ?" +
                    " WHERE matacgia = ?";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getHoVaTen());
            st.setDate(2, t.getNgaySinh());
            st.setString(3, t.getTieuSu());
            st.setString(4, t.getMaTacGia());

            System.out.println(sql);
            ketQua = st.executeUpdate();

            System.out.println("Ban da thuc thi: "+ sql);
            System.out.println("Co "+ ketQua +" dong bi thay doi");

            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }


    public static void main(String[] args) {
//        TacGiaDAO tgd = new TacGiaDAO();
//
//		ArrayList<TacGia> kq = tgd.selectAll();
//		for(TacGia tacGia : kq) {
//			System.out.println(tacGia.toString());
//		}
//
//
//		TacGia tg = tgd.selectById(new TacGia("TG1", "", null, ""));
//		System.out.println(tg);

//		TacGia tg_new = new TacGia("TG11", "Long", Date.valueOf("2000-10-15"), "");
//		tgd.insert(tg_new);


//        TacGia tg = tgd.selectById(new TacGia("TG1", "", null, ""));
//        System.out.println(tg);
//        tg.setTieuSu("Tieu su da bi thay doi");
//
//        tgd.update(tg);
    }
}
