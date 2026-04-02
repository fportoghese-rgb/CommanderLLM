package com.example.LLM;
import java.io.IOException;
import java.nio.file.Files;

import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class User {

		private static final String FILE_PATH = "C:\\Users\\cicci\\OneDrive\\Documenti\\PROGETTOINGEGNERIA\\Motori.txt";
		
		@GetMapping("/domanda")
		public Object metodo(@RequestParam() int indice) throws IOException {
			
			try {
				List<String> linex = Files.readAllLines(Paths.get(FILE_PATH));
					if(indice >= 0 && indice <= linex.size()) {
						return linex.get(indice);
					}else {
						return "la domanda non è compresa nel file, scegline una che va da 0 a " + linex.size();
					}
			}catch (Exception e) {
				return "errore domanda non inserita " + e.getMessage();
			}
		}
	
	@PostMapping("/aggiungi")
	public Object aggiungiDomanda(@RequestBody(required = false) DomandaRequest request) {
		
		if(request == null || request.getDomanda() == null) {
			return "la domanda è malformata";
		}
		try {
			String nuovaDomanda = request.getDomanda().trim();
				
				if(nuovaDomanda.isEmpty()) {
					return "errore non puoi fare una domanda vuota";
				}
			
			Files.write(Paths.get(FILE_PATH), (nuovaDomanda + System.lineSeparator()).getBytes(), StandardOpenOption.APPEND);
				return "ottimo, domanda aggiunta con successo!";
		
	   }catch (Exception e) {
			   return "doamanda non aggiunta :" + e.getMessage();
		}
	}
	
		public static class DomandaRequest {
		    private String domanda;

		  
		    public DomandaRequest() {}

		    public String getDomanda() {
		        return domanda;
		    }

		    public void setDomanda(String domanda) {
		        this.domanda = domanda;
		    }
		}
}
