class Government {

    String competitiveExamNames[] = new String[9];
    int index;

    public boolean getExam(String exam) {
        boolean isAdded = false;

        if (exam != null && !exam.isEmpty()) {
            competitiveExamNames[index] = exam;
            index++;
            isAdded = true;
        } else {
            System.out.println(exam + " invalid");
        }

        return isAdded;
    }

    public void printExams() {
        for (String e : competitiveExamNames) {
            System.out.println("Exam name is: " + e);
        }
    }
}

