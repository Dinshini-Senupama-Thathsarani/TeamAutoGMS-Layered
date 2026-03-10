package dao;

import java.util.List;

// T = Entity type (e.g. Customer), ID = primary key type (e.g. String or Integer)
public interface CrudDAO<T, ID> extends SuperDAO {
    boolean save(T entity) throws Exception;
    boolean update(T entity) throws Exception;
    boolean delete(ID id) throws Exception;
    T search(ID id) throws Exception;
    List<T> getAll() throws Exception;
}
