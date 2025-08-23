class A extends Marks {
    private int mark1, mark2, mark3;

    A(int m1, int m2, int m3) {
        this.mark1 = m1;
        this.mark2 = m2;
        this.mark3 = m3;
    }
    double getPercentage() {
        int total = mark1 + mark2 + mark3;
        return (total / 300.0) * 100;
    }
}
