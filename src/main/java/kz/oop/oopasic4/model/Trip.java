package kz.oop.oopasic4.model;

import java.sql.Date;

public class Trip {
    private int id;
    private int busId;
    private int driverId;
    private int routeId;
    private Date tripDate;

    public Trip(int id, int busId, int driverId, int routeId, Date tripDate) {
        this.id = id;
        this.busId = busId;
        this.driverId = driverId;
        this.routeId = routeId;
        this.tripDate = tripDate;
    }

    public int getId() { return id; }
    public int getBusId() { return busId; }
    public int getDriverId() { return driverId; }
    public int getRouteId() { return routeId; }
    public Date getTripDate() { return tripDate; }
}
