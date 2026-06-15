package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.selects.SelectClause1;

@Metadata(d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt", "kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt"}, k = 4, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class ChannelsKt {
    public static final String DEFAULT_CLOSE_MESSAGE = "Channel was closed";

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object any(ReceiveChannel $this$any, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.any($this$any, $completion);
    }

    public static final void cancelConsumed(ReceiveChannel $this$cancelConsumed, Throwable cause) {
        ChannelsKt__Channels_commonKt.cancelConsumed($this$cancelConsumed, cause);
    }

    public static final Object consume(BroadcastChannel $this$consume, Function1 block) {
        return ChannelsKt__Channels_commonKt.consume($this$consume, block);
    }

    public static final Object consume(ReceiveChannel $this$consume, Function1 block) {
        return ChannelsKt__Channels_commonKt.consume($this$consume, block);
    }

    public static final Object consumeEach(BroadcastChannel $this$consumeEach, Function1 action, Continuation $completion) {
        return ChannelsKt__Channels_commonKt.consumeEach($this$consumeEach, action, $completion);
    }

    public static final Object consumeEach(ReceiveChannel $this$consumeEach, Function1 action, Continuation $completion) {
        return ChannelsKt__Channels_commonKt.consumeEach($this$consumeEach, action, $completion);
    }

    public static final Function1 consumes(ReceiveChannel $this$consumes) {
        return ChannelsKt__DeprecatedKt.consumes($this$consumes);
    }

    public static final Function1 consumesAll(ReceiveChannel... channels) {
        return ChannelsKt__DeprecatedKt.consumesAll(channels);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object count(ReceiveChannel $this$count, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.count($this$count, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel distinct(ReceiveChannel $this$distinct) {
        return ChannelsKt__DeprecatedKt.distinct($this$distinct);
    }

    public static final ReceiveChannel distinctBy(ReceiveChannel $this$distinctBy, CoroutineContext context, Function2 selector) {
        return ChannelsKt__DeprecatedKt.distinctBy($this$distinctBy, context, selector);
    }

    public static /* synthetic */ ReceiveChannel distinctBy$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.distinctBy$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel drop(ReceiveChannel $this$drop, int n, CoroutineContext context) {
        return ChannelsKt__DeprecatedKt.drop($this$drop, n, context);
    }

    public static /* synthetic */ ReceiveChannel drop$default(ReceiveChannel receiveChannel, int i, CoroutineContext coroutineContext, int i2, Object obj) {
        return ChannelsKt__DeprecatedKt.drop$default(receiveChannel, i, coroutineContext, i2, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel dropWhile(ReceiveChannel $this$dropWhile, CoroutineContext context, Function2 predicate) {
        return ChannelsKt__DeprecatedKt.dropWhile($this$dropWhile, context, predicate);
    }

    public static /* synthetic */ ReceiveChannel dropWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.dropWhile$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object elementAt(ReceiveChannel $this$elementAt, int index, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.elementAt($this$elementAt, index, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object elementAtOrNull(ReceiveChannel $this$elementAtOrNull, int index, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.elementAtOrNull($this$elementAtOrNull, index, $completion);
    }

    public static final ReceiveChannel filter(ReceiveChannel $this$filter, CoroutineContext context, Function2 predicate) {
        return ChannelsKt__DeprecatedKt.filter($this$filter, context, predicate);
    }

    public static /* synthetic */ ReceiveChannel filter$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.filter$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel filterIndexed(ReceiveChannel $this$filterIndexed, CoroutineContext context, Function3 predicate) {
        return ChannelsKt__DeprecatedKt.filterIndexed($this$filterIndexed, context, predicate);
    }

    public static /* synthetic */ ReceiveChannel filterIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.filterIndexed$default(receiveChannel, coroutineContext, function3, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel filterNot(ReceiveChannel $this$filterNot, CoroutineContext context, Function2 predicate) {
        return ChannelsKt__DeprecatedKt.filterNot($this$filterNot, context, predicate);
    }

    public static /* synthetic */ ReceiveChannel filterNot$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.filterNot$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    public static final ReceiveChannel filterNotNull(ReceiveChannel $this$filterNotNull) {
        return ChannelsKt__DeprecatedKt.filterNotNull($this$filterNotNull);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object filterNotNullTo(ReceiveChannel $this$filterNotNullTo, Collection destination, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.filterNotNullTo($this$filterNotNullTo, destination, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object filterNotNullTo(ReceiveChannel $this$filterNotNullTo, SendChannel destination, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.filterNotNullTo($this$filterNotNullTo, destination, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object first(ReceiveChannel $this$first, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.first($this$first, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object firstOrNull(ReceiveChannel $this$firstOrNull, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.firstOrNull($this$firstOrNull, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel flatMap(ReceiveChannel $this$flatMap, CoroutineContext context, Function2 transform) {
        return ChannelsKt__DeprecatedKt.flatMap($this$flatMap, context, transform);
    }

    public static /* synthetic */ ReceiveChannel flatMap$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.flatMap$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object indexOf(ReceiveChannel $this$indexOf, Object element, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.indexOf($this$indexOf, element, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object last(ReceiveChannel $this$last, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.last($this$last, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object lastIndexOf(ReceiveChannel $this$lastIndexOf, Object element, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.lastIndexOf($this$lastIndexOf, element, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object lastOrNull(ReceiveChannel $this$lastOrNull, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.lastOrNull($this$lastOrNull, $completion);
    }

    public static final ReceiveChannel map(ReceiveChannel $this$map, CoroutineContext context, Function2 transform) {
        return ChannelsKt__DeprecatedKt.map($this$map, context, transform);
    }

    public static /* synthetic */ ReceiveChannel map$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.map$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    public static final ReceiveChannel mapIndexed(ReceiveChannel $this$mapIndexed, CoroutineContext context, Function3 transform) {
        return ChannelsKt__DeprecatedKt.mapIndexed($this$mapIndexed, context, transform);
    }

    public static /* synthetic */ ReceiveChannel mapIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.mapIndexed$default(receiveChannel, coroutineContext, function3, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel mapIndexedNotNull(ReceiveChannel $this$mapIndexedNotNull, CoroutineContext context, Function3 transform) {
        return ChannelsKt__DeprecatedKt.mapIndexedNotNull($this$mapIndexedNotNull, context, transform);
    }

    public static /* synthetic */ ReceiveChannel mapIndexedNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.mapIndexedNotNull$default(receiveChannel, coroutineContext, function3, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel mapNotNull(ReceiveChannel $this$mapNotNull, CoroutineContext context, Function2 transform) {
        return ChannelsKt__DeprecatedKt.mapNotNull($this$mapNotNull, context, transform);
    }

    public static /* synthetic */ ReceiveChannel mapNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.mapNotNull$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object maxWith(ReceiveChannel $this$maxWith, Comparator comparator, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.maxWith($this$maxWith, comparator, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object minWith(ReceiveChannel $this$minWith, Comparator comparator, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.minWith($this$minWith, comparator, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object none(ReceiveChannel $this$none, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.none($this$none, $completion);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'onReceiveCatching'")
    public static final SelectClause1 onReceiveOrNull(ReceiveChannel $this$onReceiveOrNull) {
        return ChannelsKt__Channels_commonKt.onReceiveOrNull($this$onReceiveOrNull);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'receiveCatching'", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    public static final Object receiveOrNull(ReceiveChannel $this$receiveOrNull, Continuation $completion) {
        return ChannelsKt__Channels_commonKt.receiveOrNull($this$receiveOrNull, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Left for binary compatibility")
    public static final /* synthetic */ ReceiveChannel requireNoNulls(ReceiveChannel $this$requireNoNulls) {
        return ChannelsKt__DeprecatedKt.requireNoNulls($this$requireNoNulls);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySendBlocking'. Consider handling the result of 'trySendBlocking' explicitly and rethrow exception if necessary", replaceWith = @ReplaceWith(expression = "trySendBlocking(element)", imports = {}))
    public static final void sendBlocking(SendChannel $this$sendBlocking, Object element) {
        ChannelsKt__ChannelsKt.sendBlocking($this$sendBlocking, element);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object single(ReceiveChannel $this$single, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.single($this$single, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object singleOrNull(ReceiveChannel $this$singleOrNull, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.singleOrNull($this$singleOrNull, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel take(ReceiveChannel $this$take, int n, CoroutineContext context) {
        return ChannelsKt__DeprecatedKt.take($this$take, n, context);
    }

    public static /* synthetic */ ReceiveChannel take$default(ReceiveChannel receiveChannel, int i, CoroutineContext coroutineContext, int i2, Object obj) {
        return ChannelsKt__DeprecatedKt.take$default(receiveChannel, i, coroutineContext, i2, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel takeWhile(ReceiveChannel $this$takeWhile, CoroutineContext context, Function2 predicate) {
        return ChannelsKt__DeprecatedKt.takeWhile($this$takeWhile, context, predicate);
    }

    public static /* synthetic */ ReceiveChannel takeWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.takeWhile$default(receiveChannel, coroutineContext, function2, i, obj);
    }

    public static final Object toChannel(ReceiveChannel $this$toChannel, SendChannel destination, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toChannel($this$toChannel, destination, $completion);
    }

    public static final Object toCollection(ReceiveChannel $this$toCollection, Collection destination, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toCollection($this$toCollection, destination, $completion);
    }

    public static final Object toList(ReceiveChannel $this$toList, Continuation $completion) {
        return ChannelsKt__Channels_commonKt.toList($this$toList, $completion);
    }

    public static final Object toMap(ReceiveChannel $this$toMap, Map destination, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toMap($this$toMap, destination, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object toMap(ReceiveChannel $this$toMap, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toMap($this$toMap, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object toMutableList(ReceiveChannel $this$toMutableList, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toMutableList($this$toMutableList, $completion);
    }

    public static final Object toMutableSet(ReceiveChannel $this$toMutableSet, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toMutableSet($this$toMutableSet, $completion);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object toSet(ReceiveChannel $this$toSet, Continuation $completion) {
        return ChannelsKt__DeprecatedKt.toSet($this$toSet, $completion);
    }

    public static final Object trySendBlocking(SendChannel $this$trySendBlocking, Object element) {
        return ChannelsKt__ChannelsKt.trySendBlocking($this$trySendBlocking, element);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel withIndex(ReceiveChannel $this$withIndex, CoroutineContext context) {
        return ChannelsKt__DeprecatedKt.withIndex($this$withIndex, context);
    }

    public static /* synthetic */ ReceiveChannel withIndex$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.withIndex$default(receiveChannel, coroutineContext, i, obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ ReceiveChannel zip(ReceiveChannel $this$zip, ReceiveChannel other) {
        return ChannelsKt__DeprecatedKt.zip($this$zip, other);
    }

    public static final ReceiveChannel zip(ReceiveChannel $this$zip, ReceiveChannel other, CoroutineContext context, Function2 transform) {
        return ChannelsKt__DeprecatedKt.zip($this$zip, other, context, transform);
    }

    public static /* synthetic */ ReceiveChannel zip$default(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        return ChannelsKt__DeprecatedKt.zip$default(receiveChannel, receiveChannel2, coroutineContext, function2, i, obj);
    }
}
