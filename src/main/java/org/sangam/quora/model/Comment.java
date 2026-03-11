package org.sangam.quora.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "comments")
public class Comment extends BaseEntity {


    @Column(columnDefinition = "TEXT")
    private String text;


    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Answer parent;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
