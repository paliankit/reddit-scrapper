package org.example.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import java.util.List;


public class Data {

    private List<Children> children;

    public List<Children> getChildren() {
        return children;
    }

    public void setChildren(List<Children> children) {
        this.children = children;
    }

    @Override
    public String toString() {
        return "Data{" +
                "children=" + children +
                '}';
    }
}
