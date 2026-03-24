class GovernmentExecutor {

    public static void main(String[] args) {

        Government gov = new Government();

        gov.getExam("UPSC");
        gov.getExam("SSC CGL");
        gov.getExam("SSC CHSL");
        gov.getExam("IBPS PO");
        gov.getExam("IBPS Clerk");
        gov.getExam("RRB NTPC");
        gov.getExam("RRB Group D");
        gov.getExam("NDA");
        gov.getExam("CDS");

        gov.printExams();
    }
}