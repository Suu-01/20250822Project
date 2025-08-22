package com.du;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.BoardDao;
import dao.MemberDao;
import dto.BoardDto;
import dto.MemberDto;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
		HttpSession session = request.getSession();
		
		if (com.equals("/") || com.equals("/list")) {
			if ((String)session.getAttribute("userId") != null) {
				BoardDao dao = new BoardDao();
				List<BoardDto> list = dao.selectList();
				request.setAttribute("list", list);
				view = "list.jsp";
			} else {
				view = "logmain.jsp";
			}
		} else if (com.equals("/list2")) {
			BoardDao dao = new BoardDao();
			List<BoardDto> list = dao.selectList();
			request.setAttribute("list", list);
			view = "list2.jsp";
		} else if (com.equals("/login")) {
			String id = request.getParameter("id");
		    String pw = request.getParameter("pw");
		    
		    MemberDao dao = new MemberDao();
		    MemberDto member = dao.isLogin(id, pw); 
		                
		    if (member != null) {
		    	session.setAttribute("member", member);
		    	session.setAttribute("userId", id);
		        view = "redirect:list";
		    } else {
		        view = "redirect:wrongmain.jsp";
		    }
		} else if (com.equals("/logout")) {
			session.invalidate();
		    view = "redirect:logmain.jsp";
		} else if (com.equals("/memberjoin")) {
			request.setCharacterEncoding("utf-8");

			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			try ( 
		    	Connection conn = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/du0821", "root", "1234");
		        Statement stmt = conn.createStatement();
		        
		        // 이미 존재하는 아이디인지 체크하는 쿼리 
		        ResultSet rs = stmt.executeQuery(String.format(         
		                "select * from member where id='%s'", 
		                request.getParameter("id")));
		    ) {
		        if (rs.next()) {
		        	view = "member_join_main.jsp";
		        } else {          
		            // 새로운 회원정보를 DB에 추가하는 쿼리
		                stmt.executeUpdate(String.format(
		                        "insert into member values('%s', '%s', '%s')",
		                        request.getParameter("id"  ),
		                        request.getParameter("pw"  ),
		                        request.getParameter("name")));
		                view = "member_join_main2.jsp";
		        }
		    } catch(Exception e) {
		        e.printStackTrace();
		    }        
		} else if (com.equals("/memberupdate")) {
			request.setCharacterEncoding("utf-8");

			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			try ( 
		    	Connection conn = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/du0821", "root", "1234");
		        Statement stmt = conn.createStatement();
		    ) {
		        // 회원 정보 양식에 입력된 값을 DB에 저장
		        stmt.executeUpdate(String.format(
		                "update member set pw='%s', name='%s' where id='%s'",
		                request.getParameter("pw"  ),
		                request.getParameter("name"),
		                request.getParameter("id"  )));
		        
		        // 사용자 이름을 담은 세션 속성도 업데이트
		        // 아이디는 바뀌지 않지만, 사용자 이름은 바뀔 수 있기 때문임
		        session.setAttribute("userName", request.getParameter("name"));
		        
		    } catch(Exception e) {
		        e.printStackTrace();
		    }
			view = "member_update_main.jsp";
		} else if (com.equals("/memberupdateform")) {
			request.setCharacterEncoding("utf-8");

			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			try ( 
		    	Connection conn = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/du0821", "root", "1234");
		        Statement stmt = conn.createStatement();
		            
		        // 현재 로그인한 사용자 정보를 읽어옴
		        ResultSet rs = stmt.executeQuery(String.format(         
		                    "select * from member where id='%s'", 
		                    (String)session.getAttribute("userId")));
		    ) {
		        rs.next();
			} catch(Exception e) {
		        e.printStackTrace();
			}
			view = "member_update_form_main.jsp";
		} else if (com.equals("/look")) {
			String num = request.getParameter("num");
			BoardDao dao = new BoardDao();
			BoardDto dto = dao.selectOne(num);
			request.setAttribute("dto", dto);
			view = "look.jsp";
		} else if (com.equals("/insert")) {
			view = "insert.jsp";
		} else if (com.equals("/insertok")) {
			request.setCharacterEncoding("utf-8");
			String title = request.getParameter("title");
			String content = request.getParameter("content");
			MemberDto loginMember = (MemberDto) session.getAttribute("member");
			String writer = loginMember.getName();
			BoardDao dao = new BoardDao();
			dao.insertOne(new BoardDto(0, writer, title, content, null));
			view = "redirect:list";
		} else if (com.equals("/delete")) {
			String num = request.getParameter("num");
			BoardDao dao = new BoardDao();
			dao.deleteOne(num);
			view = "redirect:list";
		} else if (com.equals("/update")) {
			String num = request.getParameter("num");
			BoardDao dao = new BoardDao();
			BoardDto dto = dao.selectOne(num);
			request.setAttribute("board", dto);
			view = "update.jsp";
		} else if (com.equals("/updateok")) {
			request.setCharacterEncoding("utf-8");
			int num = Integer.parseInt(request.getParameter("num"));
			String title = request.getParameter("title");
			String content = request.getParameter("content");
			MemberDto loginMember = (MemberDto) session.getAttribute("member");
			String writer = loginMember.getName();
			BoardDao dao = new BoardDao();
			dao.updateOne(new BoardDto(num, writer, title, content, null));
			view = "redirect:list";
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
