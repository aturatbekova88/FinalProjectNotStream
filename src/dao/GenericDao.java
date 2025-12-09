package dao;

public interface GenericDao <T>{

    String add(Long  hospitalId, T t);

    void removeById(Long hospitalId, Long id);

    String updateById(Long hospitalId, Long id, T t);
}
