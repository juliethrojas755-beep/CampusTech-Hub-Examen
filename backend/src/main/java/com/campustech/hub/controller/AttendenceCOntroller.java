
+import com.campustech.hub.dto.AttendanceRequest;
 import com.campustech.hub.dto.EnrollmentResponse;
 import com.campustech.hub.exception.ErrorResponse;
 import com.campustech.hub.service.EnrollmentService;
@@ -9,6 +10,7 @@ import io.swagger.v3.oas.annotations.media.Schema;
 import io.swagger.v3.oas.annotations.responses.ApiResponse;
 import io.swagger.v3.oas.annotations.responses.ApiResponses;
 import io.swagger.v3.oas.annotations.tags.Tag;
+import jakarta.validation.Valid;
 import org.springframework.http.HttpHeaders;
 import org.springframework.http.HttpStatus;
 import org.springframework.http.MediaType;
@@ -17,8 +19,10 @@ import org.springframework.http.ResponseEntity;
 import org.springframework.security.core.Authentication;
 import org.springframework.web.bind.annotation.DeleteMapping;
 import org.springframework.web.bind.annotation.GetMapping;
+import org.springframework.web.bind.annotation.PatchMapping;
 import org.springframework.web.bind.annotation.PathVariable;
 import org.springframework.web.bind.annotation.PostMapping;
+import org.springframework.web.bind.annotation.RequestBody;
 import org.springframework.web.bind.annotation.RequestMapping;
 import org.springframework.web.bind.annotation.RestController;
 
public class EnrollmentController {
         return ResponseEntity.ok(
                 enrollmentService.attendeesByWorkshop(workshopId));
     }
+
+    @PatchMapping("/workshops/{workshopId}/enrollments/{userId}/attendance")
+    @Operation(
+            summary = "Registrar asistencia real",
+            description = "Marca si el usuario asistió al taller. "
+                    + "El taller debe estar EN_CURSO o FINALIZADO. Solo ADMIN"
+    )
+    @ApiResponses({
+            @ApiResponse(responseCode = "200",
+                    description = "Asistencia actualizada"),
+            @ApiResponse(responseCode = "400",
+                    description = "Datos inválidos"),
+            @ApiResponse(responseCode = "401",
+                    description = "Token ausente o inválido"),
+            @ApiResponse(responseCode = "403",
+                    description = "El usuario no tiene rol ADMIN"),
+            @ApiResponse(responseCode = "404",
+                    description = "Inscripción no encontrada"),
+            @ApiResponse(responseCode = "409",
+                    description = "El taller no está EN_CURSO ni FINALIZADO")
+    })
+    public ResponseEntity<EnrollmentResponse> updateAttendance(
+            @PathVariable("workshopId") Long workshopId,
+            @PathVariable("userId") Long userId,
+            @Valid @RequestBody AttendanceRequest request) {
+
+        return ResponseEntity.ok(
+                enrollmentService.updateAttendance(
+                        workshopId, userId, request));
+    }
 }
 public class SecurityConfig {
                         .requestMatchers(HttpMethod.GET, "/api/workshops/{workshopId}/enrollments/export")
                                 .hasRole("ADMIN")
 
+                        .requestMatchers(HttpMethod.PATCH, "/api/workshops/{workshopId}/enrollments/{userId}/attendance")
+                                .hasRole("ADMIN")
+
                         .anyRequest().denyAll())
                 .authenticationProvider(authenticationProvider)
                 .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);


