package com.mohnish.bfhl.service;

import com.mohnish.bfhl.dto.BFHLRequest;
import com.mohnish.bfhl.dto.BFHLResponse;

public interface BFHLService {

    BFHLResponse processData(BFHLRequest request);

}