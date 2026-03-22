package board;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import common.JdbcUtil;

public class BoardDAO {
	private JdbcUtil ju;
	
	public BoardDAO() {
		System.out.println("DAO생성 준비");
		ju = JdbcUtil.getInstance();
		System.out.println("DAO생성 완료");
	}
	
	public int insert(BoardVO vo) {
		Connection con = null;
		PreparedStatement pstmt = null;
		String quary = "INSERT INTO BOARD VALUES(BOARD_SEQ.NEXTVAL,?,?,?, SYSDATE, 0)";
		int ret = -1;
		try {
			con = ju.getConnection();
			pstmt = con.prepareStatement(quary);
			pstmt.setString(1, vo.getTitle());
			pstmt.setString(2, vo.getWriter());
			pstmt.setString(3, vo.getContent());
			ret = pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if(pstmt != null) {try {pstmt.close();} catch(Exception e) {e.printStackTrace();}
			if(con != null ) {try {con.close();} catch (Exception e) {e.printStackTrace();}	}
			}
		}
		
		return ret;
	}
	
	public List<BoardVO> selectAll(){
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		String quary = "SELECT NUM, TITLE, WRITER, CONTENT, REGDATE, CNT FROM BOARD ORDER BY NUM DESC";
		List<BoardVO> ls = new ArrayList<BoardVO>();
		
		try {
			con = ju.getConnection();
			stmt = con.createStatement();
			rs =  stmt.executeQuery(quary);
			while(rs.next()) {
				BoardVO vo = new BoardVO(rs.getInt(1), 
										 rs.getString(2),
										 rs.getString(3),
										 rs.getString(4),
										 new Date(rs.getDate(5).getTime()),
										 rs.getInt(6));
				ls.add(vo);
			System.out.println(new Date(rs.getDate(5).getTime()));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ls;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}























