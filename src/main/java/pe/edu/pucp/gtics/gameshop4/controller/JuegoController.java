package pe.edu.pucp.gtics.gameshop4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import pe.edu.pucp.gtics.gameshop4.entity.*;
import pe.edu.pucp.gtics.gameshop4.repository.*;

import java.util.HashMap;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class JuegoController {

    private final JuegoRepository juegoRepository;
    private final GeneroRepository generoRepository;
    private final PlataformaRepository plataformaRepository;
    private final EditoraRepository editoraRepository;
    private final DistribuidoraRepository distribuidoraRepository;

    public JuegoController(JuegoRepository juegoRepository,
                           GeneroRepository generoRepository,
                           PlataformaRepository plataformaRepository,
                           EditoraRepository editoraRepository,
                           DistribuidoraRepository distribuidoraRepository) {
        this.juegoRepository = juegoRepository;
        this.generoRepository = generoRepository;
        this.plataformaRepository = plataformaRepository;
        this.editoraRepository = editoraRepository;
        this.distribuidoraRepository = distribuidoraRepository;
    }

    @GetMapping
    public ResponseEntity<HashMap<String, Object>> listarJuegos() {
        HashMap<String, Object> response = new HashMap<>();
        response.put("result", "success");
        response.put("data", juegoRepository.findAll());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HashMap<String, Object>> obtenerJuego(@PathVariable String id) {
        HashMap<String, Object> response = new HashMap<>();

        try {
            int idJuego = Integer.parseInt(id);

            if (idJuego <= 0) {
                return badRequest();
            }

            Optional<Juego> optionalJuego = juegoRepository.findById(idJuego);

            if (optionalJuego.isEmpty()) {
                return badRequest();
            }

            response.put("result", "success");
            response.put("data", optionalJuego.get());

            return ResponseEntity.ok(response);
        } catch (NumberFormatException e) {
            return badRequest();
        }
    }

    @PostMapping
    public ResponseEntity<HashMap<String, Object>> crearJuego(@RequestBody Juego juego) {
        if (!camposCompletos(juego)) {
            return badRequest();
        }

        Optional<Genero> genero = generoRepository.findById(juego.getGenero().getIdgenero());
        Optional<Plataforma> plataforma =
                plataformaRepository.findById(juego.getPlataforma().getIdplataforma());
        Optional<Editora> editora = editoraRepository.findById(juego.getEditora().getIdeditora());
        Optional<Distribuidora> distribuidora =
                distribuidoraRepository.findById(juego.getDistribuidora().getIddistribuidora());

        if (genero.isEmpty()
                || plataforma.isEmpty()
                || editora.isEmpty()
                || distribuidora.isEmpty()) {
            return badRequest();
        }

        juego.setIdjuego(null);
        juego.setGenero(genero.get());
        juego.setPlataforma(plataforma.get());
        juego.setEditora(editora.get());
        juego.setDistribuidora(distribuidora.get());

        Juego juegoGuardado = juegoRepository.save(juego);

        HashMap<String, Object> data = new HashMap<>();
        data.put("new_id", juegoGuardado.getIdjuego());

        HashMap<String, Object> response = new HashMap<>();
        response.put("result", "success");
        response.put("data", data);

        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<HashMap<String, Object>> actualizarJuego(@RequestBody Juego juego) {
        if (juego.getIdjuego() == null || juego.getIdjuego() <= 0 || !camposCompletos(juego)) {
            return badRequest();
        }

        Optional<Juego> juegoExistente = juegoRepository.findById(juego.getIdjuego());

        if (juegoExistente.isEmpty()) {
            return badRequest();
        }

        Optional<Genero> genero = generoRepository.findById(juego.getGenero().getIdgenero());
        Optional<Plataforma> plataforma =
                plataformaRepository.findById(juego.getPlataforma().getIdplataforma());
        Optional<Editora> editora = editoraRepository.findById(juego.getEditora().getIdeditora());
        Optional<Distribuidora> distribuidora =
                distribuidoraRepository.findById(juego.getDistribuidora().getIddistribuidora());

        if (genero.isEmpty()
                || plataforma.isEmpty()
                || editora.isEmpty()
                || distribuidora.isEmpty()) {
            return badRequest();
        }

        juego.setGenero(genero.get());
        juego.setPlataforma(plataforma.get());
        juego.setEditora(editora.get());
        juego.setDistribuidora(distribuidora.get());

        Juego juegoActualizado = juegoRepository.save(juego);

        HashMap<String, Object> data = new HashMap<>();
        data.put("updated_id", juegoActualizado.getIdjuego());

        HashMap<String, Object> response = new HashMap<>();
        response.put("result", "success");
        response.put("data", data);

        return ResponseEntity.ok(response);
    }

    private boolean camposCompletos(Juego juego) {
        return juego != null
                && juego.getNombre() != null
                && !juego.getNombre().isBlank()
                && juego.getPrecio() != null
                && juego.getGenero() != null
                && juego.getGenero().getIdgenero() != null
                && juego.getPlataforma() != null
                && juego.getPlataforma().getIdplataforma() != null
                && juego.getEditora() != null
                && juego.getEditora().getIdeditora() != null
                && juego.getDistribuidora() != null
                && juego.getDistribuidora().getIddistribuidora() != null;
    }

    private ResponseEntity<HashMap<String, Object>> badRequest() {
        HashMap<String, Object> response = new HashMap<>();
        response.put("result", "error");
        response.put("msg", "parámetros incorrectos");

        return ResponseEntity.badRequest().body(response);
    }
}
