package org.goafabric.calleeservice.controller

import io.grpc.stub.StreamObserver
import io.quarkus.grpc.GrpcService
import io.smallrye.mutiny.Uni
import jakarta.inject.Singleton
import org.goafabric.calleeservice.logic.CalleeLogic
import org.goafabric.proto.CalleeGrpc
import org.goafabric.proto.CalleeReply
import org.goafabric.proto.CalleeRequest
import org.goafabric.proto.HelloReply

//grpcurl -d '{"name":"Heisenberg"}' -plaintext localhost:50900 Callee.SayMyName
@GrpcService
@Singleton
class CalleeGrpcController(private val calleeLogic: CalleeLogic) : CalleeGrpc.CalleeImplBase() {
    override fun sayMyName(request: CalleeRequest, responseObserver: StreamObserver<CalleeReply>) {
        Uni.createFrom().item {
            val callee = calleeLogic.sayMyName(request.name)
            CalleeReply.newBuilder()
                .setId(callee.id)
                .setMessage(callee.message) .build()
        }
    }
}