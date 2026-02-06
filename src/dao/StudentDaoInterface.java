package dao;

import model.student;

public interface StudentDaoInterface {

    public boolean insertStudent(student s);

    public boolean deleteStudent(int roll);

    public boolean updateStudent(int roll, String update, int ch, student s);

    public void showAllStudent();

    public boolean showStudentById(int rollNo);

}