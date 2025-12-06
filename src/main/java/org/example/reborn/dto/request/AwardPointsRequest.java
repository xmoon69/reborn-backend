package org.example.reborn.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.Points;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AwardPointsRequest {

    @NotEmpty(message = "User IDs are required")
    private List<Long> userIds;

    @NotNull(message = "Amount is required")
    private Integer amount;

    @NotNull(message = "Transaction type is required")
    private Points.TransactionType type;

    @NotNull(message = "Reason is required")
    private String reason;

    private Long raidId; // Optional: link to specific raid
}
