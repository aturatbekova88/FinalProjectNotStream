package serviceImpl;

import dao.DepartmentDao;
import dao.daoImpl.DepartmentDaoImpl;
import models.Department;
import service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    DepartmentDao departmentDao = new DepartmentDaoImpl();

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id не должен быть null или же меньше 0!");
        }

        try {
            List<Department> departments = departmentDao.getAllDepartmentByHospital(id);
            if (departments == null || departments.isEmpty()) {
                System.out.println("в этом Hospital null Departments!");
                return List.of();
            }
            return departments;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public Department findDepartmentByName(Long hospitalId, String name) {
        if (hospitalId == null || hospitalId <= 0) {
            throw new IllegalArgumentException("Id не должен быть null или же меньше 0!");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название Department не может быть null!");
        }

        try {
            Department department = departmentDao.findDepartmentByName(hospitalId, name);
            if (department == null) {
                System.out.println("Department не найден!");
            }
            return department;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return null;
        }
    }

    @Override
    public String add(Long hospitalId, Department department) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (department == null) {
            return "Данные департамента null!";
        }
        try {
            departmentDao.add(hospitalId, department);
            return "Успешно добавлен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public String removeById(Long hospitalId, Long id) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        try {
            departmentDao.removeById(hospitalId, id);
            return "Успешно удален!";
        } catch (Exception e) {
           return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public String updateById(Long hospitalId, Long id, Department department) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (department == null) {
            return "Данные Department не должен быть null!";
        }
        try {
            departmentDao.updateById(hospitalId, id, department);
            return "Успешно обновлен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }
}
