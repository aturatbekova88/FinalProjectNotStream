package service;

public interface GenericService <T>{

    String add(Long  hospitalId, T t);

    String removeById(Long hospitalId, Long id);

    String updateById(Long hospitalId, Long id, T t);
}
