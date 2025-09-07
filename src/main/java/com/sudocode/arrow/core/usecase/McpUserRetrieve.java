package com.sudocode.arrow.core.usecase;

import com.sudocode.arrow.core.model.Mcp;

public interface McpUserRetrieve {

    Mcp findById(String id);

}
