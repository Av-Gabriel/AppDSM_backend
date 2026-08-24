package com.finanzas.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.finanzas.backend.dto.TransactionRegistroDTO;
import com.finanzas.backend.entity.Category;
import com.finanzas.backend.entity.Transaction;
import com.finanzas.backend.entity.User;
import com.finanzas.backend.repository.CategoryRepository;
import com.finanzas.backend.repository.TransactionRepository;
import com.finanzas.backend.repository.UserRepository;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public TransactionService(TransactionRepository transactionRepository, CategoryRepository categoryRepository, UserRepository userRepository){
            this.transactionRepository = transactionRepository;
            this.categoryRepository = categoryRepository;
            this.userRepository = userRepository;
    }

        public Transaction crearTransaccion(TransactionRegistroDTO dto, Long userId){
            Category categoria = categoryRepository.findById(dto.categoriaId()).orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
            //validacion si la categoria es default o custom(creada por el usuario)
            boolean esDefault = categoria.getUser() == null;
            boolean esCustom = categoria.getUser() != null && categoria.getUser().getId().equals(userId);
            //si no es categoria default y no es custom:
            if(!esDefault && !esCustom){
                throw new RuntimeException("No puedes usar una categoria que no es tuya");
            }
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            //guardado de la transaccion
            Transaction nuevaTransaction = new Transaction();
            nuevaTransaction.setMonto(dto.monto());
            nuevaTransaction.setFecha(dto.fecha());
            nuevaTransaction.setDescripcion(dto.descripcion());
            nuevaTransaction.setCategoria(categoria);
            nuevaTransaction.setUser(user);
            nuevaTransaction.setTipo(categoria.getTipo());
            return transactionRepository.save(nuevaTransaction);
        }

        //obtener transacciones de un usuario
        public List<Transaction>obtenerTransaccionesDeUsuario(Long userId){
            return transactionRepository.findByUserId(userId);
        }

        public Transaction actualizarTransaccion(Long transactionId, TransactionRegistroDTO dto, Long userId) {

            Transaction transaction = transactionRepository.findByIdAndUserId(transactionId, userId)
                    .orElseThrow(() -> new RuntimeException("Transaccion no encontrada"));

            Category categoria = categoryRepository.findById(dto.categoriaId())
                    .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

            boolean esDefault = categoria.getUser() == null;
            boolean esCustom = categoria.getUser() != null && categoria.getUser().getId().equals(userId);

            if (!esDefault && !esCustom) {
                throw new RuntimeException("No puedes usar una categoria que no es tuya");
            }

            transaction.setMonto(dto.monto());
            transaction.setFecha(dto.fecha());
            transaction.setDescripcion(dto.descripcion());
            transaction.setCategoria(categoria);
            transaction.setTipo(categoria.getTipo()); // se actualiza junto con la categoria

            return transactionRepository.save(transaction);
}
        public void eliminarTransaccion(Long transactionId, Long userId) {
            Transaction transaction = transactionRepository.findByIdAndUserId(transactionId, userId)
                    .orElseThrow(() -> new RuntimeException("Transaccion no encontrada"));

            transactionRepository.delete(transaction);
}
}
