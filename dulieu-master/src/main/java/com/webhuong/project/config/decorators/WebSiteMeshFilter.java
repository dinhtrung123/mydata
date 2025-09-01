package com.webhuong.project.config.decorators;

import org.sitemesh.builder.SiteMeshFilterBuilder;
import org.sitemesh.config.ConfigurableSiteMeshFilter;

public class WebSiteMeshFilter extends ConfigurableSiteMeshFilter {

    @Override
    protected void applyCustomConfiguration(SiteMeshFilterBuilder builder) {
        builder.addDecoratorPath("/web/*", "/web/decorators")
        .addDecoratorPath("/admin/*", "/admin/decoratorsadmin") ;
        // can also use the Controller to request mapping
//        builder.addDecoratorPath("/task/index", "/task/decorator").addExcludedPath("/task/decorator");
    }
}