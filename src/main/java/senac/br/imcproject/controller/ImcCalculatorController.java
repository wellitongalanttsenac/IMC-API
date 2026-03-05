package senac.br.imcproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import senac.br.imcproject.dtos.ImcCalculatorDTO;

@CrossOrigin(origins = "*")
@Controller
@RequestMapping("/imc")
public class ImcCalculatorController {

    @GetMapping("/calcular")
    public ResponseEntity<ImcCalculatorDTO> calcular(@RequestParam double peso, @RequestParam double altura){
        double calcImc = peso / (altura * altura);
        String classificacao = "";

        if (calcImc < 18.5){
            classificacao = "Abaixo do peso";
        }else if(calcImc > 18.5 & calcImc < 24.9){
            classificacao = "Peso Normal";
        }else if(calcImc > 25 & calcImc < 29){
            classificacao = "Sobrepeso";
        }else if(calcImc > 30 & calcImc < 34.9){
            classificacao = "Obesidade Grau I";
        }else if(calcImc > 35 & calcImc < 39.9){
            classificacao = "Obesidade Grau II";
        }

        System.out.println(classificacao);
        System.out.println(calcImc);
        ImcCalculatorDTO resultDto = new ImcCalculatorDTO(calcImc, classificacao);
        System.out.println(resultDto);

        return ResponseEntity.ok(resultDto);
    }
}
