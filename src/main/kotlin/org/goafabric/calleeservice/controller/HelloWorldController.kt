package org.goafabric.calleeservice.controller

import io.quarkus.grpc.GrpcService
import io.smallrye.mutiny.Uni
import jakarta.inject.Singleton
import org.goafabric.proto.HelloReply
import org.goafabric.proto.HelloRequest
import org.goafabric.proto.MutinyHelloWorldGrpc

@GrpcService
@Singleton
class HelloWorldController : MutinyHelloWorldGrpc.HelloWorldImplBase() {
    override fun sayHello(request: HelloRequest): Uni<HelloReply> =
        Uni.createFrom().item {
            HelloReply.newBuilder().setMessage("Hello " + request.name).build()
        }
}
