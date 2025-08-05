package com.connectpro.chat.dto;

import java.util.List;

public record ChatCreateRequest(String name, Long ownerId, List<Long> memberIds) {}
