package com.cricketapi.stats;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;


@Service 
public class CricketPlayerService {

    private final CricketPlayerRepository repository;

    @Autowired
    public CricketPlayerService(CricketPlayerRepository repository) {
        this.repository = repository;
    }
    
    //1. Insert Operation
    public CricketPlayer addPlayer(CricketPlayer player) {
        // Check if player exists
        Optional<CricketPlayer> existingPlayer = repository.findByName(player.getName());
        
        if (existingPlayer.isPresent()) {
            throw new PlayerAlreadyExistsException("Player with name " + player.getName() + " already exists!");
        }
        
        // ID ko null set karna safe rehta hai taaki naya record hi bane
        player.setId(null); 
        return repository.save(player);
    }
    
    //2. Fetching Record
    public List<CricketPlayer> getAllPlayers() {
        List<CricketPlayer> players = repository.findAll();
        if (players.isEmpty()) {
            throw new NoRecordAvailableException("No Record Available in the Database");
        }
        return players;
    }

    public List<CricketPlayer> getPlayerByName(String name) {
        List<CricketPlayer> players = repository.findByNameContainingIgnoreCase(name.trim());
        
        if (players.isEmpty()) {
            throw new NoRecordAvailableException("Player with name '" + name + "' not found!");
        }
        return players;
    }
    

    
    /**
     * 3. UPDATE & DELETE LOGIC
     */
    @Transactional
    public CricketPlayer updatePlayer(Integer id, CricketPlayer details) {
        // findById use karna sabse safe hai
        return repository.findById(id).map(existingPlayer -> {
            existingPlayer.setName(details.getName());
            existingPlayer.setSpan(details.getSpan());
            existingPlayer.setMatches(details.getMatches());
            existingPlayer.setInnings(details.getInnings());
            existingPlayer.setNotouts(details.getNotouts());
            existingPlayer.setRuns(details.getRuns());
            existingPlayer.setHighestScore(details.getHighestScore());
            existingPlayer.setAverage(details.getAverage());
            existingPlayer.setHundreds(details.getHundreds());
            existingPlayer.setFifties(details.getFifties());
            
            // Save karke return karein taaki controller ko updated data mile
            return repository.save(existingPlayer);
        }).orElseThrow(() -> new NoRecordAvailableException("Player with ID " + id + " not found in our 2026 records!"));
    }
    

    @Transactional
    public void deletePlayer(String name) {
        // Pehle check karein record hai ya nahi
        Optional<CricketPlayer> p = repository.findByName(name.trim());
        if(p.isPresent()) {
            repository.deleteByName(name.trim());
        } else {
            throw new NoRecordAvailableException("Player '" + name + "' not found to delete!");
        }
    }
    
    @Transactional
    public List<CricketPlayer> bulkUpdateTo2026() {
        List<CricketPlayer> allPlayers = repository.findAll();
        
        for (CricketPlayer player : allPlayers) {
            String currentSpan = player.getSpan();
            
            if (currentSpan != null && !currentSpan.contains("2026")) { // Sirf unhe update karein jo 2026 nahi hain
                if (currentSpan.contains("-")) {
                    String startYear = currentSpan.split("-")[0].trim();
                    player.setSpan(startYear + "-2026");
                } else {
                    player.setSpan(currentSpan.trim() + "-2026");
                }
                // Log check karne ke liye
                System.out.println("Updating: " + player.getName() + " to " + player.getSpan());
            }
        }
        // saveAll use karein aur flush karein
        List<CricketPlayer> updatedList = repository.saveAll(allPlayers);
        repository.flush(); 
        return updatedList;
    }

    // 3. Logic to Load Data from your CSV
    @Transactional
    public void savePlayersFromCsv(java.io.InputStream inputStream) throws Exception {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(inputStream))) {
            String line;
            reader.readLine(); // Header line skip ki
            
            List<CricketPlayer> playerList = new ArrayList<>();
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                try {
                    String[] data = line.split(",", -1); 
                    String playerName = data[1].trim();

                    // 🔥 CHECK: Kya ye player pehle se DB mein hai?
                    // Agar hai, toh skip karke agle player par jao
                    if (repository.findByName(playerName).isPresent()) {
                        continue; 
                    }
                    
                    CricketPlayer player = new CricketPlayer();
                    player.setName(playerName);                     
                    player.setSpan(data[2].trim() + "-" + data[3].trim()); 
                    player.setMatches(parseSafeInt(data[4]));           
                    player.setInnings(parseSafeInt(data[5]));           
                    player.setNotouts(parseSafeInt(data[6]));           
                    player.setRuns(parseSafeInt(data[7]));              
                    player.setHighestScore(data[8].trim());             
                    
                    String avgStr = data[9].trim();
                    player.setAverage(avgStr.isEmpty() || avgStr.equals("-") ? 0.0 : Double.parseDouble(avgStr));

                    player.setHundreds(0);
                    player.setFifties(0);

                    playerList.add(player);
                    
                } catch (Exception e) {
                    System.out.println("❌ Skip line due to error: " + e.getMessage());
                }
            }
            
            if (!playerList.isEmpty()) {
                repository.saveAll(playerList);
                repository.flush(); 
                System.out.println("✅ DONE! Total unique players added: " + playerList.size());
            } else {
                System.out.println("ℹ️ No new players to add. All already exist!");
            }
        }
    }
    

    // Add this helper method inside the Service class
    private Integer parseSafeInt(String val) {
        if (val == null || val.trim().isEmpty() || val.contains("*") || val.contains("+")) {
            // Clean data like "183*" or "50+" which are common in cricket stats
            val = val.replaceAll("[^0-9]", "");
        }
        try {
            return val.isEmpty() ? 0 : Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            return 0; 
        }
    }
}
	
