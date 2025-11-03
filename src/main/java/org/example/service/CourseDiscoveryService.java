package org.example.service;

import org.example.dto.CourseDTO;
import org.example.service.retrieval.CourseRetrievalStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseDiscoveryService {

    @Autowired
    @Qualifier("dbRetrieval")
    private CourseRetrievalStrategy dbRetrieval;

    @Autowired @Qualifier("restRetrieval")
    private CourseRetrievalStrategy restRetrieval;

    @Autowired @Qualifier("soapRetrieval")
    private CourseRetrievalStrategy soapRetrieval;

    public List<CourseDTO> discover(String source) {
        return switch (source.toLowerCase()) {
            case "db" -> dbRetrieval.retrieveCourses();
            case "rest" -> restRetrieval.retrieveCourses();
            case "soap" -> soapRetrieval.retrieveCourses();
            default -> throw new IllegalArgumentException("Unknown source: " + source);
        };
    }
}

