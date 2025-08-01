package com.example.application.views.layout;

import java.util.ArrayList;
import java.util.List;

import com.example.application.components.EChartsWrapper;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Layout")
@Route("")
public class LayoutView extends Composite<VerticalLayout> {

    private final EChartsWrapper chart;
    private final Select<SampleItem> select;

    public LayoutView() {
        chart = new EChartsWrapper();
        chart.setTheme("light");
        chart.getStyle().set("margin-top", "20px");

        VerticalLayout layoutColumn2 = new VerticalLayout();
        H1 h1 = new H1();
        select = new Select<>();
        
        getContent().setWidth("100%");
        getContent().getStyle().set("flex-grow", "1");
        layoutColumn2.setWidthFull();
        getContent().setFlexGrow(1.0, layoutColumn2);
        layoutColumn2.setWidth("100%");
        layoutColumn2.getStyle().set("flex-grow", "1");
        
        h1.setText("Chart");
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, h1);
        h1.setWidth("max-content");
        
        select.setLabel("Chart type");
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, select);
        select.setWidth("min-content");
        
        setSelectSampleData(select);
        select.setValue(new SampleItem("line", "Line Chart", false));
        
        select.addValueChangeListener(event -> {
            if (event.getValue() != null) {
                updateChart(event.getValue());
            }
        });
        
        getContent().add(layoutColumn2);
        layoutColumn2.add(h1);
        layoutColumn2.add(select);
        layoutColumn2.add(chart);
        
        updateChart(select.getValue());
    }

    record SampleItem(String value, String label, Boolean disabled) {
    }

    private void setSelectSampleData(Select select) {
        List<SampleItem> sampleItems = new ArrayList<>();
        sampleItems.add(new SampleItem("line", "Line Chart", null));
        sampleItems.add(new SampleItem("bar", "Bar Chart", null));
        sampleItems.add(new SampleItem("scatter", "Scatter Chart", null));
        sampleItems.add(new SampleItem("pie", "Pie Chart", null));
        select.setItems(sampleItems);
        select.setItemLabelGenerator(item -> ((SampleItem) item).label());
        select.setItemEnabledProvider(item -> !Boolean.TRUE.equals(((SampleItem) item).disabled()));
    }
    
    private void updateChart(SampleItem chartItem) {  
        if (chartItem == null) return;

        String chartType = chartItem.value();

        String options = switch (chartType) {
            case "line" -> """   
                {
                    "xAxis": {
                        "type": "category",
                        "data": ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"]
                    },
                    "yAxis": {
                        "type": "value"
                    },
                    "series": [{
                        "data": [820, 932, 901, 934, 1290, 1330, 1320],
                        "type": "line",
                        "smooth": true
                    }]
                }
                """;
            case "bar" -> """
                {
                    "xAxis": {
                        "type": "category",
                        "data": ["Mon", "Tue", "Wed"]
                    },
                    "yAxis": {
                        "type": "value"
                    },
                    "series": [{
                        "data": [120, 200, 150],
                        "type": "bar"
                    }]
                }
                """;
            case "scatter" -> """
                {
                    "xAxis": {
                        "type": "value"
                    },
                    "yAxis": {
                        "type": "value"
                    },
                    "series": [{
                        "symbolSize": 20,
                        "data": [
                            [10.0, 8.04],
                            [8.0, 6.95],
                            [13.0, 7.58],
                            [9.0, 8.81],
                            [11.0, 8.33],
                            [14.0, 9.96],
                            [6.0, 7.24],
                            [4.0, 4.26],
                            [12.0, 10.84],
                            [7.0, 4.82],
                            [5.0, 5.68]
                        ],
                        "type": "scatter"
                    }]
                }
                """;
            case "pie" -> """
                {
                    "series": [{
                        "type": "pie",
                        "data": [
                            { "value": 335, "name": "A" },
                            { "value": 310, "name": "B" }
                        ]
                    }]
                }
                """;
            default -> """   
                {
                    "xAxis": {
                        "type": "category",
                        "data": ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"]
                    },
                    "yAxis": {
                        "type": "value"
                    },
                    "series": [{
                        "data": [820, 932, 901, 934, 1290, 1330, 1320],
                        "type": "line",
                        "smooth": true
                    }]
                }
                """;
        };

        chart.setOptions(options);
    }
}