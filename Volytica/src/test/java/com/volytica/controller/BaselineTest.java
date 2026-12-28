package com.volytica.controller;

import static org.junit.Assert.*;

import java.lang.reflect.Proxy;
import java.util.Properties;
import org.junit.Test;
import org.springframework.beans.factory.BeanDefinitionStoreException;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.ui.ExtendedModelMap;

import com.volytica.model.storedprocedure.LoginStatistics;
import com.volytica.user.service.UserService;

public class BaselineTest {
    // Resolve only the XML definitions. Never refresh the application or open a connection.
    private DefaultListableBeanFactory dataSources(Properties properties) {
        DefaultListableBeanFactory beans = new DefaultListableBeanFactory();
        new XmlBeanDefinitionReader(beans).loadBeanDefinitions(
            new FileSystemResource("src/main/webapp/WEB-INF/spring-config.xml"));
        PropertySourcesPlaceholderConfigurer resolver = beans.getBean(PropertySourcesPlaceholderConfigurer.class);
        MutablePropertySources sources = new MutablePropertySources();
        sources.addFirst(new PropertiesPropertySource("fixture", properties));
        resolver.setPropertySources(sources);
        resolver.postProcessBeanFactory(beans);
        return beans;
    }

    @Test
    public void reportsCanUseADifferentDatabase() {
        Properties values = new Properties();
        values.setProperty("FHM_DB_URL", "jdbc:stub:app");
        values.setProperty("FHM_REPORT_DB_URL", "jdbc:stub:reports");
        values.setProperty("FHM_DB_USER", "fixture");
        values.setProperty("FHM_DB_PASSWORD", java.util.UUID.randomUUID().toString());
        DefaultListableBeanFactory beans = dataSources(values);
        DriverManagerDataSource app = beans.getBean("sqlServer", DriverManagerDataSource.class);
        DriverManagerDataSource reports = beans.getBean("reportSqlServer", DriverManagerDataSource.class);
        assertEquals("jdbc:stub:app", app.getUrl());
        assertEquals("jdbc:stub:reports", reports.getUrl());
        for (DriverManagerDataSource source : new DriverManagerDataSource[]{app, reports}) {
            assertTrue(values.getProperty("FHM_DB_PASSWORD").equals(source.getPassword()));
            assertTrue("fixture".equals(source.getUsername()));
        }
        values.remove("FHM_DB_PASSWORD");
        assertTrue(assertThrows(BeanDefinitionStoreException.class, () -> dataSources(values))
            .getMessage().contains("FHM_DB_PASSWORD"));
    }

    @Test
    public void loginFailureShowsMessageAndStatistics() {
        LoginStatistics stats = new LoginStatistics();
        LoginController controller = new LoginController();
        controller.user = (UserService)
            Proxy.newProxyInstance(UserService.class.getClassLoader(), new Class[]{UserService.class},
                (proxy, method, args) -> {
                    assertEquals("getLoginScreenStatistics", method.getName());
                    return stats;
                });
        ExtendedModelMap model = new ExtendedModelMap();
        assertEquals("customLogin", controller.loginPage("1", null, model));
        assertSame(stats, model.get("stats"));
        assertTrue(model.containsKey("errorMessge"));
    }
}
