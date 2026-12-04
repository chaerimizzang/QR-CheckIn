
package com.qrcheckin.attendance;

import com.qrcheckin.auth.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/courses/{courseId}/attendance")
public class AttendanceStatisticsController {

    private final AttendanceStatisticsService statisticsService;

    public AttendanceStatisticsController(
            AttendanceStatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/statistics")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AttendanceStatisticsResponse> getStatistics(
            @PathVariable Long courseId,
            @AuthenticationPrincipal AuthUser admin) {

        AttendanceStatisticsResponse response =
                statisticsService.getStatistics(courseId, admin);

        return ResponseEntity.ok(response);
    }
}
