package com.cricketapi.stats;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/players")
public class CricketPlayerController {

    private final CricketPlayerService cricketPlayerService;

    @Autowired
    public CricketPlayerController(CricketPlayerService cricketPlayerService) {
        this.cricketPlayerService = cricketPlayerService;
    }
    
    //Inserting a Record 
    @PostMapping
    public ResponseEntity<ResponseStructure<CricketPlayer>> createPlayer(@RequestBody CricketPlayer player) {
        CricketPlayer savedPlayer = cricketPlayerService.addPlayer(player);

        ResponseStructure<CricketPlayer> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value()); // 201 Created
        structure.setMessage("Player added successfully to the database");
        structure.setData(savedPlayer);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }

    //Fetching Record by name 
    //Fetching all record
    @GetMapping
    public ResponseEntity<ResponseStructure<List<CricketPlayer>>> getPlayers(
            @RequestParam(required = false) String name) {
        
        List<CricketPlayer> players;
        
        if (name != null && !name.isEmpty()) {
            players = cricketPlayerService.getPlayerByName(name);
        } else {
            players = cricketPlayerService.getAllPlayers();
        }

        ResponseStructure<List<CricketPlayer>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage(name != null ? "Search results for: " + name : "All players fetched successfully");
        structure.setData(players);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
    
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<CricketPlayer>> updatePlayer(
            @PathVariable Integer id, 
            @RequestBody CricketPlayer player) {
        
        CricketPlayer updated = cricketPlayerService.updatePlayer(id, player);
        
        ResponseStructure<CricketPlayer> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Player with ID " + id + " updated successfully to 2026 stats");
        structure.setData(updated);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
    

    @DeleteMapping("/{name}")
    public ResponseEntity<ResponseStructure<String>> deletePlayer(@PathVariable String name) {
        cricketPlayerService.deletePlayer(name); 
        
        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Player '" + name + "' deleted successfully from Database");
        structure.setData("Deleted Resource: " + name);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
    
    @PutMapping("/bulk-update-2026")
    public ResponseEntity<ResponseStructure<String>> bulkUpdate() {
        // Service ka method call karein jo List return karta hai
        List<CricketPlayer> updatedList = cricketPlayerService.bulkUpdateTo2026(); 
        
        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Success! " + updatedList.size() + " players updated to 2026.");
        structure.setData("Loop-based Update Complete");

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
}
