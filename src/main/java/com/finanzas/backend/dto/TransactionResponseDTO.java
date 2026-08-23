
package com.finanzas.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.finanzas.backend.entity.TipoCategoria;
import com.finanzas.backend.entity.Transaction;

//monto fecha descripcion categoria id
public record TransactionResponseDTO(
    Long id,
    BigDecimal monto,
    LocalDateTime fecha,
    TipoCategoria tipo,
    String descripcion,
    Long categoriaId,
    Long userId) 
    {
        public TransactionResponseDTO(Transaction transaction){
            this(transaction.getId(),
                transaction.getMonto(),
                transaction.getFecha(),
                transaction.getTipo(),
                transaction.getDescripcion(),
                transaction.getCategoria().getId(), //esto es obtener la categoria de esa transaccion y de esa categoria dame el id
                transaction.getUser().getId()); //lo mismo, significa -> de esta transaccion sacame el id del usuario
        }
}