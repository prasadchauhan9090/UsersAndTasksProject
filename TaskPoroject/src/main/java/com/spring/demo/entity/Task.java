package com.spring.demo.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "taskname", nullable = false)
    private String taskname;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id")
    private Users users;

    public Task() {

    }

    public Task(long id, String taskname) {
        this.id = id;
        this.taskname = taskname;
    }

    public Task(long id, String taskname, Users users) {
        this.id = id;
        this.taskname = taskname;
        this.users = users;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTaskname() {
        return taskname;
    }

    public void setTaskname(String taskname) {
        this.taskname = taskname;
    }

    public Users getUsers() {
        return users;
    }

    // IMPORTANT FIX
    public void setUsers(Users user) {
        this.users = user;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, taskname);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        Task other = (Task) obj;

        return id == other.id &&
               Objects.equals(taskname, other.taskname);
    }

    @Override
    public String toString() {
        return "Task [id=" + id +
               ", taskname=" + taskname + "]";
    }
}