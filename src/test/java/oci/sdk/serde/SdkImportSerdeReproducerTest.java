package oci.sdk.serde;

import com.oracle.health.ehrc.organizer.client.model.Practitioner;
import io.micronaut.core.beans.BeanIntrospector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SdkImportSerdeReproducerTest {

    @Test
    void sdkImportShouldGeneratePractitionerIntrospection() {
        assertTrue(
            BeanIntrospector.SHARED.findIntrospection(Practitioner.class).isPresent(),
            "@SdkImport(OrganizerClient.class) should generate an introspection for com.oracle.health.ehrc.organizer.client.model.Practitioner"
        );
    }
}
