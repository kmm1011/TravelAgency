package com.vacation.travelagency.bootstrap;

import com.vacation.travelagency.dao.CustomerRepository;
import com.vacation.travelagency.dao.DivisionRepository;
import com.vacation.travelagency.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootstrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository){
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }
    @Override
    public void run(String... args) throws Exception {

        Customer kevin = new Customer();
        kevin.setFirstName("Kevin");
        kevin.setLastName("Durant");
        kevin.setAddress("35 OKC Rd");
        kevin.setPostal_code("1522211");
        kevin.setPhone("(815)116-2272");

        Customer dirk = new Customer();
        dirk.setFirstName("Dirk");
        dirk.setLastName("Nowitzki");
        dirk.setAddress("41 W Maverick Dr");
        dirk.setPostal_code("1412111");
        dirk.setPhone("(815)152-2207");

        Customer dwyane = new Customer();
        dwyane.setFirstName("Dwyane");
        dwyane.setLastName("Wade");
        dwyane.setAddress("3 S Heat Dr");
        dwyane.setPostal_code("154912");
        dwyane.setPhone("(815)146-2178");

        Customer kyrie = new Customer();
        kyrie.setFirstName("Kyrie");
        kyrie.setLastName("Irving");
        kyrie.setAddress("2 Cavalier Ave");
        kyrie.setPostal_code("93111");
        kyrie.setPhone("(815)779-2307");

        Customer charles = new Customer();
        charles.setFirstName("Charles");
        charles.setLastName("Barkley");
        charles.setAddress("34 Sun Dr");
        charles.setPostal_code("111175");
        charles.setPhone("(815)107-3221");

        customerRepository.save(kevin);
        customerRepository.save(dirk);
        customerRepository.save(dwyane);
        customerRepository.save(kyrie);
        customerRepository.save(charles);

    }
}
