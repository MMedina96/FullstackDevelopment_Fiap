package br.com.fiap.myassistfinal.entrypoint;

import br.com.fiap.myassistfinal.core.business.OsBusiness;
import br.com.fiap.myassistfinal.core.domain.OsDomain;
import br.com.fiap.myassistfinal.entrypoint.dto.OsRequestDto;
import br.com.fiap.myassistfinal.entrypoint.dto.OsResponseDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/os")
public class OsController {
    @Autowired
    OsBusiness osBusiness;
    @PostMapping("/cadastrar")
    @ResponseStatus(HttpStatus.CREATED)
    public OsResponseDto cadastrarOs(@Valid @RequestBody OsRequestDto osRequest){
        return new OsResponseDto(
                osBusiness.cadastrar(
                        new OsDomain(osRequest)));
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public OsResponseDto consultarPorId(@Valid @NotNull @PathVariable Long id){
        return new OsResponseDto(
                osBusiness.consultar(id));
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<OsResponseDto> consultarTodasOs(){
        List<OsResponseDto> responseList = new ArrayList<>();
        osBusiness.consultarTodos().forEach(osDomain -> {
            responseList.add(new OsResponseDto(osDomain));
        });

        return responseList;
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public OsResponseDto atualizarOs(@Valid @RequestBody OsRequestDto osRequest,
                                     @PathVariable @NotNull Long id){
        return new OsResponseDto(
                osBusiness.atualizar(id, new OsDomain(osRequest)));
    }
}
