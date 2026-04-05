package com.mycompany.projetocrud;

import java.util.List;

public class ProjetoCRUD {

    public static void main(String[] args) throws Exception {
        UsuarioDAO dao = new UsuarioDAO();

        // CREATE
        Usuario novo = new Usuario();
        novo.setNome("Usuario Teste");
        novo.setEmail("teste@email.com");
        dao.salvar(novo);

        // READ
        List<Usuario> lista = dao.listarTodos();
        for (Usuario u : lista) {
            System.out.println(u.getId() + " - " + u.getNome() + " - " + u.getEmail());
        }

        // UPDATE
        if (!lista.isEmpty()) {
            Usuario usuarioEdit = lista.get(lista.size() - 1);
            usuarioEdit.setNome("Nome Alterado");
            dao.atualizar(usuarioEdit);

            // DELETE
            dao.deletar(usuarioEdit.getId());
        }
        
        System.out.println("CRUD executado com sucesso.");
    }
}