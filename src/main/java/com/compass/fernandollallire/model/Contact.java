package com.compass.fernandollallire.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * This class is used to map the csv file in a java pojo.
 * The main porpuse for all the methods here is to use them in the 
 * equals methods of each wrapper
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Contact {
    private String contactID;
    private String name;
    private String lastName;
    private String email;
    private String postalZip;
    private String address;

    /**
     * If the email is the same the person is considered as same
     * This is due that the email is the primary key in this Pojo
     * @param contact
     * @return
     */
    public boolean hasSameEmail(Contact contact){
        return !this.email.isBlank() &&
        !contact.getEmail().isBlank() &&
        this.email.equals(contact.getEmail());
    }

    /**
     * It could be that there is a typo in the email or a person has more than 
     * one email. that is why we use this method to validate that case
     * @param contact
     * @return
     */
    public boolean hasSameNameZipCodeAndAddress(Contact contact){
        return this.hasSimilarZipCode(contact) &&
        this.hasSimilarAddress(contact) &&
        this.hasSimilarName(contact) &&
        this.hasSimilarLastName(contact);
    }

    /**
     * We can see the problem where one person can have a typo in the email and
     * also in the address, with this method we can validate that the name and the zip code is the same
     * @param contact
     * @return
     */
    public boolean hasSameNameAndZipCode(Contact contact){
        return this.hasSimilarName(contact) &&
            this.hasSimilarLastName(contact) &&
            this.hasSimilarZipCode(contact) &&
            (this.address.isBlank() || contact.getAddress().isBlank() || this.address.equals(contact.getAddress()));
    }

    /**
     * There is a chance that the zipcode is incorrect, we take that case in consideration in this method
     * if the name, last name and address is the same we take that as a match
     * @param contact
     * @return
     */
    public boolean hasSameNameAndDirectionButNotZipCode(Contact contact){
        return this.hasSimilarName(contact) &&
            this.hasSimilarLastName(contact) &&
            this.hasSimilarAddress(contact) &&
            (this.postalZip.isBlank() || contact.getPostalZip().isBlank() || this.postalZip.equals(contact.getPostalZip()));
    }

    private boolean hasSimilarName(Contact contact) {
        return !this.name.isBlank() &&
            !contact.getName().isBlank() &&
            (this.name.contains(contact.getName()) || contact.getName().contains(this.name));
    }

    private boolean hasSimilarLastName(Contact contact) {
        return !this.lastName.isBlank() && 
            !contact.getLastName().isBlank() &&
            (this.lastName.contains(contact.getLastName()) || contact.getLastName().contains(this.lastName));
    }

    private boolean hasSimilarZipCode(Contact contact){
        return !this.postalZip.isBlank() &&
            !contact.getPostalZip().isBlank() &&
            this.postalZip.equals(contact.getPostalZip());
    }

    private boolean hasSimilarAddress(Contact contact) {
        return !this.address.isBlank() &&
        !contact.getAddress().isBlank() &&
        this.address.equals(contact.getAddress());
    }
}