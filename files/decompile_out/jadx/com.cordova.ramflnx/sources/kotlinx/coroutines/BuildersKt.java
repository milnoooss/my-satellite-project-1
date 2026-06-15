package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"kotlinx/coroutines/BuildersKt__BuildersKt", "kotlinx/coroutines/BuildersKt__Builders_commonKt"}, k = 4, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class BuildersKt {
    public static final Deferred async(CoroutineScope $this$async, CoroutineContext context, CoroutineStart start, Function2 block) {
        return BuildersKt__Builders_commonKt.async($this$async, context, start, block);
    }

    public static /* synthetic */ Deferred async$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineContext, coroutineStart, function2, i, obj);
    }

    public static final Object invoke(CoroutineDispatcher $this$invoke, Function2 block, Continuation $completion) {
        return BuildersKt__Builders_commonKt.invoke($this$invoke, block, $completion);
    }

    public static final Job launch(CoroutineScope $this$launch, CoroutineContext context, CoroutineStart start, Function2 block) {
        return BuildersKt__Builders_commonKt.launch($this$launch, context, start, block);
    }

    public static /* synthetic */ Job launch$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, coroutineStart, function2, i, obj);
    }

    public static final Object runBlocking(CoroutineContext context, Function2 block) throws InterruptedException {
        return BuildersKt__BuildersKt.runBlocking(context, block);
    }

    public static /* synthetic */ Object runBlocking$default(CoroutineContext coroutineContext, Function2 function2, int i, Object obj) throws InterruptedException {
        return BuildersKt__BuildersKt.runBlocking$default(coroutineContext, function2, i, obj);
    }

    public static final Object withContext(CoroutineContext context, Function2 block, Continuation $completion) {
        return BuildersKt__Builders_commonKt.withContext(context, block, $completion);
    }
}
