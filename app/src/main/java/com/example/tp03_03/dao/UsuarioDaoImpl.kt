package com.example.tp03_03.dao

import com.example.tp03_03.model.Usuario

object UsuarioDaoImpl : UsuarioDao {
    private var usuarioSalvo: Usuario? = null

    override fun salvar(usuario: Usuario) {
        usuarioSalvo = usuario
    }

    override fun obter(): Usuario? {
        return usuarioSalvo
    }
}
