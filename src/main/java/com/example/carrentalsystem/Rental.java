package com.example.carrentalsystem;

public class Rental {
        private int id;
        private int carId;
        private String customerName;
        private String carName;
        private String rentDate;
        private String returnDate;
        private String status;




        public Rental(int id, int carId, String customerName, String carName, String rentDate, String returnDate, String status) {
            this.id = id;
            this.carId = carId;
            this.customerName = customerName;
            this.carName = carName;
            this.rentDate = rentDate;
            this.returnDate = returnDate;
            this.status = status;
        }


    public int getId() {
        return id;
    }

    public int getCarId() {
        return carId;
    }
    public String getCustomerName() {
        return customerName;
    }

    public String getCarName() {
        return carName;
    }

    public String getRentDate() {
        return rentDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String getStatus() {
        return status;
    }
}
