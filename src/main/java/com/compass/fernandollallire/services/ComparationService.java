package com.compass.fernandollallire.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.compass.fernandollallire.dto.Accuracy;
import com.compass.fernandollallire.model.Contact;
import com.compass.fernandollallire.model.HighAccuracyContact;
import com.compass.fernandollallire.model.LowAccuracyContact;

/**
 * This is where we use all the conditions defined in the wrappers to compare and define a accuracy as low or high
 * 
 * There is a double for iteration. The second one start always one position away from the other one to avoid 
 * any rework in the comparation. For example if we already processed the id 100, we are not going to compare that one in the next iterations
 * 
 * We dont take in consideration rows where there isn't any match
 */
@Service
public class ComparationService {
    public List<Accuracy> compareContactList(List<Contact> contacts){
        Map<String, List<String>> highAccuracyMap = new HashMap<String, List<String>>();
        Map<String, List<String>> lowAccuracyMap = new HashMap<String, List<String>>();
        
        int size = contacts.size();

        for(int i=0; i<size ;i++) {
            HighAccuracyContact highAccuracyContact = new HighAccuracyContact(contacts.get(i));
            LowAccuracyContact lowAccuracyContact = new LowAccuracyContact(contacts.get(i));
            List<String> highAccuracyList = new ArrayList<>();
            List<String> lowAccuracyList = new ArrayList<>();
            for(int j=i+1; j<size; j++){
                HighAccuracyContact otherHighAccuracyContact = new HighAccuracyContact(contacts.get(j));
                LowAccuracyContact otherLowAccuracyContact = new LowAccuracyContact(contacts.get(j));
                if(highAccuracyContact.equals(otherHighAccuracyContact)){
                    highAccuracyList.add(otherHighAccuracyContact.getId());
                }
                if(lowAccuracyContact.equals(otherLowAccuracyContact)){
                    lowAccuracyList.add(otherLowAccuracyContact.getId());
                }
            }
            highAccuracyMap.put(highAccuracyContact.getId(), highAccuracyList);
            lowAccuracyMap.put(lowAccuracyContact.getId(), lowAccuracyList);
        }
        List<Accuracy> highAccuracyList = getAccuracyList(highAccuracyMap, "high");
        List<Accuracy> lowAccuracyList = getAccuracyList(lowAccuracyMap, "low");
        return Stream.concat(highAccuracyList.stream(), lowAccuracyList.stream()).toList();
    }
    
    private List<Accuracy> getAccuracyList(Map<String, List<String>> result, String value){
        return result.entrySet().parallelStream().flatMap(entry -> this.createAcurracyRow(entry.getKey(), entry.getValue(), value)).toList();
    }
    
    private Stream<Accuracy> createAcurracyRow(String source, List<String> matches, String value) {
        return matches.parallelStream().map(match -> new Accuracy(source, match, value));
    }
}
