package com.infyniteloop.location_service.data_importer.service;

import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.entity.Lobby;
import com.infyniteloop.location_service.location.entity.Zone;
import com.infyniteloop.location_service.location.repository.DivisionRepository;
import com.infyniteloop.location_service.location.repository.LobbyRepository;
import com.infyniteloop.location_service.location.repository.ZoneRepository;
import jakarta.transaction.Transactional;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.input.BOMInputStream;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DataImporterService {

    ZoneRepository zoneRepository;
    DivisionRepository divisionRepository;
    LobbyRepository lobbyRepository;

    public DataImporterService(ZoneRepository zoneRepository, DivisionRepository divisionRepository,
                               LobbyRepository lobbyRepository) {
        this.zoneRepository = zoneRepository;
        this.divisionRepository = divisionRepository;
        this.lobbyRepository = lobbyRepository;
    }

    @Transactional
    public void importFromCsv(MultipartFile file) {

        boolean zoneExists = true;
        boolean divisionExists = true;

        Map<String, Zone> zones = new HashMap<>();
        Map<String, Division> divisions = new HashMap<>();

        zoneRepository.findAll().forEach(zone ->  zones.put(zone.getCode(), zone));
        divisionRepository.findAll().forEach(division ->  divisions.put(division.getName(), division));

        List<Lobby> lobbies = new ArrayList<>();

        try (InputStream stripBomStream = new BOMInputStream(file.getInputStream());
             BufferedReader reader = new BufferedReader(new InputStreamReader(stripBomStream, StandardCharsets.UTF_8));
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT
                     .withFirstRecordAsHeader()
                     .withIgnoreHeaderCase()
                     .withTrim())) {

            for (CSVRecord record : csvParser) {

                // Map CSV → Entity

                String lobbyCode = record.get("Lobby Code");
                String lobbyName = record.get("Full Lobby Name");
                String zoneCode = record.get("Zone");
                String divisionName = record.get("Division");


                // -------------------------------
                // ZONE
                // -------------------------------

                Zone zone = zoneRepository
                        .findByCode(zoneCode)
                        .orElseGet(() -> {

                            Zone newZone =
                                    new Zone();

                            newZone.setCode(zoneCode);
                            newZone.setName(zoneCode);

                            return zoneRepository.save(newZone);
                        });


                // -------------------------------
                // DIVISION
                // -------------------------------

                Division division = divisionRepository
                        .findByName(divisionName)
                        .orElseGet(() -> {

                            Division newDivision =
                                    new Division();

                            newDivision.setName(divisionName);
                            newDivision.setZone(zone);

                            return divisionRepository.save(newDivision);
                        });


                // -------------------------------
                // LOBBY
                // -------------------------------

                boolean exists =
                        lobbyRepository
                                .findByLobbyCode(lobbyCode)
                                .isPresent();

                if (!exists) {

                    Lobby lobby = Lobby.builder()
                            .lobbyCode(lobbyCode)
                            .lobbyName(lobbyName)
                            .division(division)
                            .build();

                    lobbyRepository.save(lobby);
                }

//
//                Lobby newLobby = Lobby.builder().lobbyCode(lobbyCode).lobbyName(lobbyName).build();
//
//                Division newDivision = divisions.get(divisionName);
//                if(newDivision == null) {
//                    newDivision = new Division();
//                    newDivision.setName(divisionName);
//                    newDivision.addLobby(newLobby);
//
//                    Zone zone = zones.get(zoneCode);
//                    zone.addDivision(newDivision);
//
//                    newDivision.setZone(zone);
//
//                    zoneRepository.save(zone);
//
//                    divisions.put(divisionName, newDivision);
//                }
//
//                newDivision.addLobby(newLobby);
//                newLobby.setDivision(newDivision);
//                divisionRepository.save(newDivision);
//                lobbies.add(newLobby);
//
//            }
//            //lobbyRepository.saveAll(lobbies);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse CSV file: " + e.getMessage(), e);
        }
    }
}
