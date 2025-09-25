package com.compass.fernandollallire.model;

import lombok.AllArgsConstructor;

/**
 * Wrapper used to define the conditions that made a accuracy High 
 * - The email is the same
 * - All other information is the same, but there is a typo in the email
 */
@AllArgsConstructor
public class HighAccuracyContact {
    public Contact contact;

    public String getId(){
        return contact.getContactID();
    }
    
    @Override 
    public boolean equals(Object object){
        if (!(object instanceof HighAccuracyContact)) return false;
        HighAccuracyContact other = (HighAccuracyContact) object;
        return contact.hasSameEmail(other.contact) || contact.hasSameNameZipCodeAndAddress(other.contact);
    }
}
