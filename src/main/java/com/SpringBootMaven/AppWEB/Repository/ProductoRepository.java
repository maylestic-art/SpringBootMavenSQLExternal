package com.SpringBootMaven.AppWEB.Repository;

// 	Se comunica con MySQL mediante JPA.

/*
 * Al extender JpaRepository, Spring nos proporciona automáticamente métodos para realizar operaciones CRUD.
Método	Operación
save()	Guardar o actualizar
findAll()	Buscar todos
findById()	Buscar por ID
deleteById()	Eliminar por ID
count()	Contar registros
 */

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringBootMaven.AppWEB.model.Producto;

public interface ProductoRepository
        extends JpaRepository<Producto, Long> {

}