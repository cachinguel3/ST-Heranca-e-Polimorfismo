public non-sealed class Salesman extends Employee{

    private double porcentPerSold;

    public Salesman(String code,
                    String name,
                    String adress,
                    int age,
                    double salary,
                    double porcentPerSold) {
        super(code, name, adress, age, salary);
        this.porcentPerSold = porcentPerSold;
    }


    @Override
    public String getCode() {
        return "SL" + super.getCode();
    }

    public Salesman(){
        super();
    }

    public double getPorcentPerSold() {
        return porcentPerSold;
    }

    public void setPorcentPerSold(double porcentPerSold) {
        this.porcentPerSold = porcentPerSold;
    }
}
