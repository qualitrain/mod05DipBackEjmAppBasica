package mx.com.qtx.mod05DipBackEjmAppBasica.web.monitoreo;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class ConfigFiltro {
    @Bean
    public FilterRegistrationBean<FiltroMonitoreoGral> miFiltro() {
        FilterRegistrationBean<FiltroMonitoreoGral> reg = new FilterRegistrationBean<>();
        reg.setFilter(new FiltroMonitoreoGral());
        reg.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return reg;
    }
}
