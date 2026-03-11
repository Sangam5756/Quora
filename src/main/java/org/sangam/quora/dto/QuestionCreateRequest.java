package org.sangam.quora.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.sangam.quora.model.Topic;
import org.sangam.quora.model.User;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter

public class QuestionCreateRequest {


    private String title;
    private String body;

    private List<Long> topics;

    private Long userId;
}
