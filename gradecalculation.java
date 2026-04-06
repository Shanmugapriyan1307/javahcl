class gradecalculation {
    public static void main(String[] args) {
        int marks = 85;

        switch (marks / 10) {
            case 10:
                System.out.println("A+ Grade");
                break;

            case 9:
            System.out.println("A Grade");
                break;
            case 8:
                System.out.println("B+ Grade");
                break;

            case 7:
                System.out.println("B Grade");
                break;

            default:
                System.out.println("C");
        }
    }
}