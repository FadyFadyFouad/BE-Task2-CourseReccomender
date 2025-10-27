package org.example.service;

import org.example.dto.CourseDTO;
import org.example.exceptions.ResourceNotFoundException;
import org.example.mapper.CourseMapper;
import org.example.models.Author;
import org.example.models.Course;
import org.example.repositories.AuthorRepository;
import org.example.repositories.CourseRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseServiceTest {

    @Mock
    private CourseRepository courseRepo;

    @Mock
    private AuthorRepository authorRepo;

    @Mock
    private CourseMapper courseMapper;

    @InjectMocks
    private CourseService courseService;

    private Course course;
    private CourseDTO dto;
    private Author author;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        author = new Author(1, "Author", "email@test.com", null, null);
        course = new Course(1, "Course", "Desc", 3, author, null, null);
        dto = new CourseDTO();
        dto.setId(1);
        dto.setName("Course");
        dto.setDescription("Desc");
        dto.setCredit(3);
        dto.setAuthorId(1);
    }

    @Test
    void addCourse_Success() {
        when(authorRepo.findById(1)).thenReturn(Optional.of(author));
        when(courseMapper.toEntity(dto)).thenReturn(course);

        courseService.addCourse(dto);

        verify(courseRepo, times(1)).save(course);
    }

    @Test
    void addCourse_AuthorNotFound() {
        when(authorRepo.findById(1)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> courseService.addCourse(dto));
    }

    @Test
    void updateCourse_Success() {
        when(courseRepo.findById(1)).thenReturn(Optional.of(course));
        when(authorRepo.findById(1)).thenReturn(Optional.of(author));

        courseService.updateCourse(dto);

        verify(courseRepo, times(1)).save(course);
    }

    @Test
    void updateCourse_NotFound() {
        when(courseRepo.findById(1)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> courseService.updateCourse(dto));
    }

    @Test
    void deleteCourse_Success() {
        when(courseRepo.existsById(1)).thenReturn(true);
        courseService.deleteCourse(1);
        verify(courseRepo).deleteById(1);
    }

    @Test
    void deleteCourse_NotFound() {
        when(courseRepo.existsById(1)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> courseService.deleteCourse(1));
    }

    @Test
    void getCourseById_Success() {
        when(courseRepo.findById(1)).thenReturn(Optional.of(course));
        when(courseMapper.toDTO(course)).thenReturn(dto);

        CourseDTO result = courseService.getCourseById(1);
        assertEquals("Course", result.getName());
    }

    @Test
    void getCourseById_NotFound() {
        when(courseRepo.findById(1)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> courseService.getCourseById(1));
    }

    @Test
    void getAllCourses_Success() {
        Page<Course> page = new PageImpl<>(List.of(course));
        when(courseRepo.findAll(any(PageRequest.class))).thenReturn(page);
        when(courseMapper.toDTO(any())).thenReturn(dto);

        Page<CourseDTO> result = courseService.getAllCourses(0, 5);
        assertEquals(1, result.getContent().size());
    }

    @Test
    void getCoursesByName_Success() {
        when(courseRepo.findByName("Course")).thenReturn(List.of(course));
        when(courseMapper.toDTO(course)).thenReturn(dto);

        List<CourseDTO> result = courseService.getCoursesByName("Course");

        assertEquals(1, result.size());
        assertEquals("Course", result.get(0).getName());
    }

}
