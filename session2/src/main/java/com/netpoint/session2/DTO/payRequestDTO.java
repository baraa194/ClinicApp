package com.netpoint.session2.DTO;

import com.netpoint.session2.Enum.PaymentMethod;
import com.netpoint.session2.Enum.PaymentStatus;
import lombok.Data;

@Data
public class payRequestDTO {

    private PaymentMethod paymentMethod;

}
