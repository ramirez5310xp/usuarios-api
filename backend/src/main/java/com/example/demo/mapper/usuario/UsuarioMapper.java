package com.example.demo.mapper.usuario;

import com.example.demo.dto.usuario.UsuarioDTO;
import com.example.demo.entity.usuario.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioDTO toDTO(Usuario usuario);
}
