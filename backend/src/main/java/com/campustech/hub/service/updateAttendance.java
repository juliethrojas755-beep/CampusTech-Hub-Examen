
 package com.campustech.hub.service;
 
+import com.campustech.hub.dto.AttendanceRequest;
 import com.campustech.hub.dto.EnrollmentMapper;
 import com.campustech.hub.dto.EnrollmentResponse;
 import com.campustech.hub.exception.BusinessRuleException;
 public class EnrollmentService {
                 .toList();
     }
 
+    @Transactional
+    public EnrollmentResponse updateAttendance(
+            Long workshopId, Long userId, AttendanceRequest request) {
+
+        Enrollment enrollment = enrollmentRepository
+                .findByUserIdAndWorkshopId(userId, workshopId)
+                .orElseThrow(() -> new ResourceNotFoundException(
+                        "Inscripción no encontrada"));
+
+        WorkshopStatus status = enrollment.getWorkshop().getStatus();
+        if (status != WorkshopStatus.EN_CURSO
+                && status != WorkshopStatus.FINALIZADO) {
+            throw new BusinessRuleException(
+                    "Solo se puede registrar asistencia en talleres en curso o finalizados");
+        }
+
+        enrollment.setAttended(request.attended());
+        return EnrollmentMapper.toResponse(enrollment);
+    }
+
     // Buscar el taller aplicando bloqueo pesimista.
     private Workshop findWorkshopForUpdate(Long workshopId) {
 
-- 

