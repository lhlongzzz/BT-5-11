class Teacher extends Person {
    private String teacherID;
    private String title; // chức danh (VD: TS, PGS, GS, ...)

    public Teacher(String fullName, String email, String teacherID, String title) {
        super(fullName, email);
        this.teacherID = teacherID;
        this.title = title;
    }

    public String getTeacherID() {
        return teacherID;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "Teacher: " + title + " " + fullName + " - ID: " + teacherID + " - Email: " + email;
    }
}