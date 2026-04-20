package repository;

import model.Assignment;

import java.util.*;

public class AssignmentRepo {

    private static final Map<String, LinkedHashSet<Assignment>> assignmentsStorage = new HashMap<>();

    public Set<Assignment> getAssignmentsByCourseId(String courseId){
        return Collections.unmodifiableSet(assignmentsStorage.getOrDefault(courseId, new LinkedHashSet<>()));
    }

    public void addAssignment(String courseId, Assignment assignment){
        assignmentsStorage.computeIfAbsent(courseId, k -> new LinkedHashSet<>()).add(assignment);
    }

    public boolean removeAssignment(String courseId, String assignmentId){
        Set<Assignment> assignments = assignmentsStorage.get(courseId);
        if(assignments == null ||assignments.isEmpty()){
            return false;
        }
        return assignments.removeIf(a -> assignmentId.equals(a.getId()));
    }

    public Assignment findAssignment(String courseId, String assignmentId){
        Set<Assignment> assignments = getAssignmentsByCourseId(courseId);
        if(assignments == null ||assignments.isEmpty()){
            return null;
        }

        return assignments.stream().filter(assign -> assignmentId.equals(assign.getId())).findFirst().orElse(null);
    }

}
