package com.cricketapi.stats;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import lombok.*;

@Entity
@Table(name = "odi_players")
public class CricketPlayer {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "name")
	private String name;
	private String span; // Career Duartion
	private Integer matches;
	private Integer innings;
	private Integer notouts;
	private Integer runs;
	private String highestScore;
	private Double average;
	private Integer hundreds;
	private Integer fifties;
	
	
	// Default Constructor 
	public CricketPlayer() {
	}
	
	// parameterized constructor
	public CricketPlayer(Integer id, String name, String span, Integer matches, Integer innings, Integer notouts,
			Integer runs, String highestScore, Double average, Integer hundreds, Integer fifties) {
		super();
		this.id = id;
		this.name = name;
		this.span = span;
		this.matches = matches;
		this.innings = innings;
		this.notouts = notouts;
		this.runs = runs;
		this.highestScore = highestScore;
		this.average = average;
		this.hundreds = hundreds;
		this.fifties = fifties;
	}
	
	
	
	//Getter And Setter
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSpan() {
		return span;
	}
	public void setSpan(String data) {
		this.span = data;
	}
	public Integer getMatches() {
		return matches;
	}
	public void setMatches(Integer matches) {
		this.matches = matches;
	}
	public Integer getInnings() {
		return innings;
	}
	public void setInnings(Integer innings) {
		this.innings = innings;
	}
	public Integer getNotouts() {
		return notouts;
	}
	public void setNotouts(Integer notouts) {
		this.notouts = notouts;
	}
	public Integer getRuns() {
		return runs;
	}
	public void setRuns(Integer runs) {
		this.runs = runs;
	}
	public String getHighestScore() {
		return highestScore;
	}
	public void setHighestScore(String highestScore) {
		this.highestScore = highestScore;
	}
	public Double getAverage() {
		return average;
	}
	public void setAverage(Double average) {
		this.average = average;
	}
	public Integer getHundreds() {
		return hundreds;
	}
	public void setHundreds(Integer hundreds) {
		this.hundreds = hundreds;
	}
	public Integer getFifties() {
		return fifties;
	}
	public void setFifties(Integer fifties) {
		this.fifties = fifties;
	}
	
}
