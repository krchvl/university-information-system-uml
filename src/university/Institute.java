package university;

import java.util.ArrayList;
import java.util.List;

public class Institute {

    private String name;
    private String address;
    private Faculty faculty;
    private List<ResearchEmployee> members = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public void addMember(ResearchEmployee employee) {
        if (!members.contains(employee)) {
            members.add(employee);
            employee.attachToInstitute(this);
        }
    }

    public List<ResearchEmployee> getMembers() {
        return members;
    }

    public String getReport() {
        StringBuilder report = new StringBuilder();
        report.append("Отчёт по кафедре: ").append(name).append('\n');
        report.append("Адрес: ").append(address).append('\n');
        report.append("Факультет: ").append(faculty == null ? "не указан" : faculty.getName()).append('\n');
        report.append("Сотрудников: ").append(members.size()).append('\n');

        int totalProjectHours = 0;
        int totalWeeklyLoad = 0;
        for (ResearchEmployee employee : members) {
            totalProjectHours += employee.getTotalProjectHours();
            report.append("  ").append(employee.getName())
                    .append(" (").append(employee.getRole()).append("): проекты ")
                    .append(employee.getTotalProjectHours()).append(" ч");
            if (employee instanceof Lecturer) {
                int weeklyLoad = ((Lecturer) employee).getWeeklyTeachingLoad();
                totalWeeklyLoad += weeklyLoad;
                report.append(", нагрузка ").append(weeklyLoad).append(" ч/нед");
            }
            report.append('\n');
        }
        report.append("Итого часов на проектах: ").append(totalProjectHours).append('\n');
        report.append("Итого учебная нагрузка: ").append(totalWeeklyLoad).append(" ч/нед");
        return report.toString();
    }

    @Override
    public String toString() {
        return name + ", " + address;
    }
}
