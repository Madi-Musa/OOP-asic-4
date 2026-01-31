package kz.oop.oopasic4.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import kz.oop.oopasic4.model.Depot;
import kz.oop.oopasic4.model.Driver;
import kz.oop.oopasic4.model.Route;
import kz.oop.oopasic4.model.Bus;
import kz.oop.oopasic4.model.Commuter;
import kz.oop.oopasic4.model.Trip;
import kz.oop.oopasic4.model.Payment;
import kz.oop.oopasic4.model.Inspector;



public class PTMS2DAO {

    private final Connection conn;

    public PTMS2DAO(Connection conn) {
        this.conn = conn;
    }

    public List<Bus> getAllBuses() throws SQLException {
        List<Bus> buses = new ArrayList<>();

        String sql = "SELECT id, route_number, capacity, depot_id FROM buses";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            buses.add(new Bus(
                    rs.getInt("id"),
                    rs.getString("route_number"),
                    rs.getInt("capacity"),
                    rs.getInt("depot_id")
            ));
        }

        return buses;
    }

    public List<Depot> getAllDepots() throws SQLException {
        List<Depot> depots = new ArrayList<>();

        String sql = "SELECT id, name, location FROM depots";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            depots.add(new Depot(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("location")
            ));
        }
        return depots;
    }

    public List<Driver> getAllDrivers() throws SQLException {
        List<Driver> drivers = new ArrayList<>();

        String sql = "SELECT id, name, experience_years FROM drivers";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            drivers.add(new Driver(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("experience_years")
            ));
        }
        return drivers;
    }

    public List<Route> getAllRoutes() throws SQLException {
        List<Route> routes = new ArrayList<>();

        String sql = "SELECT id, start_point, end_point, distance_km FROM routes";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            routes.add(new Route(
                    rs.getInt("id"),
                    rs.getString("start_point"),
                    rs.getString("end_point"),
                    rs.getInt("distance_km")
            ));
        }
        return routes;
    }

    public List<Commuter> getAllCommuters() throws SQLException {
        List<Commuter> commuters = new ArrayList<>();

        String sql = "SELECT id, name, card_balance FROM commuters";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            commuters.add(new Commuter(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("card_balance")
            ));
        }
        return commuters;
    }

    public List<Trip> getAllTrips() throws SQLException {
        List<Trip> trips = new ArrayList<>();

        String sql = "SELECT id, bus_id, driver_id, route_id, trip_date FROM trips";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            trips.add(new Trip(
                    rs.getInt("id"),
                    rs.getInt("bus_id"),
                    rs.getInt("driver_id"),
                    rs.getInt("route_id"),
                    rs.getDate("trip_date")
            ));
        }
        return trips;
    }

    public List<Payment> getAllPayments() throws SQLException {
        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT id, commuter_id, trip_id, amount, payment_time FROM payments";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            payments.add(new Payment(
                    rs.getInt("id"),
                    rs.getInt("commuter_id"),
                    rs.getInt("trip_id"),
                    rs.getDouble("amount"),
                    rs.getTimestamp("payment_time")
            ));
        }
        return payments;
    }

    public List<Inspector> getAllInspectors() throws SQLException {
        List<Inspector> inspectors = new ArrayList<>();

        String sql = "SELECT id, name, shift FROM inspectors";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            inspectors.add(new Inspector(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("shift")
            ));
        }
        return inspectors;
    }
}