package com.gens.usuario.business.converter;

import com.gens.usuario.business.dto.EnderecoDTO;
import com.gens.usuario.business.dto.TelefoneDTO;
import com.gens.usuario.business.dto.UsuarioDTO;
import com.gens.usuario.infrastructure.entity.EnderecoEntity;
import com.gens.usuario.infrastructure.entity.TelefoneEntity;
import com.gens.usuario.infrastructure.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class UsuarioConverter {

    public UsuarioEntity paraUsuario(UsuarioDTO usuarioDTO) {
        return UsuarioEntity.builder()
                .nome(usuarioDTO.getNome())
                .email(usuarioDTO.getEmail())
                .senha(usuarioDTO.getSenha())
                .enderecos(usuarioDTO.getEnderecos() != null ? paraListaEnderecos(usuarioDTO.getEnderecos()) : null)
                .telefones(usuarioDTO.getTelefones() != null ? paraListaTelefones(usuarioDTO.getTelefones()) : null)
                .build();
    }

    public List<EnderecoEntity> paraListaEnderecos(List<EnderecoDTO> enderecoDTOS) {
        return enderecoDTOS.stream().map(this::paraEndereco).toList();
    }

    public EnderecoEntity paraEndereco(EnderecoDTO enderecoDTO) {
        return EnderecoEntity.builder()
                .rua(enderecoDTO.getRua())
                .numero(enderecoDTO.getNumero())
                .complemento(enderecoDTO.getComplemento())
                .cidade(enderecoDTO.getCidade())
                .estado(enderecoDTO.getEstado())
                .cep(enderecoDTO.getCep())
                .build();
    }

    public List<TelefoneEntity> paraListaTelefones(List<TelefoneDTO> telefoneDTO) {
        return telefoneDTO.stream().map(this::telefoneConverter).toList();
    }

    public TelefoneEntity telefoneConverter(TelefoneDTO telefoneDTO) {
        return TelefoneEntity.builder()
                .ddd(telefoneDTO.getDdd())
                .numero(telefoneDTO.getNumero())
                .build();
    }

    public UsuarioDTO paraUsuarioDTO(UsuarioEntity usuarioEntity) {
        return UsuarioDTO.builder()
                .nome(usuarioEntity.getNome())
                .email(usuarioEntity.getEmail())
                .enderecos(usuarioEntity.getEnderecos() != null ? paraListaEnderecosDTO(usuarioEntity.getEnderecos()) : null)
                .telefones(usuarioEntity.getTelefones() != null ? paraListaTelefonesDTO(usuarioEntity.getTelefones()) : null)
                .build();
    }

    public List<EnderecoDTO> paraListaEnderecosDTO(List<EnderecoEntity> enderecoEntity) {
        return enderecoEntity.stream().map(this::paraEnderecosDTO).toList();
    }

    public EnderecoDTO paraEnderecosDTO(EnderecoEntity enderecoEntity) {
        return EnderecoDTO.builder()
                .id(enderecoEntity.getId())
                .rua(enderecoEntity.getRua())
                .numero(enderecoEntity.getNumero())
                .complemento(enderecoEntity.getComplemento())
                .cidade(enderecoEntity.getCidade())
                .estado(enderecoEntity.getEstado())
                .cep(enderecoEntity.getCep())
                .build();
    }

    public List<TelefoneDTO> paraListaTelefonesDTO(List<TelefoneEntity> telefoneEntity) {
        return telefoneEntity.stream().map(this::paraTelefoneDTO).toList();
    }

    public TelefoneDTO paraTelefoneDTO(TelefoneEntity telefoneEntity) {
        return TelefoneDTO.builder()
                .id(telefoneEntity.getId())
                .ddd(telefoneEntity.getDdd())
                .numero(telefoneEntity.getNumero())
                .build();
    }

    public UsuarioEntity updateUsuario(UsuarioDTO usuarioDTO, UsuarioEntity usuarioEntity) {
        return UsuarioEntity.builder()
                .nome(usuarioDTO.getNome() != null ? usuarioDTO.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .email(usuarioDTO.getEmail() != null ? usuarioDTO.getEmail() : usuarioEntity.getEmail())
                .senha(usuarioDTO.getSenha() != null ? usuarioDTO.getSenha() : usuarioEntity.getSenha())
                .enderecos(usuarioEntity.getEnderecos())
                .telefones(usuarioEntity.getTelefones())
                .build();
    }

    public EnderecoEntity updateEndereco(EnderecoDTO enderecoDTO, EnderecoEntity enderecoEntity) {
        return EnderecoEntity.builder()
                .id(enderecoEntity.getId())
                .rua(enderecoDTO.getRua() != null ? enderecoDTO.getRua() : enderecoEntity.getRua())
                .numero(enderecoDTO.getNumero() != null ? enderecoDTO.getNumero() : enderecoEntity.getNumero())
                .cidade(enderecoDTO.getCidade() != null ? enderecoDTO.getCidade() : enderecoEntity.getCidade())
                .estado(enderecoDTO.getEstado() != null ? enderecoDTO.getEstado() : enderecoEntity.getEstado())
                .cep(enderecoDTO.getCep() != null ? enderecoDTO.getCep() : enderecoEntity.getCep())
                .complemento(enderecoDTO.getComplemento() != null ? enderecoDTO.getComplemento() : enderecoEntity.getComplemento())
                .estado(enderecoDTO.getEstado() != null ? enderecoDTO.getEstado() : enderecoEntity.getEstado())
                .usuario_id(enderecoEntity.getId())
                .build();
    }

    public TelefoneEntity updateTelefone( TelefoneDTO telefoneDTO, TelefoneEntity telefoneEntity){
        return TelefoneEntity.builder()
                .id(telefoneEntity.getId())
                .ddd(telefoneDTO.getDdd() != null ? telefoneDTO.getDdd() : telefoneEntity.getDdd())
                .numero(telefoneDTO.getNumero() != null ? telefoneDTO.getNumero() : telefoneEntity.getNumero())
                .usuario_id(telefoneEntity.getId())
                .build();
    }

    public EnderecoEntity paraEndereco(EnderecoDTO enderecoDTO, Long usuario_id) {
        return EnderecoEntity.builder()
                .usuario_id(enderecoDTO.getId())
                .rua(enderecoDTO.getRua())
                .numero(enderecoDTO.getNumero())
                .complemento(enderecoDTO.getComplemento())
                .cidade(enderecoDTO.getCidade())
                .estado(enderecoDTO.getEstado())
                .cep(enderecoDTO.getCep())
                .usuario_id(usuario_id)
                .build();
    }

    public TelefoneEntity paraTelefone(TelefoneDTO telefoneDTO, Long usuarioId) {
        return TelefoneEntity.builder()
                .usuario_id(usuarioId)
                .ddd(telefoneDTO.getDdd())
                .numero(telefoneDTO.getNumero())
                .usuario_id(usuarioId)
                .build();
    }
}
