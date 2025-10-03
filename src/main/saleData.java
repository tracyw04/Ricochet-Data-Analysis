package main;

public class saleData {
    private String item;
    private int soldDate;
    private double amount;
    private int indexOfItem = 0;
    private int indexOfSoldDate = 7;
    private int indexOfAmount = 8;

    public saleData() {

    }

    // based off number, it will add either item, soldDate or amount
    // indexes are based off csv
    public void addData(int i, String data) {
        if (data == null) {
            return;
        }
        if (i == indexOfItem) {
            data = cleanString(data);
            this.item = data;
        } else if (i == indexOfSoldDate) {
            this.soldDate = cleanDate(data);
        } else if (i == indexOfAmount) {
            this.amount = Double.parseDouble(data.trim());
        }
    }

    private int cleanDate(String data) {
        String cleaned = data.replace("-","");
        return Integer.parseInt(cleaned);

    }

    private String cleanString(String data) {
        data.trim();
        int dashIndex = data.indexOf('-');
        data = data.substring(0, dashIndex);
        return data;
    }

    public String getItem() {
        return this.item;
    }

    public Integer getsoldDate() {
        return this.soldDate;
    }

    public double getamount() {
        return this.amount;
    }
}
