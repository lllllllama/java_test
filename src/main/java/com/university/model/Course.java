package com.university.model;

public class Course {
    private int id;
    private String title;
    private String university;
    private String teacher;
    private String studentCount;
    private String rating;
    private String url;
    private String category;
    private String description;

    public Course() {}

    public Course(String title, String university, String teacher, String studentCount, String rating, String url, String category, String description) {
        this.title = title;
        this.university = university;
        this.teacher = teacher;
        this.studentCount = studentCount;
        this.rating = rating;
        this.url = url;
        this.category = category;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(String studentCount) {
        this.studentCount = studentCount;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("课程信息 [ID=%d, 标题=%s, 学校=%s, 教师=%s, 学习人数=%s, 评分=%s]",
                id, title, university, teacher, studentCount, rating);
    }
}