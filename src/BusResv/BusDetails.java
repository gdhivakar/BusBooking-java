package BusResv;

public class BusDetails {
    private final String busType;
    private int busNo;
    private boolean busAc;
    private int capacity;

    BusDetails(String Gov_Pri, int No, boolean Ac, int cap) {
        busType = Gov_Pri;
        busNo = No;
        busAc = Ac;
        capacity = cap;
    }

    public boolean getBusAc() {
        return busAc;
    }

    public void setBusAc(boolean busAc) {
        this.busAc = busAc;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getBusNo() {
        return busNo;
    }

    public void setBusNo(int busNo) {
        this.busNo = busNo;
    }

    public void display() {
        System.out.println("BusType = " + busType + " | BusNo = " + busNo +
                " | AC = " + busAc + " | Capacity = " + capacity);
    }
}
