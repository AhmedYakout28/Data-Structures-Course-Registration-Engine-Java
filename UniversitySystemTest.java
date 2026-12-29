public class UniversitySystemTest {
    public static void main(String[] args) {
        UniversitySystem system = new UniversitySystem();
        // test add student
       system.addStudent(2);
       system.addStudent(0);
       system.addStudent(1);
       system.addStudent(4);

       // test add course
       system.addCourse(1);
       system.addCourse(2);
       system.addCourse(4);
       system.addCourse(5);
       system.addCourse(6);
       system.addCourse(6);
       system.addCourse(7);

       // test remove student
       system.removeStudent(3);

       // test remove course
       system.removeCourse(7);

       // test enroll student
       system.enrollStudent(2, 1);
       system.enrollStudent(2, 2);
       system.enrollStudent(2, 4);
       system.enrollStudent(2, 5);
       system.enrollStudent(2, 6);
       system.enrollStudent(2, 6);
       system.enrollStudent(2, 88);

       // test remove enrollment
       system.removeEnrollment(2, 4);

       // test list course by student
       system.listCoursesByStudent(2);

       // test list student by course
       system.listStudentsByCourse(2);

       // test sort course by id
       system.sortCoursesByID(2);

       // test sort student by id
       system.sortStudentsByID(2);

       // test undo
      system.undo();

      // test redo
      system.redo();
       
    }}