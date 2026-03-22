JSP MVC1 BOARD 1일차
  Check Point
   - 라이브러리(lib)폴더에 ojdbc8.jar(jdbc 드라이버), jstl.jar(jstl 태그) 를 넣어줌
   - context.xml, web.xml에 jdbc연결 계정과 비밀번호 설정해줌.
  DB  
   - CREATE SEQUENCE BOARD_SEQ START WITH 1 INCREMENT BY 1 NOCACHE;
   - ALTER TABLE BOARD ADD REGDATE DATE;
