# Integrating Different School Systems into a Unified School Management Application
You are developing a school management application that helps administrators manage various school systems such as attendance, grading, and library management. Each system has different interfaces and methods. To ensure compatibility and seamless integration, you need to create adapters for different systems to allow them to connect to the unified school management application.

<h3><bold>Adaptee Objects:</bold></h3>
    • AttendanceSystem - Represents an attendance tracking system that needs to be integrated. It has the <i>markAttendance()</i> method.
    • GradingSystem - Represents a grading system that requires integration. It has the <i>recordGrades()</i> method.
    • LibrarySystem - Represents a library management system that needs to be integrated. It has the <i>manageBooks()</i> method.

<h3><bold>Target Object:</bold></h3>
    • SchoolManagementApp - Represents a unified school management application with a common interface for integrating systems. It defines the <i>integrateSystem()</i> method as the target method.

<h3><bold>Adapter Objects:</bold></h3>
    • AttendanceSystemAdapter - An adapter for integrating the attendance system into the school management application. It adapts the <i>AttendanceSystem</i> to the <i>SchoolManagementApp</i> interface, translating <i>integrateSystem()</i> to <i>markAttendance()</i>.
    • GradingSystemAdapter - An adapter for integrating the grading system into the school management application. It adapts the <i>GradingSystem to the <i>SchoolManagementApp</i> interface, translating <i>integrateSystem()</i> to <i>recordGrades()</i>.
    • LibrarySystemAdapter - An adapter for integrating the library management system into the school management application. It adapts the <i>LibrarySystem to the <i>SchoolManagementApp</i> interface, translating <i>integrateSystem()</i> to <i>manageBooks()</i>.
