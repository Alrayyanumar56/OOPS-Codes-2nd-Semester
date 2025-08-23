
public class B extends Marks{
	private int mark1, mark2, mark3, mark4;

    B(int m1, int m2, int m3, int m4) {
        this.mark1 = m1;
        this.mark2 = m2;
        this.mark3 = m3;
        this.mark4 = m4;
    }

    double getPercentage() {
        int total = mark1 + mark2 + mark3 + mark4;
        return (total / 400.0) * 100;
    }
}

