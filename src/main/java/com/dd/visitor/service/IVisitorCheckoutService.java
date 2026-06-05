package com.dd.visitor.service;

import com.dd.visitor.dto.VisitorResponseDTO;

public interface IVisitorCheckoutService {
    VisitorResponseDTO processCheckout(String badgeNumber);
}