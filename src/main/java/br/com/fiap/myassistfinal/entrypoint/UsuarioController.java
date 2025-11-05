package br.com.fiap.myassistfinal.entrypoint;

import br.com.fiap.myassistfinal.core.business.UsuarioBusiness;
import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;
import br.com.fiap.myassistfinal.entrypoint.dto.UsuarioRequestDto;
import br.com.fiap.myassistfinal.entrypoint.dto.UsuarioResponseDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioBusiness usuarioBusiness;

    @PostMapping("/cadastrar")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDto cadastrarUsuario(@Valid @RequestBody UsuarioRequestDto request){

//        PADRAO DE CONSTRUTOR
//        UsuarioDomain usuarioDomain = new UsuvarioDomain(request);


//        PADRAO ADAPTER BUILDER
        return new UsuarioResponseDto(
                usuarioBusiness.cadastrarUsuario(
                        UsuarioDomain.builder()
                                .usuario(request.getUsuario())
                                .senha(request.getSenha())
                                .build())
        );



    }

    //Endpoint para Autenticacao de login
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public void login(@RequestParam @Valid @NotBlank String usuario,
                      @RequestParam @Valid @NotBlank String senha){
        usuarioBusiness.login(usuario, senha);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String deletar(@PathVariable @NotNull @Valid Long id){
        usuarioBusiness.deletar(id);
        return "Usuario deletado com sucesso";
    }

}
