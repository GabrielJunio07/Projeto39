package com.example.controller;

import com.example.dao.PessoaDAO;
import com.example.model.Pessoa;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/pessoa")
public class PessoaServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nome = req.getParameter("nome");
        Pessoa p = new Pessoa();
        p.setNome(nome);
        new PessoaDAO().salvar(p);
        resp.sendRedirect(req.getContextPath() + "/index.jsp");

    }
}
