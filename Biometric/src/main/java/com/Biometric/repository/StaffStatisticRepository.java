package com.Biometric.repository;

import com.Biometric.entity.OriginalImage;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffStatisticRepository extends JpaRepository<OriginalImage, Long> {

    @Query("""
                SELECT
                    oi.staffId,
                    COUNT(DISTINCT oi.id),
                    COUNT(l.id),
                    SUM(CASE WHEN l.eyeSide = 'LEFT_EYE' THEN 1 ELSE 0 END),
                    SUM(CASE WHEN l.eyeSide = 'RIGHT_EYE' THEN 1 ELSE 0 END)
                FROM OriginalImage oi
                LEFT JOIN Label l ON l.originalImage.id = oi.id
                WHERE oi.staffId IN :staffIds
                GROUP BY oi.staffId
            """)
    List<Object[]> getStatisticsByStaffIds(List<Long> staffIds);

}
