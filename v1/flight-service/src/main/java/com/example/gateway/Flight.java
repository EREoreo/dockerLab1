package com.example.gateway;

public class Flight {
    private Long id;
    private String flightNumber;
    private String datetime;
    private Long fromAirportId;
    private Long toAirportId;
    private Integer price;
    
    public Flight() {}
    
    public Flight(Long id, String flightNumber, String datetime, Long fromAirportId, Long toAirportId, Integer price) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.datetime = datetime;
        this.fromAirportId = fromAirportId;
        this.toAirportId = toAirportId;
        this.price = price;
    }
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    
    public String getDatetime() { return datetime; }
    public void setDatetime(String datetime) { this.datetime = datetime; }
    
    public Long getFromAirportId() { return fromAirportId; }
    public void setFromAirportId(Long fromAirportId) { this.fromAirportId = fromAirportId; }
    
    public Long getToAirportId() { return toAirportId; }
    public void setToAirportId(Long toAirportId) { this.toAirportId = toAirportId; }
    
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
}