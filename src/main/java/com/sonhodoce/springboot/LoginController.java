package com.sonhodoce.springboot;

import com.sonhodoce.dto.LoginDTO;
import com.sonhodoce.dto.LoginRespostaDTO;
import com.sonhodoce.exception.CredenciaisInvalidasException;
import com.sonhodoce.facade.Fachada;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin
public class LoginController {
    private final Fachada facade;
    public LoginController(Fachada facade){
        this.facade = facade;
    }
    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginDTO dto, HttpSession sessao){
        try{
            LoginRespostaDTO resposta = facade.login(dto);
            sessao.setAttribute("usuarioId", resposta.id());
            sessao.setAttribute("nome", resposta.nome());
            sessao.setAttribute("email", resposta.email());
            sessao.setAttribute("tipo", resposta.tipo());
            sessao.setAttribute("nivel", resposta.nivelAcesso());
            return ResponseEntity.ok(resposta);
        } catch (CredenciaisInvalidasException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        } catch (IllegalStateException e){
            return ResponseEntity.status(403).body(e.getMessage());
        } catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
