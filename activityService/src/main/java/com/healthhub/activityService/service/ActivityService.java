package com.healthhub.activityService.service;

import com.healthhub.activityService.dto.ActivityRequest;
import com.healthhub.activityService.dto.ActivityResponse;
import com.healthhub.activityService.model.Activity;
import com.healthhub.activityService.repo.ActivityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ActivityService {

    @Autowired
    ActivityRepository activityRepository;

    @Autowired
    UserValidationService userValidationService;

    @Autowired
    KafkaTemplate<String, Activity> kafkaTemplate;

    @Value("${kafka.topic.name}")
    private String topicName;
    public ActivityResponse trackActivity(ActivityRequest request) {

            boolean isValidUser = userValidationService.validateUser(request.getUserId());
            if (!isValidUser) {
                throw new RuntimeException("Invalid User: " + request.getUserId());
            }
            Activity activity = Activity.builder()
                    .userId(request.getUserId())
                    .type(request.getType())
                    .duration(request.getDuration())
                    .caloriesBurned(request.getCaloriesBurned())
                    .startTime(request.getStartTime())
                    .additionalMetrics(request.getAdditionalMetrics())
                    .build();

            Activity savedActivity = activityRepository.save(activity);

            // Publish to kafka for AI Processing
            try {
                kafkaTemplate.send(topicName, savedActivity.getUserId(), savedActivity);
            } catch(Exception e) {
                log.error("Failed to publish activity to RabbitMQ : ", e);
            }

            return mapToResponse(savedActivity);

    }

    private ActivityResponse mapToResponse(Activity activity){
        ActivityResponse response = new ActivityResponse();
        response.setId(activity.getId());
        response.setUserId(activity.getUserId());
        response.setType(activity.getType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());
        return response;
    }

    public List<ActivityResponse> getUserActivities(String userId) {
      List<Activity> activities =   activityRepository.findByUserId(userId);
      return activities.stream()
              .map(this::mapToResponse)
              .collect(Collectors.toList());

    }

    public ActivityResponse getActivityById(String activityId) {
        return activityRepository.findById(activityId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Activity not found with id: " + activityId));

    }
}
