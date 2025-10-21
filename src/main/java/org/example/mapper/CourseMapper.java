package org.example.mapper;

import org.example.dto.CourseDTO;
import org.example.models.Course;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    @Mapping(source = "id", target = "authorId")
    CourseDTO toDTO(Course course);

    @Mapping(source = "authorId", target = "id")
    Course toEntity(CourseDTO dto);
}
