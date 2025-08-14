
import com.luv2code.InventoryManagement.InventoryManagementApplication;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModularityTest {

    ApplicationModules modules = ApplicationModules.of(InventoryManagementApplication.class);

    @Test
    void shouldVerify() throws Exception {
        modules.verify();
    }
}
