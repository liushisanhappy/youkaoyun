package com.jc.subject.domain.bo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class SubjectOptionBO implements Serializable {

    private String subjectAnswer;

    private List<SubjectAnswerBO> optionList;
}
