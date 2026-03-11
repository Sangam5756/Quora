package org.sangam.quora.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "topics")
public class Topic extends BaseEntity {

    private String name;
}

