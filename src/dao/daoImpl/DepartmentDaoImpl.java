package dao.daoImpl;

import base.Database;
import base.GenId;
import dao.DepartmentDao;
import models.Department;
import models.Hospital;

import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao {

    @Override
    public String add(Long hospitalId, Department department) {
        for(Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(hospitalId)){
                Long newId = GenId.getDepartmentId(hospitalId);
                department.setId(newId);
                hospital.getDepartments().add(department);

            }
        }
        return "Успешно добавлен!";
    }

    @Override
    public void removeById(Long hospitalId, Long id) {
        for (Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(hospitalId)){
                hospital.getDepartments().removeIf(department -> department.getId().equals(id));
            }
        }
    }

    @Override
    public String updateById(Long hospitalId, Long id, Department newdepartment) {
        for(Hospital hospital : Database.hospitals){
            if(hospital.getId().equals(hospitalId)){
                for(Department department1 : hospital.getDepartments()){
                    if(department1.getId().equals(id)){
                        department1.setDepartmentName(newdepartment.getDepartmentName());
                    }
                }
            }
        }
        return "Успешно обнавлен!";
    }

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        for (Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(id)){
                return hospital.getDepartments();
            }
        }
        return null;
    }

    @Override
    public Department findDepartmentByName(Long hospitalId, String name) {
        for (Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(hospitalId)){
                for (Department department : hospital.getDepartments()){
                    if(department.getDepartmentName().equalsIgnoreCase(name)){
                        return department;
                    }
                }
            }
        }
        return null;

    }
}
