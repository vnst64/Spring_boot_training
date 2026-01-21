package com.example.demo.dto.request;

import java.util.Date;


// Truyen du lieu giua cac controll, service
// bao mat, quan ly, giam phu thuoc du lieu
// giup an thong tin quan trong, giam kich thuoc du lieu tra ve
// vi du gui di thong tin gom username, name, pass nhung tra ve chi username, name

public class PersonRequestDto {
    private String lastName;
    private String firstName;
    private String gender;
    private Date birthday;
    private Float salary;

    // co the co hoac khong
    // ho tro mapping (mapstruct, modelmapper)
    public PersonRequestDto(String name, String lastName, String firstName, String gender, Date birthday, Float salary) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.gender = gender;
        this.birthday = birthday;
        this.salary = salary;
    }


    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public Float getSalary() {
        return salary;
    }

    public void setSalary(Float salary) {
        this.salary = salary;
    }
}
