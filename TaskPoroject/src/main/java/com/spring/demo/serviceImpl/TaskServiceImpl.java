package com.spring.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.demo.entity.Task;
import com.spring.demo.entity.Users;
import com.spring.demo.exception.APIException;
import com.spring.demo.exception.TaskNotFound;
import com.spring.demo.exception.UserNotFound;
import com.spring.demo.payload.TaskDto;
import com.spring.demo.repository.TaskRepository;
import com.spring.demo.repository.UsersRepository;
import com.spring.demo.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private TaskRepository taskRepository;

    
    // SAVE TASK
    @Override
    public TaskDto saveTask(long userid, TaskDto taskDto) {

        // Fetch user from DB
        Users user = usersRepository.findById(userid)
                .orElseThrow(() ->
                        new UserNotFound(
                                String.format("User Id %d not found", userid)
                        )
                );

        // DTO -> Entity
        Task task = modelMapper.map(taskDto, Task.class);

        // Set user
        task.setUsers(user);

        // Save in DB
        Task savedTask = taskRepository.save(task);

        // Entity -> DTO
        return modelMapper.map(savedTask, TaskDto.class);
    }

    
    // GET ALL TASKS
    @Override
    public List<TaskDto> getAllTasks(long userid) {

        // Check user exists or not
        Users user = usersRepository.findById(userid)
                .orElseThrow(() ->
                        new UserNotFound(
                                String.format("User Id %d not found", userid)
                        )
                );

        // Fetch tasks of user
        List<Task> tasks = taskRepository.findAllByUsersId(userid);

        // Convert List<Task> -> List<TaskDto>
        return tasks.stream()

                .map(task -> modelMapper.map(task, TaskDto.class))

                .collect(Collectors.toList());
    }


	@Override
	public TaskDto getTask(long userid, long taskid) {
		
		// Check user exists or not
        Users user = usersRepository.findById(userid)
                .orElseThrow(() ->
                        new UserNotFound(
                                String.format("User Id %d not found", userid)
                        )
                );

        Task task = taskRepository.findById(taskid).orElseThrow(
        		()->new TaskNotFound(String.format("Task ID %d not found", taskid))
        		);
        
        if(user.getId()!= task.getUsers().getId()) {
        	
        	throw new APIException(String.format("Task Id %d is not belongs to user Id %d", taskid, userid));
        }
        
        
		return modelMapper.map(task, TaskDto.class);
	}


	@Override
	public void deleteTask(long userid, long taskid) {
		// Check user exists or not
        Users user = usersRepository.findById(userid)
                .orElseThrow(() ->
                        new UserNotFound(
                                String.format("User Id %d not found", userid)
                        )
                );

        Task task = taskRepository.findById(taskid).orElseThrow(
        		()->new TaskNotFound(String.format("Task ID %d not found", taskid))
        		);
        
        if(user.getId()!= task.getUsers().getId()) {
        	
        	throw new APIException(String.format("Task Id %d is not belongs to user Id %d", taskid, userid));
        }
        
        taskRepository.deleteById(taskid);
	}
}