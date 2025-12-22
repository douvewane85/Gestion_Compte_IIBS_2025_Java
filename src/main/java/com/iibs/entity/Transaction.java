package com.iibs.entity;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Transaction {
      private int id;
      private double montant;
      private TypeTransaction type;
      private LocalDateTime date;
      private double frais;
    //ManyToOne
      private Compte compte;
}
