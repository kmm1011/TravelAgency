package com.vacation.travelagency.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "divisions")


public class Division {

    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")
    private Long id;

    @Column(name = "division")
    private String division_name;

    @CreationTimestamp
    @Column(name = "create_date")
    private Date create_date;

    @UpdateTimestamp
    @Column(name = "last_update")
    private Date last_update;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false, insertable = false, updatable = false)
    private Country country; //"Country" refers to the entity Country

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL)
    private Set<Customer> customers= new HashSet<>();


    @Column(name = "country_id")
    private long country_id;
    public void  setCountry(Country country){
        setCountry_id(country.getId());
        this.country = country;
    }

}
