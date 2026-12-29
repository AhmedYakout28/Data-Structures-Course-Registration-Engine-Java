
import java.util.Stack;

class UniversitySystem {
    private Student studentsHead;
    private Course coursesHead;
    private Student lastStudentAdded;
    private Course lastCourseAdded;
    private Stack <String> undoStack = new Stack<>();
    private Stack <String> redoStack = new Stack<>();
public UniversitySystem() {
        studentsHead = null;
        coursesHead = null;
        lastStudentAdded = null;
        lastCourseAdded = null;
    }
public void addStudent(int id ) {
        if (findStudent(id) != null) {
            System.out.println("Student " + id + " already exists");
            return;
        }
        Student newStudent = new Student(id);
        newStudent.setNext(studentsHead);
        studentsHead = newStudent;
        lastStudentAdded = newStudent;
        System.out.println("Added student " + id);

        // undo and redo
            undoStack.push("addStudent " + id);
            redoStack.clear();
    }
public void addStudentForUndoAndRedo(int id ) {
        if (findStudent(id) != null) {
            System.out.println("Student " + id + " already exists");
            return;
        }
        Student newStudent = new Student(id);
        newStudent.setNext(studentsHead);
        studentsHead = newStudent;
        lastStudentAdded = newStudent;
        System.out.println("Added student " + id);
    }
public void removeStudent(int id) {
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student " + id + " not found");
            return;
        }
        CourseNode courseNode = student.getRegisteredCourses();
        while (courseNode != null) {
            removeEnrollmentInternal(id, courseNode.getCourse().getId());
            courseNode = courseNode.getNext();
        }
        Student prev = null;
        Student current = studentsHead;
        while (current != null && current.getId() != id) {
            prev = current;
            current = current.getNext();
        }
       if (current != null) {
        if (prev == null) {
            studentsHead = current.getNext();
        } else {
            prev.setNext(current.getNext());
        }
        if (lastStudentAdded != null && lastStudentAdded.getId() == id) {
            lastStudentAdded = null;
        }
        System.out.println("Removed student " + id);
        
        // undo and redo
        undoStack.push("removeStudent " + id);
        redoStack.clear();
       } else {
        System.out.println("Student with ID " + id + " not found!");
       }
    }
public void removeStudentForUndoAndRedo(int id) {
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student " + id + " not found");
            return;
        }
        CourseNode courseNode = student.getRegisteredCourses();
        while (courseNode != null) {
            removeEnrollmentInternal(id, courseNode.getCourse().getId());
            courseNode = courseNode.getNext();
        }
        Student prev = null;
        Student current = studentsHead;
        while (current != null && current.getId() != id) {
            prev = current;
            current = current.getNext();
        }
       if (current != null) {
        if (prev == null) {
            studentsHead = current.getNext();
        } else {
            prev.setNext(current.getNext());
        }
        if (lastStudentAdded != null && lastStudentAdded.getId() == id) {
            lastStudentAdded = null;
        }
        System.out.println("Removed student " + id);
        
       }
    }
public void addCourse(int id) {
        if (findCourse(id) != null) {
            System.out.println("Course " + id + " already exists");
            return;
        }
        Course newCourse = new Course(id);
        newCourse.setNext(coursesHead);
        coursesHead = newCourse;
        lastCourseAdded = newCourse;
        System.out.println("Added course " + id);

        // undo and redo 
        undoStack.push("addCourse " + id);
        redoStack.clear();
    }
public void addCourseForUndoAndRedo(int id) {
        if (findCourse(id) != null) {
            System.out.println("Course " + id + " already exists");
            return;
        }
        Course newCourse = new Course(id);
        newCourse.setNext(coursesHead);
        coursesHead = newCourse;
        lastCourseAdded = newCourse;
        System.out.println("Added course " + id);
    }
public void removeCourse(int id) {
        Course course = findCourse(id);
        if (course == null) {
            System.out.println("Course " + id + " not found");
            return;
        }
        StudentNode studentNode = course.getEnrolledStudents();
        while (studentNode != null) {
            removeEnrollmentInternal(studentNode.getStudent().getId(), id);
            studentNode = studentNode.getNext();
        }
        Course prev = null;
        Course current = coursesHead;
        while (current != null && current.getId() != id) {
            prev = current;
            current = current.getNext();
        }
        if (current != null) {
            if (prev == null) {
                coursesHead = current.getNext();
            } else {
                prev.setNext(current.getNext());
            }
        }
        
        if (lastCourseAdded != null && lastCourseAdded.getId() == id) {
            lastCourseAdded = null;
        }
        System.out.println("Removed course " + id);

        // undo and redo
        undoStack.push("removeCourse " + id);
        redoStack.clear();
    }
public void removeCourseForUndoAndRedo(int id) {
        Course course = findCourse(id);
        if (course == null) {
            System.out.println("Course " + id + " not found");
            return;
        }
        StudentNode studentNode = course.getEnrolledStudents();
        while (studentNode != null) {
            removeEnrollmentInternal(studentNode.getStudent().getId(), id);
            studentNode = studentNode.getNext();
        }
        Course prev = null;
        Course current = coursesHead;
        while (current != null && current.getId() != id) {
            prev = current;
            current = current.getNext();
        }
        if (current != null) {
            if (prev == null) {
                coursesHead = current.getNext();
            } else {
                prev.setNext(current.getNext());
            }
        }
        
        if (lastCourseAdded != null && lastCourseAdded.getId() == id) {
            lastCourseAdded = null;
        }
        System.out.println("Removed course " + id);
    }
public void enrollStudent( int studentID, int courseID) {
        if (enrollWithConstraints(studentID, courseID)) {
            System.out.println("Enrolled student " + studentID + " in course " + courseID);
            undoStack.push("enroll " + studentID + " " + courseID);
            redoStack.clear();
        }
    }
public void removeEnrollment(int studentID, int courseID) {
        if (removeWithConstraints(studentID, courseID)) {
            System.out.println("Removed student " + studentID + " from course " + courseID);
            undoStack.push("removeEnrollment " + studentID + " " + courseID);
            redoStack.clear();
        }
       
    }
private Student findStudent(int id) {
        Student current = studentsHead;
        while (current != null) {
            if (current.getId() == id) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }
private Course findCourse(int id) {
        Course current = coursesHead;
        while (current != null) {
            if (current.getId() == id) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }
private boolean isEnrolled(Student student, Course course) {
        CourseNode current = student.getRegisteredCourses();
        while (current != null) {
            if (current.getCourse().getId() == course.getId()) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
private boolean enrollWithConstraints(int studentID, int courseID) {
        Student student = findStudent(studentID);
        Course course = findCourse(courseID);
        
        if (student == null && course == null) {
            System.out.println("Both student " + studentID + " and course " + courseID + " not found");
            return false;
        }
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return false;
        }
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return false;
        }
        if (isEnrolled(student, course)) {
            System.out.println("Student " + studentID + " is already enrolled in course " + courseID);
            return false;
        }
        if (student.countCourses() >= 7) {
            System.out.println("Cannot enroll student " + studentID + " - maximum courses reached (7)");
            return false;
        }
        if (course.countStudents() >= 30) {
            System.out.println("Cannot enroll student " + studentID + " - course " + courseID + " is full (30 students)");
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }
    // to enroll without conditions
private boolean enrollWithConstraintsForUndoAndRedo(int studentID, int courseID) {
        Student student = findStudent(studentID);
        Course course = findCourse(courseID);
        
        if (student == null && course == null) {
            System.out.println("Both student " + studentID + " and course " + courseID + " not found");
            return false;
        }
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return false;
        }
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return false;
        }
        if (isEnrolled(student, course)) {
            System.out.println("Student " + studentID + " is already enrolled in course " + courseID);
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }
private boolean removeWithConstraints(int studentID, int courseID) {
        Student student = findStudent(studentID);
        Course course = findCourse(courseID);
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return false;
        }
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return false;
        }
        if (!isEnrolled(student, course)) {
            System.out.println("Student " + studentID + " is not enrolled in course " + courseID);
            return false;
        }
        if (student.countCourses() <= 2) {
            System.out.println("Cannot remove enrollment - student " + studentID + " would have less than 2 courses");
            return false;
        }
        if (course.countStudents() <= 20) {
            System.out.println("Cannot remove enrollment - course " + courseID + " would have less than 20 students");
            return false;
        }
        student.removeCourse(courseID);
        course.removeStudent(studentID);
        return true;
    }
    // to remove enrollment without conditions
private boolean removeWithConstraintsForUndoAndRedo(int studentID, int courseID) {
        Student student = findStudent(studentID);
        Course course = findCourse(courseID);
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return false;
        }
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return false;
        }
        if (!isEnrolled(student, course)) {
            System.out.println("Student " + studentID + " is not enrolled in course " + courseID);
            return false;
        }
        student.removeCourse(courseID);
        course.removeStudent(studentID);
        return true;
    }
private boolean removeEnrollmentInternal(int studentID, int courseID) {
        Student student = findStudent(studentID);
        Course course = findCourse(courseID);
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return false;
        }
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return false;
        }
        if (!isEnrolled(student, course)) {
            System.out.println("Student " + studentID + " is not enrolled in course " + courseID);
            return false;
        }
        student.removeCourse(courseID);
        course.removeStudent(studentID);
        return true;
    }
// Merge sort
    private CourseNode sortCourses(CourseNode head) {
        if (head == null || head.getNext() == null) {
            return head;
        }
// Initialize pointers
        CourseNode outer = head;
        CourseNode inner = head;
        CourseNode prevInner = null;
// Find midpoint using inner and outer pointers
        while (outer != null && outer.getNext() != null) {
            prevInner = inner;
            inner = inner.getNext();
            outer = outer.getNext().getNext();
        }
// Split the list
        if (prevInner != null) {
            prevInner.setNext(null);
        }
// Recursively sort both halves
        CourseNode firstHalf = sortCourses(head);
        CourseNode secondHalf = sortCourses(inner);
// Merge the sorted halves
        return mergeCourseLists(firstHalf, secondHalf);
    }
private CourseNode mergeCourseLists(CourseNode list1, CourseNode list2) {
// Base cases
        if (list1 == null) return list2;
        if (list2 == null) return list1;
// Choose the smaller element
        if (list1.getCourse().getId() <= list2.getCourse().getId()) {
            list1.setNext(mergeCourseLists(list1.getNext(), list2));
            return list1;
        } else {
            list2.setNext(mergeCourseLists(list1, list2.getNext()));
            return list2;
        }
    }
// Merge sort 
    private StudentNode sortStudents(StudentNode head) {
        if (head == null || head.getNext() == null) {
            return head;
        }
// Initialize pointers
        StudentNode outer = head;
        StudentNode inner = head;
        StudentNode prevInner = null;
// Find midpoint using inner and outer pointers
        while (outer != null && outer.getNext() != null) {
            prevInner = inner;
            inner = inner.getNext();
            outer = outer.getNext().getNext();
        }
// Split the list
        if (prevInner != null) {
            prevInner.setNext(null);
        }
// Recursively sort both halves
        StudentNode firstHalf = sortStudents(head);
        StudentNode secondHalf = sortStudents(inner);
// Merge the sorted halves
        return mergeStudentLists(firstHalf, secondHalf);
    }
private StudentNode mergeStudentLists(StudentNode list1, StudentNode list2) {
// Base cases
        if (list1 == null) return list2;
        if (list2 == null) return list1;
// Choose the smaller element
        if (list1.getStudent().getId() <= list2.getStudent().getId()) {
            list1.setNext(mergeStudentLists(list1.getNext(), list2));
            return list1;
        } else {
            list2.setNext(mergeStudentLists(list1, list2.getNext()));
            return list2;
        }
    }
public void listCoursesByStudent(int studentID) {
        Student student = findStudent(studentID);
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return;
        }
        if (coursesHead == null) {
            System.out.println("The courses list is empty!");
            return;
        }
        System.out.print("Courses for student " + studentID + ": ");
        CourseNode current = student.getRegisteredCourses();
        while (current != null) {
            System.out.print(current.getCourse().getId() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
public void listStudentsByCourse(int courseID) {
        Course course = findCourse(courseID);
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return;
        }
        if (studentsHead == null) {
            System.out.println("The students list is empty!");
            return;
        }
        System.out.print("Students in course " + courseID + ": ");
        StudentNode current = course.getEnrolledStudents();
        while (current != null) {
            System.out.print(current.getStudent().getId() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
public void sortStudentsByID(int courseID) {
        Course course = findCourse(courseID);
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return;
        }
        StudentNode sorted = sortStudents(course.getEnrolledStudents());
        course.setEnrolledStudents(sorted);
        System.out.println("Students in course " + courseID + " sorted by ID");
    }
public void sortCoursesByID(int studentID) {
        Student student = findStudent(studentID);
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return;
        }
        CourseNode sorted = sortCourses(student.getRegisteredCourses());
        student.setRegisteredCourses(sorted);
        System.out.println("Courses for student " + studentID + " sorted by ID");
    }
public boolean isfullCourse(int courseID) {
        Course course = findCourse(courseID);
        if (course == null) {
            System.out.println("Course " + courseID + " not found");
            return false;
        }
        return course.countStudents() >= 30;
    }
public boolean isnormalstudent(int studentID) {
        Student student = findStudent(studentID);
        if (student == null) {
            System.out.println("Student " + studentID + " not found");
            return false;
        }
        int count = student.countCourses();
        return count >= 2 && count <= 7;
    }
    public int getLastStudentAdded() {
        if (lastStudentAdded != null) {
            return lastStudentAdded.getId();
        } else {
            return -1;
        }
    }
public int getLastCourseAdded() {
        if (lastCourseAdded != null) {
            return lastCourseAdded.getId();
        } else {
            return -1;
        }
    }

    // undo and redo
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
    
        String command = undoStack.pop();
        String[] parts = command.split(" ");
        String action = parts[0];
    
        switch (action) {
            case "addStudent" -> {
                int id = Integer.parseInt(parts[1]);
                removeStudentForUndoAndRedo(id);
                redoStack.push("addStudent " + id);
            }
            case "removeStudent" -> {
                int id = Integer.parseInt(parts[1]);
                addStudentForUndoAndRedo(id);
                redoStack.push("removeStudent " + id);
            }
            case "addCourse" -> {
                int id = Integer.parseInt(parts[1]);
                removeCourseForUndoAndRedo(id);
                redoStack.push("addCourse " + id);
            }
            case "removeCourse" -> {
                int id = Integer.parseInt(parts[1]);
                addCourseForUndoAndRedo(id);
                redoStack.push("removeCourse " + id);
            }
            case "enroll" -> {
                int studentId = Integer.parseInt(parts[1]);
                int courseId = Integer.parseInt(parts[2]);
                    if (removeWithConstraintsForUndoAndRedo(studentId, courseId)) {
                        System.out.println("Removed student " + studentId + " from course " + courseId);
                    }
                   
                
                redoStack.push("enroll " + studentId + " " + courseId);
            }
            case "removeEnrollment" -> {
                int studentId = Integer.parseInt(parts[1]);
                int courseId = Integer.parseInt(parts[2]);
                if (enrollWithConstraintsForUndoAndRedo(studentId, courseId)) {
                    System.out.println("Enrolled student " + studentId + " in course " + courseId);
                }
                redoStack.push("removeEnrollment " + studentId + " " + courseId);
            }
            default -> System.out.println("Unknown command: " + command);
        }
    }
    
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
    
        String command = redoStack.pop();
        String[] parts = command.split(" ");
        String action = parts[0];
    
        switch (action) {
            case "addStudent" -> {
                int id = Integer.parseInt(parts[1]);
                addStudentForUndoAndRedo(id);
                undoStack.push("addStudent " + id);
            }
            case "removeStudent" -> {
                int id = Integer.parseInt(parts[1]);
                removeStudentForUndoAndRedo(id);
                undoStack.push("removeStudent " + id);
            }
            case "addCourse" -> {
                int id = Integer.parseInt(parts[1]);
                addCourseForUndoAndRedo(id);
                undoStack.push("addCourse " + id);
            }
            case "removeCourse" -> {
                int id = Integer.parseInt(parts[1]);
                removeCourseForUndoAndRedo(id);
                undoStack.push("removeCourse " + id);
            }
            case "enroll" -> {
                int studentId = Integer.parseInt(parts[1]);
                int courseId = Integer.parseInt(parts[2]);
                if (enrollWithConstraintsForUndoAndRedo(studentId, courseId)) {
                    System.out.println("Enrolled student " + studentId + " in course " + courseId);
                }
                undoStack.push("enroll " + studentId + " " + courseId);
            }
            case "removeEnrollment" -> {
                int studentId = Integer.parseInt(parts[1]);
                int courseId = Integer.parseInt(parts[2]);
                if (removeWithConstraintsForUndoAndRedo(studentId, courseId)) {
                    System.out.println("Removed student " + studentId + " from course " + courseId);
                }
                undoStack.push("removeEnrollment " + studentId + " " + courseId);
            }
            default -> System.out.println("Unknown command: " + command);
        }
    }
    
    
}    