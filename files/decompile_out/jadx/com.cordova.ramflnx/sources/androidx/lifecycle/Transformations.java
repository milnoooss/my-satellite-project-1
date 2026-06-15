package androidx.lifecycle;

import androidx.arch.core.util.Function;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: Transformations.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0007\u001aB\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u001c\u0010\u0005\u001a\u0018\u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u0007\u0012\t\u0012\u0007H\u0004¢\u0006\u0002\b\u00070\u0006H\u0007\u001a8\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\tH\u0007\u001aJ\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\u0010\u0005\u001a \u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u0007\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u0001¢\u0006\u0002\b\u00070\u0006H\u0007\u001a>\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00010\tH\u0007¨\u0006\f"}, d2 = {"distinctUntilChanged", "Landroidx/lifecycle/LiveData;", "X", "map", "Y", "transform", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "mapFunction", "Landroidx/arch/core/util/Function;", "switchMap", "switchMapFunction", "lifecycle-livedata_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class Transformations {

    /* compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "X", "Y", "x", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class 1 extends Lambda implements Function1 {
        final /* synthetic */ MediatorLiveData $result;
        final /* synthetic */ Function1 $transform;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        1(MediatorLiveData mediatorLiveData, Function1 function1) {
            super(1);
            this.$result = mediatorLiveData;
            this.$transform = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke(p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Object x) {
            this.$result.setValue(this.$transform.invoke(x));
        }
    }

    public static final LiveData map(LiveData $this$map, Function1 transform) {
        Intrinsics.checkNotNullParameter($this$map, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        MediatorLiveData result = new MediatorLiveData();
        result.addSource($this$map, new Transformations$sam$androidx_lifecycle_Observer$0(new 1(result, transform)));
        return result;
    }

    /* compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "X", "Y", "x", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class 2 extends Lambda implements Function1 {
        final /* synthetic */ Function $mapFunction;
        final /* synthetic */ MediatorLiveData $result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        2(MediatorLiveData mediatorLiveData, Function function) {
            super(1);
            this.$result = mediatorLiveData;
            this.$mapFunction = function;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke(p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Object x) {
            this.$result.setValue(this.$mapFunction.apply(x));
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    public static final /* synthetic */ LiveData map(LiveData $this$map, Function mapFunction) {
        Intrinsics.checkNotNullParameter($this$map, "<this>");
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        MediatorLiveData result = new MediatorLiveData();
        result.addSource($this$map, new Transformations$sam$androidx_lifecycle_Observer$0(new 2(result, mapFunction)));
        return result;
    }

    /* compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"androidx/lifecycle/Transformations$switchMap$1", "Landroidx/lifecycle/Observer;", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "onChanged", "", "value", "(Ljava/lang/Object;)V", "lifecycle-livedata_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class 1 implements Observer {
        final /* synthetic */ MediatorLiveData $result;
        final /* synthetic */ Function1 $transform;
        private LiveData liveData;

        1(Function1 $transform, MediatorLiveData $result) {
            this.$transform = $transform;
            this.$result = $result;
        }

        public final LiveData getLiveData() {
            return this.liveData;
        }

        public final void setLiveData(LiveData liveData) {
            this.liveData = liveData;
        }

        public void onChanged(Object value) {
            LiveData newLiveData = (LiveData) this.$transform.invoke(value);
            if (this.liveData == newLiveData) {
                return;
            }
            if (this.liveData != null) {
                MediatorLiveData mediatorLiveData = this.$result;
                LiveData liveData = this.liveData;
                Intrinsics.checkNotNull(liveData);
                mediatorLiveData.removeSource(liveData);
            }
            this.liveData = newLiveData;
            if (this.liveData != null) {
                MediatorLiveData mediatorLiveData2 = this.$result;
                LiveData liveData2 = this.liveData;
                Intrinsics.checkNotNull(liveData2);
                mediatorLiveData2.addSource(liveData2, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$switchMap$1$onChanged$1(this.$result)));
            }
        }
    }

    public static final LiveData switchMap(LiveData $this$switchMap, Function1 transform) {
        Intrinsics.checkNotNullParameter($this$switchMap, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        MediatorLiveData result = new MediatorLiveData();
        result.addSource($this$switchMap, new 1(transform, result));
        return result;
    }

    /* compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"androidx/lifecycle/Transformations$switchMap$2", "Landroidx/lifecycle/Observer;", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "onChanged", "", "value", "(Ljava/lang/Object;)V", "lifecycle-livedata_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class 2 implements Observer {
        final /* synthetic */ MediatorLiveData $result;
        final /* synthetic */ Function $switchMapFunction;
        private LiveData liveData;

        2(Function $switchMapFunction, MediatorLiveData $result) {
            this.$switchMapFunction = $switchMapFunction;
            this.$result = $result;
        }

        public final LiveData getLiveData() {
            return this.liveData;
        }

        public final void setLiveData(LiveData liveData) {
            this.liveData = liveData;
        }

        public void onChanged(Object value) {
            LiveData newLiveData = (LiveData) this.$switchMapFunction.apply(value);
            if (this.liveData == newLiveData) {
                return;
            }
            if (this.liveData != null) {
                MediatorLiveData mediatorLiveData = this.$result;
                LiveData liveData = this.liveData;
                Intrinsics.checkNotNull(liveData);
                mediatorLiveData.removeSource(liveData);
            }
            this.liveData = newLiveData;
            if (this.liveData != null) {
                MediatorLiveData mediatorLiveData2 = this.$result;
                LiveData liveData2 = this.liveData;
                Intrinsics.checkNotNull(liveData2);
                mediatorLiveData2.addSource(liveData2, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$switchMap$2$onChanged$1(this.$result)));
            }
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    public static final /* synthetic */ LiveData switchMap(LiveData $this$switchMap, Function switchMapFunction) {
        Intrinsics.checkNotNullParameter($this$switchMap, "<this>");
        Intrinsics.checkNotNullParameter(switchMapFunction, "switchMapFunction");
        MediatorLiveData result = new MediatorLiveData();
        result.addSource($this$switchMap, new 2(switchMapFunction, result));
        return result;
    }

    public static final LiveData distinctUntilChanged(LiveData $this$distinctUntilChanged) {
        Intrinsics.checkNotNullParameter($this$distinctUntilChanged, "<this>");
        MediatorLiveData outputLiveData = new MediatorLiveData();
        Ref.BooleanRef firstTime = new Ref.BooleanRef();
        firstTime.element = true;
        if ($this$distinctUntilChanged.isInitialized()) {
            outputLiveData.setValue($this$distinctUntilChanged.getValue());
            firstTime.element = false;
        }
        outputLiveData.addSource($this$distinctUntilChanged, new Transformations$sam$androidx_lifecycle_Observer$0(new 1(outputLiveData, firstTime)));
        return outputLiveData;
    }

    /* compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "X", "value", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class 1 extends Lambda implements Function1 {
        final /* synthetic */ Ref.BooleanRef $firstTime;
        final /* synthetic */ MediatorLiveData $outputLiveData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        1(MediatorLiveData mediatorLiveData, Ref.BooleanRef booleanRef) {
            super(1);
            this.$outputLiveData = mediatorLiveData;
            this.$firstTime = booleanRef;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke(p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Object value) {
            Object previousValue = this.$outputLiveData.getValue();
            if (this.$firstTime.element || ((previousValue == null && value != null) || (previousValue != null && !Intrinsics.areEqual(previousValue, value)))) {
                this.$firstTime.element = false;
                this.$outputLiveData.setValue(value);
            }
        }
    }
}
