package com.emergencia.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IGenericService<T, ID> {
    T save(T t) throws Exception;
    T update(ID id, T t) throws Exception;
    List<T> findAll() throws Exception;
    T findById(ID id) throws Exception;
    void delete(ID id) throws Exception;
    Page<T> listPage(Pageable pageable) throws Exception;
}
