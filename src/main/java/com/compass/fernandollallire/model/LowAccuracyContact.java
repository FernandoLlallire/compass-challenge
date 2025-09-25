package com.compass.fernandollallire.model;

import lombok.AllArgsConstructor;

/**
 * Wrapper used to define the conditions that made a accuracy Low
 * - The email has a typo, and only the address or zipcode is wrong
 */
@AllArgsConstructor
public class LowAccuracyContact {
    public Contact contact;

    public String getId(){
        return contact.getContactID();
    }

    @Override
    public boolean equals(Object object){
        if(!(object instanceof LowAccuracyContact)) return false;
        LowAccuracyContact other = (LowAccuracyContact) object;
        return this.contact.hasSameNameAndZipCode(other.contact) || this.contact.hasSameNameAndDirectionButNotZipCode(other.contact);
    }
}
