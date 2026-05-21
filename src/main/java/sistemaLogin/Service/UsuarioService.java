package sistemaLogin.Service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Usuario;
import sistemaLogin.Repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {
	
	private final UsuarioRepository repository;
	
	private Usuario usuarioLogado;
	
	// CADASTRAR
	public String cadastrar(Usuario usuario) {
		
		Usuario usuarioExistente = repository.findByEmail (usuario.getEmail());
		
		if(usuarioExistente != null) {
			return "Email já cadatrado";
			
		}
		
		repository.save(usuario);
		return "Usuario cadastrado";
	}	
		//LOGIN
		public String login(Usuario usuario) {
			
			Usuario usuarioBanco =
					repository.findByEmail (usuario.getEmail());
			
			if(usuarioBanco == null) {
				return "Usuário  não encontrato";	
			}
			
			if (!usuarioBanco.getSenha()
					.equals(usuario.getSenha())) {
				return "Senha incorreta";
			}
			
			usuarioLogado = usuarioBanco;
			return "Login realizado";
					
		}
		
		//LOGADO
		public Usuario logado(){
			
			return usuarioLogado;
		}
		
			
	}

