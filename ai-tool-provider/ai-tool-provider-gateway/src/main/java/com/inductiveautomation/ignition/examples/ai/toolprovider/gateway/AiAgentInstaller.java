package com.inductiveautomation.ignition.examples.ai.toolprovider.gateway;

import com.inductiveautomation.ai.agent.common.primitive.PrimitiveId;
import com.inductiveautomation.ai.agent.gateway.AiAgentGatewayHook;
import com.inductiveautomation.ignition.gateway.model.GatewayContext;

/// Registers this module's tools with the Catalyst Agent module on setup, and unregisters them on shutdown.
public class AiAgentInstaller {

    /// Identifies this module's tools to the AI Agents module. Agents enable tools by this id, which is shown as
    /// `"<moduleId>/<typeId>"`, e.g. `"com.inductiveautomation.ignition.examples.ai-tool-provider/example"`.
    public static final PrimitiveId PRIMITIVE_ID =
        new PrimitiveId("com.inductiveautomation.ignition.examples.ai-tool-provider", "example");

    public static void setup(GatewayContext context) {
        AiAgentGatewayHook.get(context).ifPresent(hook ->
            hook.getPrimitiveProviderRegistry().register(PRIMITIVE_ID, new ExampleToolProvider(context))
        );
    }

    public static void shutdown(GatewayContext context) {
        AiAgentGatewayHook.get(context).ifPresent(hook ->
            hook.getPrimitiveProviderRegistry().unregister(PRIMITIVE_ID)
        );
    }

}
