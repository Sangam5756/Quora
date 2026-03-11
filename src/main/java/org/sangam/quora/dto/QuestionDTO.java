package org.sangam.quora.dto;

import lombok.Getter;
import lombok.Setter;
import org.sangam.quora.model.Topic;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class QuestionDTO {
    private String title;
    private String body;

//    private List<Topic> topics = new ArrayList<>();


}