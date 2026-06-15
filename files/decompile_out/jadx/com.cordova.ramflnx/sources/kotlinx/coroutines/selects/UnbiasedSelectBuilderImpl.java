package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.selects.SelectBuilder;

/* compiled from: SelectUnbiased.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0001J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0001J6\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ3\u0010\u001c\u001a\u00020\t*\u00020\u001d2\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aH\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u001eJE\u0010\u001c\u001a\u00020\t\"\u0004\b\u0001\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0 2\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\"JY\u0010\u001c\u001a\u00020\t\"\u0004\b\u0001\u0010#\"\u0004\b\u0002\u0010\u001f*\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H\u001f0$2\u0006\u0010%\u001a\u0002H#2\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010&R-\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl;", "R", "Lkotlinx/coroutines/selects/SelectBuilder;", "uCont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "clauses", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "", "Lkotlin/collections/ArrayList;", "getClauses", "()Ljava/util/ArrayList;", "instance", "Lkotlinx/coroutines/selects/SelectBuilderImpl;", "getInstance", "()Lkotlinx/coroutines/selects/SelectBuilderImpl;", "handleBuilderException", "e", "", "initSelectResult", "", "onTimeout", "timeMillis", "", "block", "Lkotlin/Function1;", "(JLkotlin/jvm/functions/Function1;)V", "invoke", "Lkotlinx/coroutines/selects/SelectClause0;", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class UnbiasedSelectBuilderImpl implements SelectBuilder {
    private final ArrayList clauses = new ArrayList();
    private final SelectInstance instance;

    public UnbiasedSelectBuilderImpl(Continuation uCont) {
        this.instance = new SelectInstance(uCont);
    }

    public void invoke(SelectClause2 $this$invoke, Function2 block) {
        SelectBuilder.DefaultImpls.invoke(this, $this$invoke, block);
    }

    public final SelectInstance getInstance() {
        return this.instance;
    }

    public final ArrayList getClauses() {
        return this.clauses;
    }

    public final void handleBuilderException(Throwable e) {
        this.instance.handleBuilderException(e);
    }

    public final Object initSelectResult() {
        if (!this.instance.isSelected()) {
            try {
                Collections.shuffle(this.clauses);
                Iterable $this$forEach$iv = this.clauses;
                for (Object element$iv : $this$forEach$iv) {
                    Function0 it = (Function0) element$iv;
                    it.invoke();
                }
            } catch (Throwable e) {
                this.instance.handleBuilderException(e);
            }
        }
        return this.instance.getResult();
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u0000H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "R", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class 1 extends Lambda implements Function0 {
        final /* synthetic */ Function1 $block;
        final /* synthetic */ SelectClause0 $this_invoke;
        final /* synthetic */ UnbiasedSelectBuilderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        1(SelectClause0 selectClause0, UnbiasedSelectBuilderImpl unbiasedSelectBuilderImpl, Function1 function1) {
            super(0);
            this.$this_invoke = selectClause0;
            this.this$0 = unbiasedSelectBuilderImpl;
            this.$block = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            invoke();
            return Unit.INSTANCE;
        }

        public final void invoke() {
            this.$this_invoke.registerSelectClause0(this.this$0.getInstance(), this.$block);
        }
    }

    public void invoke(SelectClause0 $this$invoke, Function1 block) {
        this.clauses.add(new 1($this$invoke, this, block));
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003 \u0000H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Q", "R", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class 2 extends Lambda implements Function0 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ SelectClause1 $this_invoke;
        final /* synthetic */ UnbiasedSelectBuilderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        2(SelectClause1 selectClause1, UnbiasedSelectBuilderImpl unbiasedSelectBuilderImpl, Function2 function2) {
            super(0);
            this.$this_invoke = selectClause1;
            this.this$0 = unbiasedSelectBuilderImpl;
            this.$block = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            invoke();
            return Unit.INSTANCE;
        }

        public final void invoke() {
            this.$this_invoke.registerSelectClause1(this.this$0.getInstance(), this.$block);
        }
    }

    public void invoke(SelectClause1 $this$invoke, Function2 block) {
        this.clauses.add(new 2($this$invoke, this, block));
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0006\b\u0002\u0010\u0004 \u0000H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "P", "Q", "R", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class 3 extends Lambda implements Function0 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Object $param;
        final /* synthetic */ SelectClause2 $this_invoke;
        final /* synthetic */ UnbiasedSelectBuilderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        3(SelectClause2 selectClause2, UnbiasedSelectBuilderImpl unbiasedSelectBuilderImpl, Object obj, Function2 function2) {
            super(0);
            this.$this_invoke = selectClause2;
            this.this$0 = unbiasedSelectBuilderImpl;
            this.$param = obj;
            this.$block = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            invoke();
            return Unit.INSTANCE;
        }

        public final void invoke() {
            this.$this_invoke.registerSelectClause2(this.this$0.getInstance(), this.$param, this.$block);
        }
    }

    public void invoke(SelectClause2 $this$invoke, Object param, Function2 block) {
        this.clauses.add(new 3($this$invoke, this, param, block));
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u0000H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "R", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class 1 extends Lambda implements Function0 {
        final /* synthetic */ Function1 $block;
        final /* synthetic */ long $timeMillis;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        1(long j, Function1 function1) {
            super(0);
            this.$timeMillis = j;
            this.$block = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            invoke();
            return Unit.INSTANCE;
        }

        public final void invoke() {
            UnbiasedSelectBuilderImpl.this.getInstance().onTimeout(this.$timeMillis, this.$block);
        }
    }

    public void onTimeout(long timeMillis, Function1 block) {
        this.clauses.add(new 1(timeMillis, block));
    }
}
