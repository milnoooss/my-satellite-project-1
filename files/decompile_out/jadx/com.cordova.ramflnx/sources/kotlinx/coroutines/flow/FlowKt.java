package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ReceiveChannel;

@Metadata(d1 = {"kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__ShareKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt"}, k = 4, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class FlowKt {
    public static final String DEFAULT_CONCURRENCY_PROPERTY_NAME = "kotlinx.coroutines.flow.defaultConcurrency";

    public static final Flow asFlow(Iterable $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(Iterator $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(Function0 $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(Function1 $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(IntRange $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(LongRange $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(Sequence $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow")
    public static final Flow asFlow(BroadcastChannel $this$asFlow) {
        return FlowKt__ChannelsKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(int[] $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(long[] $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final Flow asFlow(Object[] $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }

    public static final SharedFlow asSharedFlow(MutableSharedFlow $this$asSharedFlow) {
        return FlowKt__ShareKt.asSharedFlow($this$asSharedFlow);
    }

    public static final StateFlow asStateFlow(MutableStateFlow $this$asStateFlow) {
        return FlowKt__ShareKt.asStateFlow($this$asStateFlow);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    public static final /* synthetic */ Flow buffer(Flow $this$buffer, int capacity) {
        return FlowKt__ContextKt.buffer($this$buffer, capacity);
    }

    public static final Flow buffer(Flow $this$buffer, int capacity, BufferOverflow onBufferOverflow) {
        return FlowKt__ContextKt.buffer($this$buffer, capacity, onBufferOverflow);
    }

    public static /* synthetic */ Flow buffer$default(Flow flow, int i, int i2, Object obj) {
        return FlowKt__ContextKt.buffer$default(flow, i, i2, obj);
    }

    public static /* synthetic */ Flow buffer$default(Flow flow, int i, BufferOverflow bufferOverflow, int i2, Object obj) {
        return FlowKt__ContextKt.buffer$default(flow, i, bufferOverflow, i2, obj);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStared.Lazily' argument'", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, Int.MAX_VALUE, started = SharingStared.Lazily)", imports = {}))
    public static final Flow cache(Flow $this$cache) {
        return FlowKt__MigrationKt.cache($this$cache);
    }

    public static final Flow callbackFlow(Function2 block) {
        return FlowKt__BuildersKt.callbackFlow(block);
    }

    public static final Flow cancellable(Flow $this$cancellable) {
        return FlowKt__ContextKt.cancellable($this$cancellable);
    }

    public static final Flow catch(Flow $this$catch, Function3 action) {
        return FlowKt__ErrorsKt.catch($this$catch, action);
    }

    public static final Object catchImpl(Flow $this$catchImpl, FlowCollector collector, Continuation $completion) {
        return FlowKt__ErrorsKt.catchImpl($this$catchImpl, collector, $completion);
    }

    public static final Flow channelFlow(Function2 block) {
        return FlowKt__BuildersKt.channelFlow(block);
    }

    public static final Object collect(Flow $this$collect, Continuation $completion) {
        return FlowKt__CollectKt.collect($this$collect, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Backwards compatibility with JS and K/N")
    public static final /* synthetic */ Object collect(Flow $this$collect, Function2 action, Continuation $completion) {
        return FlowKt__CollectKt.collect($this$collect, action, $completion);
    }

    public static final Object collectIndexed(Flow $this$collectIndexed, Function3 action, Continuation $completion) {
        return FlowKt__CollectKt.collectIndexed($this$collectIndexed, action, $completion);
    }

    public static final Object collectLatest(Flow $this$collectLatest, Function2 action, Continuation $completion) {
        return FlowKt__CollectKt.collectLatest($this$collectLatest, action, $completion);
    }

    public static final Object collectWhile(Flow $this$collectWhile, Function2 predicate, Continuation $completion) {
        return FlowKt__LimitKt.collectWhile($this$collectWhile, predicate, $completion);
    }

    public static final /* synthetic */ Flow combine(Iterable flows, Function2 transform) {
        return FlowKt__ZipKt.combine(flows, transform);
    }

    public static final Flow combine(Flow flow, Flow flow2, Function3 transform) {
        return FlowKt__ZipKt.combine(flow, flow2, transform);
    }

    public static final Flow combine(Flow flow, Flow flow2, Flow flow3, Function4 transform) {
        return FlowKt__ZipKt.combine(flow, flow2, flow3, transform);
    }

    public static final Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 transform) {
        return FlowKt__ZipKt.combine(flow, flow2, flow3, flow4, transform);
    }

    public static final Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function6 transform) {
        return FlowKt__ZipKt.combine(flow, flow2, flow3, flow4, flow5, transform);
    }

    public static final /* synthetic */ Flow combine(Flow[] flows, Function2 transform) {
        return FlowKt__ZipKt.combine(flows, transform);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "this.combine(other, transform)", imports = {}))
    public static final Flow combineLatest(Flow $this$combineLatest, Flow other, Function3 transform) {
        return FlowKt__MigrationKt.combineLatest($this$combineLatest, other, transform);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, transform)", imports = {}))
    public static final Flow combineLatest(Flow $this$combineLatest, Flow other, Flow other2, Function4 transform) {
        return FlowKt__MigrationKt.combineLatest($this$combineLatest, other, other2, transform);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    public static final Flow combineLatest(Flow $this$combineLatest, Flow other, Flow other2, Flow other3, Function5 transform) {
        return FlowKt__MigrationKt.combineLatest($this$combineLatest, other, other2, other3, transform);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    public static final Flow combineLatest(Flow $this$combineLatest, Flow other, Flow other2, Flow other3, Flow other4, Function6 transform) {
        return FlowKt__MigrationKt.combineLatest($this$combineLatest, other, other2, other3, other4, transform);
    }

    public static final /* synthetic */ Flow combineTransform(Iterable flows, Function3 transform) {
        return FlowKt__ZipKt.combineTransform(flows, transform);
    }

    public static final Flow combineTransform(Flow flow, Flow flow2, Function4 transform) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, transform);
    }

    public static final Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Function5 transform) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, flow3, transform);
    }

    public static final Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function6 transform) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, flow3, flow4, transform);
    }

    public static final Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function7 transform) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, flow3, flow4, flow5, transform);
    }

    public static final /* synthetic */ Flow combineTransform(Flow[] flows, Function3 transform) {
        return FlowKt__ZipKt.combineTransform(flows, transform);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @ReplaceWith(expression = "let(transformer)", imports = {}))
    public static final Flow compose(Flow $this$compose, Function1 transformer) {
        return FlowKt__MigrationKt.compose($this$compose, transformer);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    public static final Flow concatMap(Flow $this$concatMap, Function1 mapper) {
        return FlowKt__MigrationKt.concatMap($this$concatMap, mapper);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @ReplaceWith(expression = "onCompletion { emit(value) }", imports = {}))
    public static final Flow concatWith(Flow $this$concatWith, Object value) {
        return FlowKt__MigrationKt.concatWith($this$concatWith, value);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onCompletion { if (it == null) emitAll(other) }", imports = {}))
    public static final Flow concatWith(Flow $this$concatWith, Flow other) {
        return FlowKt__MigrationKt.concatWith($this$concatWith, other);
    }

    public static final Flow conflate(Flow $this$conflate) {
        return FlowKt__ContextKt.conflate($this$conflate);
    }

    public static final Flow consumeAsFlow(ReceiveChannel $this$consumeAsFlow) {
        return FlowKt__ChannelsKt.consumeAsFlow($this$consumeAsFlow);
    }

    public static final Object count(Flow $this$count, Continuation $completion) {
        return FlowKt__CountKt.count($this$count, $completion);
    }

    public static final Object count(Flow $this$count, Function2 predicate, Continuation $completion) {
        return FlowKt__CountKt.count($this$count, predicate, $completion);
    }

    public static final Flow debounce(Flow $this$debounce, long timeoutMillis) {
        return FlowKt__DelayKt.debounce($this$debounce, timeoutMillis);
    }

    public static final Flow debounce(Flow $this$debounce, Function1 timeoutMillis) {
        return FlowKt__DelayKt.debounce($this$debounce, timeoutMillis);
    }

    public static final Flow debounce-HG0u8IE(Flow $this$debounce_u2dHG0u8IE, long timeout) {
        return FlowKt__DelayKt.debounce-HG0u8IE($this$debounce_u2dHG0u8IE, timeout);
    }

    public static final Flow debounceDuration(Flow $this$debounce, Function1 timeout) {
        return FlowKt__DelayKt.debounceDuration($this$debounce, timeout);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onEach { delay(timeMillis) }", imports = {}))
    public static final Flow delayEach(Flow $this$delayEach, long timeMillis) {
        return FlowKt__MigrationKt.delayEach($this$delayEach, timeMillis);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onStart { delay(timeMillis) }", imports = {}))
    public static final Flow delayFlow(Flow $this$delayFlow, long timeMillis) {
        return FlowKt__MigrationKt.delayFlow($this$delayFlow, timeMillis);
    }

    public static final Flow distinctUntilChanged(Flow $this$distinctUntilChanged) {
        return FlowKt__DistinctKt.distinctUntilChanged($this$distinctUntilChanged);
    }

    public static final Flow distinctUntilChanged(Flow $this$distinctUntilChanged, Function2 areEquivalent) {
        return FlowKt__DistinctKt.distinctUntilChanged($this$distinctUntilChanged, areEquivalent);
    }

    public static final Flow distinctUntilChangedBy(Flow $this$distinctUntilChangedBy, Function1 keySelector) {
        return FlowKt__DistinctKt.distinctUntilChangedBy($this$distinctUntilChangedBy, keySelector);
    }

    public static final Flow drop(Flow $this$drop, int count) {
        return FlowKt__LimitKt.drop($this$drop, count);
    }

    public static final Flow dropWhile(Flow $this$dropWhile, Function2 predicate) {
        return FlowKt__LimitKt.dropWhile($this$dropWhile, predicate);
    }

    public static final Object emitAll(FlowCollector $this$emitAll, ReceiveChannel channel, Continuation $completion) {
        return FlowKt__ChannelsKt.emitAll($this$emitAll, channel, $completion);
    }

    public static final Object emitAll(FlowCollector $this$emitAll, Flow flow, Continuation $completion) {
        return FlowKt__CollectKt.emitAll($this$emitAll, flow, $completion);
    }

    public static final Flow emptyFlow() {
        return FlowKt__BuildersKt.emptyFlow();
    }

    public static final void ensureActive(FlowCollector $this$ensureActive) {
        FlowKt__EmittersKt.ensureActive($this$ensureActive);
    }

    public static final Flow filter(Flow $this$filter, Function2 predicate) {
        return FlowKt__TransformKt.filter($this$filter, predicate);
    }

    public static final /* synthetic */ Flow filterIsInstance(Flow $this$filterIsInstance) {
        return FlowKt__TransformKt.filterIsInstance($this$filterIsInstance);
    }

    public static final Flow filterNot(Flow $this$filterNot, Function2 predicate) {
        return FlowKt__TransformKt.filterNot($this$filterNot, predicate);
    }

    public static final Flow filterNotNull(Flow $this$filterNotNull) {
        return FlowKt__TransformKt.filterNotNull($this$filterNotNull);
    }

    public static final Object first(Flow $this$first, Continuation $completion) {
        return FlowKt__ReduceKt.first($this$first, $completion);
    }

    public static final Object first(Flow $this$first, Function2 predicate, Continuation $completion) {
        return FlowKt__ReduceKt.first($this$first, predicate, $completion);
    }

    public static final Object firstOrNull(Flow $this$firstOrNull, Continuation $completion) {
        return FlowKt__ReduceKt.firstOrNull($this$firstOrNull, $completion);
    }

    public static final Object firstOrNull(Flow $this$firstOrNull, Function2 predicate, Continuation $completion) {
        return FlowKt__ReduceKt.firstOrNull($this$firstOrNull, predicate, $completion);
    }

    public static final ReceiveChannel fixedPeriodTicker(CoroutineScope $this$fixedPeriodTicker, long delayMillis, long initialDelayMillis) {
        return FlowKt__DelayKt.fixedPeriodTicker($this$fixedPeriodTicker, delayMillis, initialDelayMillis);
    }

    public static /* synthetic */ ReceiveChannel fixedPeriodTicker$default(CoroutineScope coroutineScope, long j, long j2, int i, Object obj) {
        return FlowKt__DelayKt.fixedPeriodTicker$default(coroutineScope, j, j2, i, obj);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue is 'flatMapConcat'", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    public static final Flow flatMap(Flow $this$flatMap, Function2 mapper) {
        return FlowKt__MigrationKt.flatMap($this$flatMap, mapper);
    }

    public static final Flow flatMapConcat(Flow $this$flatMapConcat, Function2 transform) {
        return FlowKt__MergeKt.flatMapConcat($this$flatMapConcat, transform);
    }

    public static final Flow flatMapLatest(Flow $this$flatMapLatest, Function2 transform) {
        return FlowKt__MergeKt.flatMapLatest($this$flatMapLatest, transform);
    }

    public static final Flow flatMapMerge(Flow $this$flatMapMerge, int concurrency, Function2 transform) {
        return FlowKt__MergeKt.flatMapMerge($this$flatMapMerge, concurrency, transform);
    }

    public static /* synthetic */ Flow flatMapMerge$default(Flow flow, int i, Function2 function2, int i2, Object obj) {
        return FlowKt__MergeKt.flatMapMerge$default(flow, i, function2, i2, obj);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    public static final Flow flatten(Flow $this$flatten) {
        return FlowKt__MigrationKt.flatten($this$flatten);
    }

    public static final Flow flattenConcat(Flow $this$flattenConcat) {
        return FlowKt__MergeKt.flattenConcat($this$flattenConcat);
    }

    public static final Flow flattenMerge(Flow $this$flattenMerge, int concurrency) {
        return FlowKt__MergeKt.flattenMerge($this$flattenMerge, concurrency);
    }

    public static /* synthetic */ Flow flattenMerge$default(Flow flow, int i, int i2, Object obj) {
        return FlowKt__MergeKt.flattenMerge$default(flow, i, i2, obj);
    }

    public static final Flow flow(Function2 block) {
        return FlowKt__BuildersKt.flow(block);
    }

    public static final Flow flowCombine(Flow $this$combine, Flow flow, Function3 transform) {
        return FlowKt__ZipKt.flowCombine($this$combine, flow, transform);
    }

    public static final Flow flowCombineTransform(Flow $this$combineTransform, Flow flow, Function4 transform) {
        return FlowKt__ZipKt.flowCombineTransform($this$combineTransform, flow, transform);
    }

    public static final Flow flowOf(Object value) {
        return FlowKt__BuildersKt.flowOf(value);
    }

    public static final Flow flowOf(Object... elements) {
        return FlowKt__BuildersKt.flowOf(elements);
    }

    public static final Flow flowOn(Flow $this$flowOn, CoroutineContext context) {
        return FlowKt__ContextKt.flowOn($this$flowOn, context);
    }

    public static final Object fold(Flow $this$fold, Object initial, Function3 operation, Continuation $completion) {
        return FlowKt__ReduceKt.fold($this$fold, initial, operation, $completion);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @ReplaceWith(expression = "collect(action)", imports = {}))
    public static final void forEach(Flow $this$forEach, Function2 action) {
        FlowKt__MigrationKt.forEach($this$forEach, action);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return FlowKt__MergeKt.getDEFAULT_CONCURRENCY();
    }

    public static /* synthetic */ void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
        FlowKt__MergeKt.getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations();
    }

    public static final Object last(Flow $this$last, Continuation $completion) {
        return FlowKt__ReduceKt.last($this$last, $completion);
    }

    public static final Object lastOrNull(Flow $this$lastOrNull, Continuation $completion) {
        return FlowKt__ReduceKt.lastOrNull($this$lastOrNull, $completion);
    }

    public static final Job launchIn(Flow $this$launchIn, CoroutineScope scope) {
        return FlowKt__CollectKt.launchIn($this$launchIn, scope);
    }

    public static final Flow map(Flow $this$map, Function2 transform) {
        return FlowKt__TransformKt.map($this$map, transform);
    }

    public static final Flow mapLatest(Flow $this$mapLatest, Function2 transform) {
        return FlowKt__MergeKt.mapLatest($this$mapLatest, transform);
    }

    public static final Flow mapNotNull(Flow $this$mapNotNull, Function2 transform) {
        return FlowKt__TransformKt.mapNotNull($this$mapNotNull, transform);
    }

    public static final Flow merge(Iterable $this$merge) {
        return FlowKt__MergeKt.merge($this$merge);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    public static final Flow merge(Flow $this$merge) {
        return FlowKt__MigrationKt.merge($this$merge);
    }

    public static final Flow merge(Flow... flows) {
        return FlowKt__MergeKt.merge(flows);
    }

    public static final Void noImpl() {
        return FlowKt__MigrationKt.noImpl();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    public static final Flow observeOn(Flow $this$observeOn, CoroutineContext context) {
        return FlowKt__MigrationKt.observeOn($this$observeOn, context);
    }

    public static final Flow onCompletion(Flow $this$onCompletion, Function3 action) {
        return FlowKt__EmittersKt.onCompletion($this$onCompletion, action);
    }

    public static final Flow onEach(Flow $this$onEach, Function2 action) {
        return FlowKt__TransformKt.onEach($this$onEach, action);
    }

    public static final Flow onEmpty(Flow $this$onEmpty, Function2 action) {
        return FlowKt__EmittersKt.onEmpty($this$onEmpty, action);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    public static final Flow onErrorResume(Flow $this$onErrorResume, Flow fallback) {
        return FlowKt__MigrationKt.onErrorResume($this$onErrorResume, fallback);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    public static final Flow onErrorResumeNext(Flow $this$onErrorResumeNext, Flow fallback) {
        return FlowKt__MigrationKt.onErrorResumeNext($this$onErrorResumeNext, fallback);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emit(fallback) }", imports = {}))
    public static final Flow onErrorReturn(Flow $this$onErrorReturn, Object fallback) {
        return FlowKt__MigrationKt.onErrorReturn($this$onErrorReturn, fallback);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    public static final Flow onErrorReturn(Flow $this$onErrorReturn, Object fallback, Function1 predicate) {
        return FlowKt__MigrationKt.onErrorReturn($this$onErrorReturn, fallback, predicate);
    }

    public static /* synthetic */ Flow onErrorReturn$default(Flow flow, Object obj, Function1 function1, int i, Object obj2) {
        return FlowKt__MigrationKt.onErrorReturn$default(flow, obj, function1, i, obj2);
    }

    public static final Flow onStart(Flow $this$onStart, Function2 action) {
        return FlowKt__EmittersKt.onStart($this$onStart, action);
    }

    public static final SharedFlow onSubscription(SharedFlow $this$onSubscription, Function2 action) {
        return FlowKt__ShareKt.onSubscription($this$onSubscription, action);
    }

    public static final ReceiveChannel produceIn(Flow $this$produceIn, CoroutineScope scope) {
        return FlowKt__ChannelsKt.produceIn($this$produceIn, scope);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, 0)", imports = {}))
    public static final Flow publish(Flow $this$publish) {
        return FlowKt__MigrationKt.publish($this$publish);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.buffer(bufferSize).shareIn(scope, 0)", imports = {}))
    public static final Flow publish(Flow $this$publish, int bufferSize) {
        return FlowKt__MigrationKt.publish($this$publish, bufferSize);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    public static final Flow publishOn(Flow $this$publishOn, CoroutineContext context) {
        return FlowKt__MigrationKt.publishOn($this$publishOn, context);
    }

    public static final Flow receiveAsFlow(ReceiveChannel $this$receiveAsFlow) {
        return FlowKt__ChannelsKt.receiveAsFlow($this$receiveAsFlow);
    }

    public static final Object reduce(Flow $this$reduce, Function3 operation, Continuation $completion) {
        return FlowKt__ReduceKt.reduce($this$reduce, operation, $completion);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, Int.MAX_VALUE)", imports = {}))
    public static final Flow replay(Flow $this$replay) {
        return FlowKt__MigrationKt.replay($this$replay);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, bufferSize)", imports = {}))
    public static final Flow replay(Flow $this$replay, int bufferSize) {
        return FlowKt__MigrationKt.replay($this$replay, bufferSize);
    }

    public static final Flow retry(Flow $this$retry, long retries, Function2 predicate) {
        return FlowKt__ErrorsKt.retry($this$retry, retries, predicate);
    }

    public static /* synthetic */ Flow retry$default(Flow flow, long j, Function2 function2, int i, Object obj) {
        return FlowKt__ErrorsKt.retry$default(flow, j, function2, i, obj);
    }

    public static final Flow retryWhen(Flow $this$retryWhen, Function4 predicate) {
        return FlowKt__ErrorsKt.retryWhen($this$retryWhen, predicate);
    }

    public static final Flow runningFold(Flow $this$runningFold, Object initial, Function3 operation) {
        return FlowKt__TransformKt.runningFold($this$runningFold, initial, operation);
    }

    public static final Flow runningReduce(Flow $this$runningReduce, Function3 operation) {
        return FlowKt__TransformKt.runningReduce($this$runningReduce, operation);
    }

    public static final Flow sample(Flow $this$sample, long periodMillis) {
        return FlowKt__DelayKt.sample($this$sample, periodMillis);
    }

    public static final Flow sample-HG0u8IE(Flow $this$sample_u2dHG0u8IE, long period) {
        return FlowKt__DelayKt.sample-HG0u8IE($this$sample_u2dHG0u8IE, period);
    }

    public static final Flow scan(Flow $this$scan, Object initial, Function3 operation) {
        return FlowKt__TransformKt.scan($this$scan, initial, operation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @ReplaceWith(expression = "scan(initial, operation)", imports = {}))
    public static final Flow scanFold(Flow $this$scanFold, Object initial, Function3 operation) {
        return FlowKt__MigrationKt.scanFold($this$scanFold, initial, operation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith = @ReplaceWith(expression = "runningReduce(operation)", imports = {}))
    public static final Flow scanReduce(Flow $this$scanReduce, Function3 operation) {
        return FlowKt__MigrationKt.scanReduce($this$scanReduce, operation);
    }

    public static final SharedFlow shareIn(Flow $this$shareIn, CoroutineScope scope, SharingStarted started, int replay) {
        return FlowKt__ShareKt.shareIn($this$shareIn, scope, started, replay);
    }

    public static /* synthetic */ SharedFlow shareIn$default(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, int i, int i2, Object obj) {
        return FlowKt__ShareKt.shareIn$default(flow, coroutineScope, sharingStarted, i, i2, obj);
    }

    public static final Object single(Flow $this$single, Continuation $completion) {
        return FlowKt__ReduceKt.single($this$single, $completion);
    }

    public static final Object singleOrNull(Flow $this$singleOrNull, Continuation $completion) {
        return FlowKt__ReduceKt.singleOrNull($this$singleOrNull, $completion);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @ReplaceWith(expression = "drop(count)", imports = {}))
    public static final Flow skip(Flow $this$skip, int count) {
        return FlowKt__MigrationKt.skip($this$skip, count);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @ReplaceWith(expression = "onStart { emit(value) }", imports = {}))
    public static final Flow startWith(Flow $this$startWith, Object value) {
        return FlowKt__MigrationKt.startWith($this$startWith, value);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onStart { emitAll(other) }", imports = {}))
    public static final Flow startWith(Flow $this$startWith, Flow other) {
        return FlowKt__MigrationKt.startWith($this$startWith, other);
    }

    public static final Object stateIn(Flow $this$stateIn, CoroutineScope scope, Continuation $completion) {
        return FlowKt__ShareKt.stateIn($this$stateIn, scope, $completion);
    }

    public static final StateFlow stateIn(Flow $this$stateIn, CoroutineScope scope, SharingStarted started, Object initialValue) {
        return FlowKt__ShareKt.stateIn($this$stateIn, scope, started, initialValue);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final void subscribe(Flow $this$subscribe) {
        FlowKt__MigrationKt.subscribe($this$subscribe);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final void subscribe(Flow $this$subscribe, Function2 onEach) {
        FlowKt__MigrationKt.subscribe($this$subscribe, onEach);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final void subscribe(Flow $this$subscribe, Function2 onEach, Function2 onError) {
        FlowKt__MigrationKt.subscribe($this$subscribe, onEach, onError);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'flowOn' instead")
    public static final Flow subscribeOn(Flow $this$subscribeOn, CoroutineContext context) {
        return FlowKt__MigrationKt.subscribeOn($this$subscribeOn, context);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @ReplaceWith(expression = "this.flatMapLatest(transform)", imports = {}))
    public static final Flow switchMap(Flow $this$switchMap, Function2 transform) {
        return FlowKt__MigrationKt.switchMap($this$switchMap, transform);
    }

    public static final Flow take(Flow $this$take, int count) {
        return FlowKt__LimitKt.take($this$take, count);
    }

    public static final Flow takeWhile(Flow $this$takeWhile, Function2 predicate) {
        return FlowKt__LimitKt.takeWhile($this$takeWhile, predicate);
    }

    public static final Object toCollection(Flow $this$toCollection, Collection destination, Continuation $completion) {
        return FlowKt__CollectionKt.toCollection($this$toCollection, destination, $completion);
    }

    public static final Object toList(Flow $this$toList, List destination, Continuation $completion) {
        return FlowKt__CollectionKt.toList($this$toList, destination, $completion);
    }

    public static /* synthetic */ Object toList$default(Flow flow, List list, Continuation continuation, int i, Object obj) {
        return FlowKt__CollectionKt.toList$default(flow, list, continuation, i, obj);
    }

    public static final Object toSet(Flow $this$toSet, Set destination, Continuation $completion) {
        return FlowKt__CollectionKt.toSet($this$toSet, destination, $completion);
    }

    public static /* synthetic */ Object toSet$default(Flow flow, Set set, Continuation continuation, int i, Object obj) {
        return FlowKt__CollectionKt.toSet$default(flow, set, continuation, i, obj);
    }

    public static final Flow transform(Flow $this$transform, Function3 transform) {
        return FlowKt__EmittersKt.transform($this$transform, transform);
    }

    public static final Flow transformLatest(Flow $this$transformLatest, Function3 transform) {
        return FlowKt__MergeKt.transformLatest($this$transformLatest, transform);
    }

    public static final Flow transformWhile(Flow $this$transformWhile, Function3 transform) {
        return FlowKt__LimitKt.transformWhile($this$transformWhile, transform);
    }

    public static final Flow unsafeTransform(Flow $this$unsafeTransform, Function3 transform) {
        return FlowKt__EmittersKt.unsafeTransform($this$unsafeTransform, transform);
    }

    public static final Flow withIndex(Flow $this$withIndex) {
        return FlowKt__TransformKt.withIndex($this$withIndex);
    }

    public static final Flow zip(Flow $this$zip, Flow other, Function3 transform) {
        return FlowKt__ZipKt.zip($this$zip, other, transform);
    }
}
