package infnet.servicos.tp1.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/matematica")
public class OperacoesMatematicasController {

	@RequestMapping(value = "/somar", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> somar(@RequestParam double numero1, @RequestParam double numero2) {
		double resultado = numero1 + numero2;
		return Map.of(
				"operacao", "soma",
				"numero1", numero1,
				"numero2", numero2,
				"resultado", resultado
		);
	}

	@RequestMapping(value = "/subtrair", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> subtrair(@RequestParam double numero1, @RequestParam double numero2) {
		double resultado = numero1 - numero2;
		return Map.of(
				"operacao", "subtracao",
				"numero1", numero1,
				"numero2", numero2,
				"resultado", resultado
		);
	}

	@RequestMapping(value = "/multiplicar", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> multiplicar(@RequestParam double numero1, @RequestParam double numero2) {
		double resultado = numero1 * numero2;
		return Map.of(
				"operacao", "multiplicacao",
				"numero1", numero1,
				"numero2", numero2,
				"resultado", resultado
		);
	}

	@RequestMapping(value = "/dividir", method = {RequestMethod.GET, RequestMethod.POST})
	public ResponseEntity<?> dividir(@RequestParam double numero1, @RequestParam double numero2) {
		if (numero2 == 0.0) {
			return ResponseEntity.badRequest().body(Map.of(
					"erro", "A divisão por zero não é permitida."
			));
		}

		double resultado = BigDecimal.valueOf(numero1)
				.divide(BigDecimal.valueOf(numero2), 2, RoundingMode.HALF_UP)
				.doubleValue();

		return ResponseEntity.ok(Map.of(
				"operacao", "divisao",
				"numero1", numero1,
				"numero2", numero2,
				"resultado", resultado
		));
	}

	@RequestMapping(value = "/potencia", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> potencia(@RequestParam double numero1, @RequestParam double numero2) {
		double resultado = Math.pow(numero1, numero2);
		return Map.of(
				"operacao", "potencia",
				"numero1", numero1,
				"numero2", numero2,
				"resultado", resultado
		);
	}
}