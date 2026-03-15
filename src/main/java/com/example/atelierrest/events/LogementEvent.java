package com.example.atelierrest.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LogementEvent {

    private String type;          // CREATED, UPDATED, DELETED
    private int reference;        // correspond à Logement.reference
    private String adresse;
    private String delegation;
    private String gouvernorat;
    private String typeLogement;  // correspond à Logement.type (évite conflit avec mot-clé 'type')
    private String description;
    private float prix;
    private Instant dateEvent;    // timestamp de l'événement

}
