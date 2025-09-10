package com.khdour;

import javax.sql.DataSource;

import com.google.inject.AbstractModule;

public class twitterModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(DataSource.class).toInstance(DataSourceConfig.getDataSource("jdbc:mysql://localhost:3306/twitter","root","mohammad1234"));
    }
    
}
