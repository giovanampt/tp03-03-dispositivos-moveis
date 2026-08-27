package com.example.tp03_03.dao

import com.example.tp03_03.model.Usuario

interface UsuarioDao {
    fun salvar(usuario: Usuario)
    fun obter(): Usuario?
}
