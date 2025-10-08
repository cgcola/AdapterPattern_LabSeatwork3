package adapterPattern;

public class AttendancecSystemAdapter implements SchoolManagementApp {
    private AttendanceSystem attendanceSystem;

    public AttendancecSystemAdapter(AttendanceSystem attendanceSystem) {
        this.attendanceSystem = attendanceSystem;
    }

    @Override
    public String integrateSystem(){
        return gradingSystem.recordGrades();
    }
}
