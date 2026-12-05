package com.testpilot.ai.service;

import com.testpilot.ai.dto.RequirementRequest;
import com.testpilot.ai.dto.RequirementResponse;
import com.testpilot.ai.entity.Requirement;
import com.testpilot.ai.exception.ResourceNotFoundException;
import com.testpilot.ai.mapper.RequirementMapper;
import com.testpilot.ai.repository.RequirementRepository;
import com.testpilot.ai.user.User;
import com.testpilot.ai.user.UserRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RequirementService {

    private final RequirementRepository requirementRepository;
    private final RequirementMapper requirementMapper;
    private final UserRepository userRepository;

    public RequirementService(RequirementRepository requirementRepository, RequirementMapper requirementMapper,
                              UserRepository userRepository){
        this.requirementRepository = requirementRepository;
        this.requirementMapper = requirementMapper;
        this.userRepository = userRepository;
    }

    public RequirementResponse saveRequirement(RequirementRequest request, String email) {
        User user = userRepository.findByEmail(email).
                orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Requirement requirement = requirementMapper.toEntity(request);
        requirement.setUser(user);
        Requirement savedRequirement = requirementRepository.save(requirement);
        return requirementMapper.toResponse(savedRequirement);
    }

    public List<RequirementResponse> getAllRequirements(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<Requirement> requirements = requirementRepository.findByUser_Id(user.getId());
        List<RequirementResponse> responses = new ArrayList<>();
        for (Requirement requirement : requirements){
            responses.add(requirementMapper.toResponse(requirement));
        }
        return responses;
    }

    public RequirementResponse updateRequirement(Long id, RequirementRequest request, String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Requirement not found"));
        Requirement existingRequirement = requirementRepository.findByIdAndUserId(id,user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Requirement not found"));
        existingRequirement.setDescription(request.getDescription());
        existingRequirement.setTitle(request.getTitle());
        Requirement updatedRequirement = requirementRepository.save(existingRequirement);
        return requirementMapper.toResponse(updatedRequirement);
    }

    public void deleteRequirement(Long id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Requirement existingRequirement = requirementRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Requirement not found"));
        requirementRepository.delete(existingRequirement);
    }

    public RequirementResponse getSingleRequirement(Long id, String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Requirement existingRequirement = requirementRepository.findByIdAndUserId(id,user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Requirement not found"));
        return requirementMapper.toResponse(existingRequirement);
    }

//We replace this with RequiremnetMapper interface it will do also same work what these methods are doing
//    public Requirement convertToEntity(RequirementRequest request) {
//        Requirement requirement = new Requirement();
//        requirement.setTitle(request.getTitle());
//        requirement.setDescription(request.getDescription());
//        return requirement;
//    }
//
//    public RequirementResponse convertToResponse(Requirement requirement) {
//        RequirementResponse response = new RequirementResponse();
//        response.setId(requirement.getId());
//        response.setTitle(requirement.getTitle());
//        response.setDescription(requirement.getDescription());
//        response.setStatus(requirement.getStatus());
//        return response;
//    }
}
