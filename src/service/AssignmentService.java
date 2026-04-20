package service;

import model.Assignment;
import repository.AssignmentRepo;

import java.util.Set;

public class AssignmentService {

    private final AssignmentRepo assignmentRepo = new AssignmentRepo();

    public Set<Assignment> getAssignments(String courseId){
        return assignmentRepo.getAssignmentsByCourseId(courseId);
    }

    public void addAssignment(String courseId, Assignment assignment){
        if(assignment == null){
            System.out.println("Assignment cannot be null");
            return;
        }

        assignmentRepo.addAssignment(courseId,assignment);
    }

    public Assignment findAssignment(String courseId, String assignmentId){
        return assignmentRepo.findAssignment(courseId,assignmentId);
    }

    public boolean deleteAssignment(String courseId, String assignmentId){
        return assignmentRepo.removeAssignment(courseId, assignmentId);
    }
}
