package com.finanzas.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finanzas.backend.dto.TransactionRegistroDTO;
import com.finanzas.backend.dto.TransactionResponseDTO;
import com.finanzas.backend.entity.Transaction;
import com.finanzas.backend.service.TransactionService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
 
private final TransactionService transactionService;

public TransactionController(TransactionService transactionService){
    this.transactionService = transactionService;
}
    //crear transaccion
    @PostMapping
    public ResponseEntity<TransactionResponseDTO> crearTransaccion(@Valid @RequestBody TransactionRegistroDTO dto, @RequestParam Long userId){
    Transaction nuevaTransaccion = transactionService.crearTransaccion(dto, userId);
    TransactionResponseDTO respuesta = new TransactionResponseDTO(nuevaTransaccion);
    return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    //obtener transaccion de un usuario
    @GetMapping()
    public ResponseEntity<List<TransactionResponseDTO>> obtenerTransacciones(@RequestParam Long userId) {
        List<Transaction> transacciones = transactionService.obtenerTransaccionesDeUsuario(userId);
        List<TransactionResponseDTO> dtos = transacciones.stream().map(TransactionResponseDTO::new).toList();
        return ResponseEntity.ok(dtos);
    }
    
}
