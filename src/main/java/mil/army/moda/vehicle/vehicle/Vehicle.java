package mil.army.moda.vehicle.vehicle;

import jakarta.persistence.*;
import mil.army.moda.vehicle.operator.Operator;

@Entity
public class Vehicle {
    @Id
    @GeneratedValue
    private Long id;

    private String make;
    private String model;
    private int vehicleYear;
    private int mileage;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "operator_id")
    private Operator operator;

    public Vehicle(String make, String model, int vehicleYear, int mileage, Operator operator) {
        this.make = make;
        this.model = model;
        this.vehicleYear = vehicleYear;
        this.mileage = mileage;
        this.operator = operator;
    }

    public Vehicle() {
    }

    public Long getId() {
        return id;
    }

    public Vehicle setId(Long id) {
        this.id = id;
        return this;
    }

    public String getMake() {
        return make;
    }

    public Vehicle setMake(String make) {
        this.make = make;
        return this;
    }

    public String getModel() {
        return model;
    }

    public Vehicle setModel(String model) {
        this.model = model;
        return this;
    }

    public int getVehicleYear() {
        return vehicleYear;
    }

    public Vehicle setVehicleYear(int vehicleYear) {
        this.vehicleYear = vehicleYear;
        return this;
    }

    public int getMileage() {
        return mileage;
    }

    public Vehicle setMileage(int mileage) {
        this.mileage = mileage;
        return this;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }
}
