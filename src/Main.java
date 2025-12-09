import base.GenId;
import enums.Gender;
import models.Department;
import models.Doctor;
import models.Hospital;
import models.Patient;
import service.DepartmentService;
import service.DoctorService;
import service.HospitalService;
import service.PatientService;
import serviceImpl.DepartmentServiceImpl;
import serviceImpl.DoctorServiceImpl;
import serviceImpl.HospitalServiceImpl;
import serviceImpl.PatientServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HospitalService hospitalService = new HospitalServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        DoctorService doctorService = new DoctorServiceImpl();
        PatientService patientService = new PatientServiceImpl();

        boolean isTrue = true;

        while (isTrue) {
            System.out.println("""
                    \n=== Menu ===
                    1. Hospital
                    2. Department
                    3. Doctor
                    4. Patient
                    5. Exit
                    """);
            System.out.print("Введите свой выбор: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> {
                    boolean isTrue1 = true;
                    while (isTrue1) {
                        System.out.println("""
                                \n=== Hospital menu ===
                                1. Add hospital
                                2. Find hospital by ID
                                3. Get all hospitals
                                4. Get all patients from hospital
                                5. Delete hospital
                                6. Get hospitals by address
                                7. Exit
                                """);
                        System.out.print("Введите свой выбор: ");
                        String choice1 = scanner.nextLine();

                        switch (choice1) {
                            case "1" -> {
                                System.out.print("Название: ");
                                String name = safeString();
                                System.out.print("Адрес: ");
                                String address = safeString();
                                Hospital h = new Hospital(
                                        GenId.getHospitalId(),
                                        name, address,
                                        new ArrayList<>(),
                                        new ArrayList<>(),
                                        new ArrayList<>()
                                );
                                System.out.println(hospitalService.addHospital(h));
                            }
                            case "2" -> {
                                System.out.print("Введите Id: ");
                                Long id = safeLong();
                                System.out.println(hospitalService.findHospitalById(id));
                            }
                            case "3" -> {
                                System.out.println(hospitalService.getAllHospital());
                            }
                            case "4" -> {
                                System.out.print("Id больницы: ");
                                Long id = safeLong();
                                System.out.println(hospitalService.getAllPatientFromHospital(id));
                            }
                            case "5" -> {
                                System.out.print("Введите Id: ");
                                Long id = safeLong();
                                System.out.println(hospitalService.deleteHospitalById(id));
                            }
                            case "6" -> {
                                System.out.print("Введите адрес: ");
                                String a = safeString();
                                System.out.println(hospitalService.getAllHospitalByAddress(a));
                            }

                            case "7" -> isTrue1 = false;
                            default -> System.out.println("Неверный выбор!");
                        }
                    }
                }


                case "2" -> {
                    boolean isTrue1 = true;
                    while (isTrue1) {
                        System.out.println("""
                                \n=== Department menu ===
                                1. Add department
                                2. Remove department
                                3. Update department
                                4. Get all departments by hospital
                                5. Find department by name
                                6. Exit
                                """);
                        System.out.print("Введите свой выбор: ");
                        String choice1 = scanner.nextLine();

                        switch (choice1) {
                            case "1" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Название отдела: ");
                                String name = safeString();
                                Department d = new Department(null, name, new ArrayList<>());
                                System.out.println(departmentService.add(hid, d));
                            }
                            case "2" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Department Id: ");
                                Long did = safeLong();
                                System.out.println(departmentService.removeById(hid, did));
                            }
                            case "3" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Department Id: ");
                                Long did = safeLong();
                                System.out.print("Новое имя: ");
                                String n = safeString();
                                Department d = new Department();
                                d.setDepartmentName(n);
                                System.out.println(departmentService.updateById(hid, did, d));
                            }
                            case "4" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.println(departmentService.getAllDepartmentByHospital(hid));
                            }
                            case "5" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Название: ");
                                String name = safeString();
                                System.out.println(departmentService.findDepartmentByName(hid, name));
                            }
                            case "6" -> isTrue1 = false;

                            default -> System.out.println("Неверный выбор!");
                        }
                    }
                }


                case "3" -> {
                    boolean isTrue1 = true;

                    while (isTrue1) {
                        System.out.println("""
                                \n=== Doctor menu ===
                                1. Add doctor
                                2. Remove doctor
                                3. Update doctor
                                4. Find doctor by ID
                                5. Assign doctor to department
                                6. Get doctors by hospital
                                7. Get doctors by department
                                8. Exit
                                """);
                        System.out.print("Введите свой выбор: ");
                        String choice1 = scanner.nextLine();

                        switch (choice1) {
                            case "1" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();

                                System.out.print("Имя: ");
                                String fn = safeString();
                                System.out.print("Фамилия: ");
                                String ln = safeString();
                                System.out.print("Пол: ");
                                Gender g = safeGender();
                                System.out.print("Опыт: ");
                                int exp = safeInt();

                                Doctor d = new Doctor(null, fn, ln, g, exp);
                                System.out.println(doctorService.add(hid, d));
                            }
                            case "2" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Doctor Id: ");
                                Long did = safeLong();
                                System.out.println(doctorService.removeById(hid, did));
                            }
                            case "3" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Doctor Id: ");
                                Long did = safeLong();
                                System.out.print("Имя: ");
                                String fn = safeString();
                                System.out.print("Фамилия: ");
                                String ln = safeString();
                                System.out.print("Пол: ");
                                Gender g = safeGender();
                                System.out.print("Опыт: ");
                                int exp = safeInt();

                                Doctor d = new Doctor(null, fn, ln, g, exp);
                                System.out.println(doctorService.updateById(hid, did, d));
                            }
                            case "4" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Doctor Id: ");
                                Long did = safeLong();
                                System.out.println(doctorService.findDoctorById(hid, did));
                            }
                            case "5" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Department Id: ");
                                Long did = safeLong();
                                System.out.print("Количество докторов: ");
                                int count = safeInt();
                                List<Long> ids = new ArrayList<>();
                                for (int i = 0; i < count; i++) {
                                    System.out.print("Doctor Id: ");
                                    ids.add(safeLong());
                                }
                                System.out.println(doctorService.assignDoctorToDepartment(hid, did, ids));
                            }
                            case "6" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.println(doctorService.getAllDoctorsByHospitalId(hid));
                            }
                            case "7" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Department Id: ");
                                Long did = safeLong();
                                System.out.println(doctorService.getAllDoctorsByDepartmentId(hid, did));
                            }
                            case "8" -> isTrue1 = false;
                            default -> System.out.println("Неверный выбор!");
                        }
                    }
                }


                case "4" -> {
                    boolean isTrue1 = true;

                    while (isTrue1) {
                        System.out.println("""
                                \n=== Patient menu ===
                                1. Add patient
                                2. Add multiple patients
                                3. Get patient by ID
                                4. Get patient by age
                                5. Sort patients by age
                                6. Exit
                                """);
                        System.out.print("Введите свой выбор: ");
                        String choice1 = scanner.nextLine();

                        switch (choice1) {
                            case "1" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Имя: ");
                                String fn = safeString();
                                System.out.print("Фамилия: ");
                                String ln = safeString();
                                System.out.print("Возраст: ");
                                int age = safeInt();
                                System.out.print("Пол: ");
                                Gender g = safeGender();

                                Patient p = new Patient(0L, fn, ln, age, g);
                                System.out.println(patientService.addPatientsToHospital(hid, List.of(p)));
                            }
                            case "2" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.println("Сколько?");
                                int count = safeInt();
                                List<Patient> ps = new ArrayList<>();

                                for (int i = 0; i < count; i++) {
                                    System.out.print("Имя: ");
                                    String fn = safeString();
                                    System.out.print("Фамилия: ");
                                    String ln = safeString();
                                    System.out.print("Возраст: ");
                                    int age = safeInt();
                                    System.out.print("Пол: ");
                                    Gender g = safeGender();

                                    ps.add(new Patient(null, fn, ln, age, g));
                                }
                                System.out.println(patientService.addPatientsToHospital(hid, ps));
                            }
                            case "3" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Patient Id: ");
                                Long pid = safeLong();
                                System.out.println(patientService.getPatientById(hid, pid));
                            }
                            case "4" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("Возраст: ");
                                int age = safeInt();
                                System.out.println(patientService.getPatientByAge(hid, age));
                            }
                            case "5" -> {
                                System.out.print("Hospital Id: ");
                                Long hid = safeLong();
                                System.out.print("asc/desc: ");
                                String sort = safeString();
                                System.out.println(patientService.sortPatientsByAge(hid, sort));
                            }
                            case "6" -> isTrue1 = false;
                            default -> System.out.println("Неверный выбор!");
                        }
                    }
                }

                case "5" -> isTrue = false;
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    public static Scanner scanner = new Scanner(System.in);

    public static Long safeLong() {

        while (true) {
            try {
                return Long.parseLong(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Введите корректный ID (Long)!");
            }
        }
    }

    public static int safeInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Введите корректное число!");
            }
        }
    }

    public static String safeString() {
        while (true) {
            String s = scanner.nextLine();
            if (!s.isBlank()) return s;
            System.out.println("Поле не может быть пустым!");
        }
    }

    public static Gender safeGender() {
        while (true) {
            try {
                return Gender.valueOf(scanner.nextLine().toUpperCase());
            } catch (Exception e) {
                System.out.println("Введите MALE / FEMALE!");
            }
        }
    }
}