package RedBerylTech_Code;
import java.util.*;

public class PriceOrder {

    static Price priceOrder(List<Line> lines) {

        long gross = 0;
        long discount = 0;

        for (Line l : lines) {
            gross = gross + (long) l.quantity*l.unitCents;
        }

        if (gross >= 10000) {
            discount = gross/10;
        }

        long payable = gross - discount;

        return new Price(gross,discount,payable);
    }

    public static void main(String[] args) {

        List<Line> lines = new ArrayList<>();

        lines.add(new Line(2, 7000));
        lines.add(new Line(1, 3100));

        Price p1 = priceOrder(lines);

        System.out.println("Gross" + p1.gross);
        System.out.println("Discount" + p1.discount);
        System.out.println("Payable" + p1.payable);

       
        assert p.gross == 10100;
        assert p.discount == 1010;
        assert p.payable == 9090;
    }
}



class Line {

    int quantity;
    int unitCents;

    Line(int quantity, int unitCents) {
        this.quantity = quantity;
        this.unitCents = unitCents;
    }
}

class Price {

    final long gross;
    final long discount;
    final long payable;

    Price(long gross, long discount, long payable) {
        this.gross = gross;
        this.discount = discount;
        this.payable = payable;
    }
}

