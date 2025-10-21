package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Usuario;
import com.example.EcomerceUribe.modelos.DTOS.UsuarioGenericoDTO;
import com.example.EcomerceUribe.modelos.mapas.IUsuarioMapa;
import com.example.EcomerceUribe.repositorios.IUsuarioRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicio {

    private final IUsuarioRepositorio usuarioRepositorio;
    private final IUsuarioMapa usuarioMapa;

    public UsuarioServicio(IUsuarioRepositorio usuarioRepositorio, IUsuarioMapa usuarioMapa) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.usuarioMapa = usuarioMapa;
    }

    public List<UsuarioGenericoDTO> listarUsuarios() {
        List<Usuario> usuarios = usuarioRepositorio.findAll();
        return usuarioMapa.convertir_lista_a_listadtogenerico(usuarios);
    }

    public UsuarioGenericoDTO buscarPorId(Integer id) {
        Optional<Usuario> usuario = usuarioRepositorio.findById(id);
        return usuario.map(usuarioMapa::convertir_usuario_a_usuariogenericodto).orElse(null);
    }

    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }

    public void eliminarUsuario(Integer id) {
        usuarioRepositorio.deleteById(id);
    }
}
