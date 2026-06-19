package com.oracle.health.ehrc.organizer;

import com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider;
import com.oracle.bmc.circuitbreaker.CircuitBreakerConfiguration;
import com.oracle.bmc.common.RegionalClientBuilder;
import com.oracle.bmc.http.internal.BaseSyncClient;
import com.oracle.health.ehrc.organizer.client.requests.GetPractitionerRequest;
import com.oracle.health.ehrc.organizer.client.responses.GetPractitionerResponse;

public class OrganizerClient extends BaseSyncClient {

    protected OrganizerClient(Builder builder, AbstractAuthenticationDetailsProvider authDetailsProvider) {
        super(builder, authDetailsProvider, (CircuitBreakerConfiguration) null);
    }

    public static Builder builder() {
        return new Builder();
    }

    public GetPractitionerResponse getPractitioner(GetPractitionerRequest request) {
        return null;
    }

    public static class Builder extends RegionalClientBuilder<Builder, OrganizerClient> {

        public Builder() {
            super(null);
        }

        @Override
        public OrganizerClient build(AbstractAuthenticationDetailsProvider authDetailsProvider) {
            return new OrganizerClient(this, authDetailsProvider);
        }
    }
}
