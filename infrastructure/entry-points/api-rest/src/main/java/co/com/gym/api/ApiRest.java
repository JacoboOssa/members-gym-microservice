package co.com.gym.api;
import co.com.gym.model.miembro.Miembro;
import co.com.gym.usecase.miembro.MiembroUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * API Rest controller.
 * 
 * Example of how to declare and use a use case:
 * <pre>
 * private final MyUseCase useCase;
 * 
 * public String commandName() {
 *     return useCase.execute();
 * }
 * </pre>
 */
@RestController
@RequestMapping(value = "/api/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class ApiRest {

    private final MiembroUseCase miembroUseCase;


    @PostMapping(path = "/miembro")
    public Miembro saveMiembro(@RequestBody Miembro miembro) {
        return miembroUseCase.saveMiembro(miembro);
    }

    @GetMapping(path = "/miembros")
    public List<Miembro> getMiembros() {
        return miembroUseCase.findAllMiembros();
    }
}
