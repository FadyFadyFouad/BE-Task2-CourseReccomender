package org.example.mapper;

import org.example.dto.CourseDTO;
import org.example.models.Course;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    @Mappings({
            @Mapping(source = "author.id", target = "authorId") // If this is a special case
    })
    CourseDTO toDTO(Course course);

    @Mappings({
            @Mapping(source = "authorId", target = "author.id") // Reverse mapping
    })
    Course toEntity(CourseDTO dto);


}
