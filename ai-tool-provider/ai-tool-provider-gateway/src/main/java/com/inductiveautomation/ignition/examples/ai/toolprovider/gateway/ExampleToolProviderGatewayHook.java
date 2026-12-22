package com.inductiveautomation.ignition.examples.ai.toolprovider.gateway;

import com.inductiveautomation.ignition.common.licensing.LicenseState;
import com.inductiveautomation.ignition.gateway.model.AbstractGatewayModuleHook;
import com.inductiveautomation.ignition.gateway.model.GatewayContext;

public class ExampleToolProviderGatewayHook extends AbstractGatewayModuleHook {
    private GatewayContext context;

    @Override
    public void setup(GatewayContext context) {
        this.context = context;
        AiAgentInstaller.setup(context);
    }

    @Override
    public void startup(LicenseState activationState) {
        // Tools are registered in setup(); nothing needs to start here.
    }

    @Override
    public void shutdown() {
        AiAgentInstaller.shutdown(context);
    }
}
