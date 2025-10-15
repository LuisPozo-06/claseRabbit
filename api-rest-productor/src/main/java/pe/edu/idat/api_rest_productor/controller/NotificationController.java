package pe.edu.idat.api_rest_productor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.api_rest_productor.service.NotificationService;

@RestController
@RequestMapping ("/api/v1/notification")
public class NotificationController {
    private final NotificationService notificattionService;

    public NotificationController(NotificationService notificattionService) {
        this.notificattionService = notificattionService;
    }

    @GetMapping("/email")
    public ResponseEntity<String> notificarCliente(
            @RequestParam String dniCliente){
        notificattionService.notificarUsuario(dniCliente);
        return ResponseEntity.ok("Proceso terminado");
    }
}
