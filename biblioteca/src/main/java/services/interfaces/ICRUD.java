package services.interfaces;

import java.util.List;

public interface ICRUD { // 4 usages 1 implementation
    <T> List<T> getAll(String nameQuery, Class<T> clazz); // 1 usage 1 implementation

    <T> void insert(T entity); // 1 usage 1 implementation

    <T> void update(T entity); // no usages 1 implementation

    <T> void delete(T entity); // no usages 1 implementation

    <T> T findById(Integer id, Class<T> clazz); // no usages 1 implementation
}