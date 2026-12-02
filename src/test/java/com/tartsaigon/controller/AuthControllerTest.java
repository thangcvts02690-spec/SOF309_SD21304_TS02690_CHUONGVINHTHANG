package com.tartsaigon.controller;
import com.tartsaigon.dao.UsersDAO;
import com.tartsaigon.model.Users;
import jakarta.servlet.http.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthControllerTest {
 private UsersDAO dao; private AuthController controller; private HttpServletRequest req; private HttpServletResponse resp; private StringWriter body;
 @BeforeEach void setUp() throws Exception {
  dao=mock(UsersDAO.class); controller=new AuthController(dao); req=mock(HttpServletRequest.class); resp=mock(HttpServletResponse.class);
  body=new StringWriter(); when(resp.getWriter()).thenReturn(new PrintWriter(body));
 }
 @ParameterizedTest @CsvSource({"admin,secret","staff,staff123"})
 void acceptsNonEmptyCredentials(String u,String p){ assertDoesNotThrow(()->AuthController.validateCredentials(u,p)); }
 @Test void emptyUsernameThrows(){ assertThrows(IllegalArgumentException.class,()->AuthController.validateCredentials(" ", "secret")); }
 @Test void emptyPasswordThrows(){ assertThrows(IllegalArgumentException.class,()->AuthController.validateCredentials("admin", "")); }
 @Test void successfulLoginCreatesSession() throws Exception {
  Users u=new Users(); u.setMaUser(7); u.setTenDangNhap("admin"); u.setHoTen("Administrator"); u.setVaiTro("ADMIN"); u.setTrangThai(true);
  HttpSession session=mock(HttpSession.class); when(req.getParameter("username")).thenReturn(" admin "); when(req.getParameter("password")).thenReturn("secret");
  when(dao.login("admin","secret")).thenReturn(u); when(req.getSession(true)).thenReturn(session);
  controller.doPost(req,resp); verify(session).setAttribute("currentUser",u); assertTrue(body.toString().contains("\"tenDangNhap\":\"admin\""));
 }
 @Test void unknownUserReturns401() throws Exception {
  when(req.getParameter("username")).thenReturn("unknown"); when(req.getParameter("password")).thenReturn("bad"); when(dao.login("unknown","bad")).thenReturn(null);
  controller.doPost(req,resp); verify(resp).setStatus(HttpServletResponse.SC_UNAUTHORIZED); verify(req,never()).getSession(true);
 }
 @Test void disabledUserReturns401() throws Exception {
  Users u=new Users(); u.setTrangThai(false); when(req.getParameter("username")).thenReturn("admin"); when(req.getParameter("password")).thenReturn("secret"); when(dao.login("admin","secret")).thenReturn(u);
  controller.doPost(req,resp); verify(resp).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
 }
 @Test void customerRoleReturns403() throws Exception {
  Users u=new Users(); u.setTrangThai(true); u.setVaiTro("CUSTOMER"); when(req.getParameter("username")).thenReturn("customer"); when(req.getParameter("password")).thenReturn("secret"); when(dao.login("customer","secret")).thenReturn(u);
  controller.doPost(req,resp); verify(resp).setStatus(HttpServletResponse.SC_FORBIDDEN);
 }
}