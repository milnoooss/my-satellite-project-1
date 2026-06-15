package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* compiled from: Delay.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "result", "Lkotlinx/coroutines/channels/ChannelResult;", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref.ObjectRef $lastValue;
    final /* synthetic */ ReceiveChannel $ticker;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2$1$1(Ref.ObjectRef objectRef, ReceiveChannel receiveChannel, Continuation continuation) {
        super(2, continuation);
        this.$lastValue = objectRef;
        this.$ticker = receiveChannel;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, continuation);
        flowKt__DelayKt$sample$2$1$1.L$0 = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke-WpGqRn0(((ChannelResult) obj).unbox-impl(), (Continuation) obj2);
    }

    public final Object invoke-WpGqRn0(Object obj, Continuation continuation) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(ChannelResult.box-impl(obj), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Object $this$onSuccess_u2dWpGqRn0$iv = ((ChannelResult) this.L$0).unbox-impl();
                Ref.ObjectRef objectRef = this.$lastValue;
                if (!($this$onSuccess_u2dWpGqRn0$iv instanceof ChannelResult.Failed)) {
                    objectRef.element = $this$onSuccess_u2dWpGqRn0$iv;
                }
                ReceiveChannel receiveChannel = this.$ticker;
                Ref.ObjectRef objectRef2 = this.$lastValue;
                if ($this$onSuccess_u2dWpGqRn0$iv instanceof ChannelResult.Failed) {
                    Throwable it = ChannelResult.exceptionOrNull-impl($this$onSuccess_u2dWpGqRn0$iv);
                    if (it != null) {
                        throw it;
                    }
                    receiveChannel.cancel(new ChildCancelledException());
                    objectRef2.element = NullSurrogateKt.DONE;
                }
                Object $this$onFailure_u2dWpGqRn0$iv = Unit.INSTANCE;
                return $this$onFailure_u2dWpGqRn0$iv;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
