package com.bridgelabz.employeepayrollapp.dto;

// Every REST call answers with this JSON: {"message": "...", "data": ...}
public record ResponseDTO(String message, Object data) {
}
