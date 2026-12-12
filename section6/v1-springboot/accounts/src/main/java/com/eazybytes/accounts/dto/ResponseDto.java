package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "Response",
        description = "Account number of the customer"
)
public class ResponseDto {

    @Schema(
            description = "Status code in response",
            example = "200"
    )
    private String statusCode;

    @Schema(
            description = "Status Msg in response",
            example = "OK"
    )
    private String statusMsg;
}
