package com.homestay.dto;

public class DashboardDto {
    private long totalUsers;
    private long totalTourists;
    private long totalHosts;
    private long totalGuides;
    private long totalBookings;
    private long totalHomestays;
    private long pendingListings;
    private long openReports;

    public DashboardDto(long totalUsers, long totalTourists, long totalHosts, long totalGuides,
                        long totalBookings, long totalHomestays, long pendingListings, long openReports) {
        this.totalUsers = totalUsers;
        this.totalTourists = totalTourists;
        this.totalHosts = totalHosts;
        this.totalGuides = totalGuides;
        this.totalBookings = totalBookings;
        this.totalHomestays = totalHomestays;
        this.pendingListings = pendingListings;
        this.openReports = openReports;
    }

    public long getTotalUsers() { return totalUsers; }
    public long getTotalTourists() { return totalTourists; }
    public long getTotalHosts() { return totalHosts; }
    public long getTotalGuides() { return totalGuides; }
    public long getTotalBookings() { return totalBookings; }
    public long getTotalHomestays() { return totalHomestays; }
    public long getPendingListings() { return pendingListings; }
    public long getOpenReports() { return openReports; }
}
