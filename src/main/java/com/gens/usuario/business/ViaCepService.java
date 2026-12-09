package com.gens.usuario.business;

import com.gens.usuario.business.dto.ViaCepDTO;
import com.gens.usuario.infrastructure.client.ViaCepClient;
import com.gens.usuario.infrastructure.excpetion.IllegalArgumentException;
import com.gens.usuario.infrastructure.excpetion.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViaCepService {

    private final ViaCepClient viaCepClient;

    public ViaCepDTO buscarEnderecoPorCep(String cep) {
        ViaCepDTO endereco = viaCepClient.buscarEnderecoPorCep(processarCep(cep));

        if (endereco == null || Boolean.TRUE.equals(endereco.getErro())) {
            throw new ResourceNotFoundException("CEP não encontrado: " + cep);
        }

        return endereco;
    }

    private String processarCep(String cep) {
        if (cep == null || cep.isBlank()) {
            throw new IllegalArgumentException("O CEP não pode ser nulo ou vazio.");
        }

        String cepFormatado = cep.replace(" ", "").replace("-", "");

        if (!cepFormatado.matches("\\d+") || cepFormatado.length() != 8) {
            throw new IllegalArgumentException("CEP inválido. O CEP deve conter apenas números e ter 8 dígitos.");
        }
        return cepFormatado;
    }
}