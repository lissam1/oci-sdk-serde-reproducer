package com.oracle.health.ehrc.organizer.client.model;

import com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel;

public class Practitioner extends ExplicitlySetBmcModel {
    private String id;

    public Practitioner() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
        markPropertyAsExplicitlySet("id");
    }
}
