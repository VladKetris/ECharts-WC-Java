package com.example.application.components;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dependency.NpmPackage;

@Tag("echarts-wc")
@NpmPackage(value = "echarts", version = "6.0.0")
@JsModule("echarts-wc.js")
public class EChartsWrapper extends Component {
    
    public void setOptions(String options) {
        getElement().setAttribute("options", options);
    }

    public void setTheme(String theme) {
        getElement().setAttribute("theme", theme);
    }

    public void setLoading(String loading) {
        getElement().setAttribute("loading", loading);
    }
}