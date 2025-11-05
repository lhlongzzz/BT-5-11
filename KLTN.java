class KLTN<T extends Student, V extends Person> implements Comparable<KLTN<T, V>> {
    private String thesisTitle;
    private T student;
    private V supervisor;

    public KLTN(String thesisTitle, T student, V supervisor) {
        this.thesisTitle = thesisTitle;
        this.student = student;
        this.supervisor = supervisor;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public T getStudent() {
        return student;
    }

    public V getSupervisor() {
        return supervisor;
    }

    @Override
    public int compareTo(KLTN<T, V> other) {
        return this.thesisTitle.compareToIgnoreCase(other.thesisTitle);
    }

    @Override
    public String toString() {
        return "Thesis: \"" + thesisTitle + "\"\n  " + student + "\n  Supervisor: " + supervisor + "\n";
    }
}