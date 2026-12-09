package com.gens.usuario.infrastructure.client;


import com.gens.usuario.business.dto.ViaCepDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "${viacep.url}")
public interface ViaCepClient {

    @GetMapping ("/ws/{cep}/json/")
    ViaCepDTO buscarEnderecoPorCep(@PathVariable("cep") String cep);
}


