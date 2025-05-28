package org.example.complaintportal.payload;

public class SearchComplaintsRequest {
    private String emailId;
    private String query;

    SearchComplaintsRequest(){}

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }
}
