package app.oengus.configuration;

import net.oengus.isocodes.IsoCodesFactory;
import net.oengus.isocodes.database.adapter.impl.DebianISOCodesAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ISOBeans {
    @Bean
    public IsoCodesFactory isoCodes() {
        return new IsoCodesFactory(new DebianISOCodesAdapter());
    }
}
