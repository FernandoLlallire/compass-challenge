package com.compass.fernandollallire.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Accuracy {
    private String contactIdSource;
    private String contactIdMatch;
    private String Accuracy;
}
