package database;

import model.TheLoai;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TheLoaiDAO implements DAOInterface<TheLoai> {

    @Override
    public ArrayList<TheLoai> selectAll() {
        ArrayList<TheLoai> ketQua = new ArrayList<TheLoai>();
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * FROM theloai";
            PreparedStatement st = con.prepareStatement(sql);

            System.out.println(sql);
            ResultSet rs = st.executeQuery();

            while(rs.next()) {
                String maTheLoai = rs.getString("matheloai");
                String tenTheLoai = rs.getString("tentheloai");

                TheLoai tl = new TheLoai(maTheLoai, tenTheLoai);
                ketQua.add(tl);
            }
            JDBCUtil.closeConnection(con);

        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        return ketQua;
    }

    @Override
    public TheLoai selectById(TheLoai t) {
        TheLoai ketQua = null;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * FROM theloai WHERE matheloai = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaTheLoai());

            System.out.println(sql);
            ResultSet rs = st.executeQuery();

            while(rs.next()) {
                String maTheLoai = rs.getString("matheloai");
                String tenTheLoai = rs.getString("tentheloai");

                ketQua = new TheLoai(maTheLoai, tenTheLoai);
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
    public int insert(TheLoai t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "INSERT INTO theloai (matheloai, tentheloai)" +
                    "VALUES (?,?)";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaTheLoai());
            st.setString(2, t.getTenTheLoai());

            ketQua = st.executeUpdate();

            System.out.println("Bạn đã thực thi: "+ sql);
            System.out.println("Có "+ ketQua+" dòng bị thay đổi!");

            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int insertAll(ArrayList<TheLoai> arr) {
        int count = 0;
        for (TheLoai theLoai : arr) {
            count+= insert(theLoai);
        }
        return count;
    }

    @Override
    public int delete(TheLoai t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "DELETE FROM theloai " +
                    "WHERE matheloai = ?";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getMaTheLoai());

            System.out.println(sql);
            ketQua = st.executeUpdate();

            System.out.println("Bạn đã thực thi: "+ sql);
            System.out.println("Có "+ ketQua+" dòng bị thay đổi!");

            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int deleteAll(ArrayList<TheLoai> arr) {
        int count = 0;
        for (TheLoai theLoai : arr) {
            count+= delete(theLoai);
        }
        return count;
    }

    @Override
    public int update(TheLoai t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "UPDATE theloai " +
                    " SET " +
                    " tentheloai = ? " +
                    "WHERE matheloai = ?";

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t.getTenTheLoai());
            st.setString(2, t.getMaTheLoai());

            System.out.println(sql);
            ketQua = st.executeUpdate();

            System.out.println("Bạn đã thực thi: "+ sql);
            System.out.println("Có "+ ketQua+" dòng bị thay đổi!");

            JDBCUtil.closeConnection(con);
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }

    public static void main(String[] args) {
        TheLoaiDAO tld = new TheLoaiDAO();
//
//		ArrayList<TheLoai> kq = tld.selectAll();
//		for (TheLoai theLoai : kq) {
//			System.out.println(theLoai.toString());
//		}
//
//		TheLoai tl = tld.selectById(new TheLoai("CT", ""));
//		System.out.println(tl);

//		TheLoai tl_new = new TheLoai("TDG", "Truyen Dan Gian");
//		tld.insert(tl_new);

        TheLoai tl_new = new TheLoai("TDG", "Truyen Dan Gian");
        tld.delete(tl_new);
    }
}
