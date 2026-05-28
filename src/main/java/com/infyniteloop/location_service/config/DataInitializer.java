package com.infyniteloop.location_service.config;


import com.infyniteloop.location_service.location.entity.Zone;
import com.infyniteloop.location_service.location.repository.ZoneRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Inserts basic test data at application startup when profile is not 'prod'.
 */
@Component
@Profile("!prod")
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final ZoneRepository zoneRepository;


    public DataInitializer(ZoneRepository zoneRepository)  {
       this.zoneRepository = zoneRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Running DataInitializer...");

        // Zones
//
//
//        Zone zoneCR = zoneRepository.findByCode("CR")
//                .orElseGet(() -> zoneRepository.save(new Zone("CR", "Central Railway", "Mumbai")));
//
//        Zone zoneECR = zoneRepository.findByCode("ECR")
//                .orElseGet(() -> zoneRepository.save(new Zone("ECR", "East Central Railway", "Hajipur")));
//
//        Zone zoneECoR = zoneRepository.findByCode("ECoR")
//                .orElseGet(() -> zoneRepository.save(new Zone("ECoR", "East Coast Railway", "Bhubaneswar")));
//
//        Zone zoneER = zoneRepository.findByCode("ER")
//                .orElseGet(() -> zoneRepository.save(new Zone("ER", "Eastern Railway", "Kolkata")));
//
//        Zone zoneNCR = zoneRepository.findByCode("NCR")
//                .orElseGet(() -> zoneRepository.save(new Zone("NCR", "North Central Railway", "Prayagraj")));
//
//        Zone zoneNER = zoneRepository.findByCode("NER")
//                .orElseGet(() -> zoneRepository.save(new Zone("NER", "North Eastern Railway", "Gorakhpur")));
//
//        Zone zoneNWR = zoneRepository.findByCode("NWR")
//                .orElseGet(() -> zoneRepository.save(new Zone("NWR", "North Western Railway", "Jaipur")));
//
//        Zone zoneNFR = zoneRepository.findByCode("NFR")
//                .orElseGet(() -> zoneRepository.save(new Zone("NFR", "Northeast Frontier Railway", "Guwahati")));
//
//        Zone zoneNR = zoneRepository.findByCode("NR")
//                .orElseGet(() -> zoneRepository.save(new Zone("NR", "Northern Railway", "New Delhi")));
//
//        Zone zoneSCR = zoneRepository.findByCode("SCR")
//                .orElseGet(() -> zoneRepository.save(new Zone("SCR", "South Central Railway", "Secunderabad")));
//
//        Zone zoneSECR = zoneRepository.findByCode("SECR")
//                .orElseGet(() -> zoneRepository.save(new Zone("SECR", "South East Central Railway", "Bilaspur")));
//
//        Zone zoneSER = zoneRepository.findByCode("SER")
//                .orElseGet(() -> zoneRepository.save(new Zone("SER", "South Eastern Railway", "Kolkata")));
//
//        Zone zoneSWR = zoneRepository.findByCode("SWR")
//                .orElseGet(() -> zoneRepository.save(new Zone("SWR", "South Western Railway", "Hubballi")));
//
//        Zone zoneSR = zoneRepository.findByCode("SR")
//                .orElseGet(() -> zoneRepository.save(new Zone("SR", "Southern Railway", "Chennai")));
//
//        Zone zoneWCR = zoneRepository.findByCode("WCR")
//                .orElseGet(() -> zoneRepository.save(new Zone("WCR", "West Central Railway", "Jabalpur")));
//
//        Zone zoneWR = zoneRepository.findByCode("WR")
//                .orElseGet(() -> zoneRepository.save(new Zone("WR", "Western Railway", "Mumbai")));
//
//        Zone zoneKMR = zoneRepository.findByCode("KMR")
//                .orElseGet(() -> zoneRepository.save(new Zone("KMR", "Kolkata Metro Railway", "Kolkata")));
//
//        Zone zoneKR = zoneRepository.findByCode("KR")
//                .orElseGet(() -> zoneRepository.save(new Zone("KR", "Konkan Railway", "Navi Mumbai")));
//
//        Zone zoneSCoR = zoneRepository.findByCode("SCoR")
//                .orElseGet(() -> zoneRepository.save(new Zone("SCoR", "South Coast Railway", "Visakhapatnam")));
//

        log.info("Data initializer completed.");
    }

}

