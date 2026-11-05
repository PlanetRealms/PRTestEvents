# PRTestEvents

Shared typed RPC request contracts for PlanetRealms test probes. The proxy and the
test orchestrator import **the same request types**; neither side defines local
wire adapters.

The `proxy` module provides `GetPlayerServerRequest`,
`GetRegisteredServersRequest`, and `SendPlayerToServerRequest` in
`com.planetrealms.testevents.proxy.request`. They implement PREvents'
`RPCRequest<R>`, expose `originInstanceId` and a typed response, and are
transmitted on the **test** RabbitMQ exchange (separate from production
`PRCommunication`). The `backend` module is reserved for backend probes.

## Build and publish

Publish `PREvents` and `PRProtocol-all` to Maven Local first, then run:

```bash
./gradlew build publishToMavenLocal
```

PRProxy and PRTestOrchestrator must use the newly published
`PRTestEvents-proxy:0.1-SNAPSHOT` artifact, not the old `RPCEvent` contracts.
This is a breaking change; no mixed-version compatibility is provided.
