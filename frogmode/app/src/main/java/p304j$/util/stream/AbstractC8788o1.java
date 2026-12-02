package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.Consumer;
import p304j$.util.Spliterator;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.o1 */
/* loaded from: classes2.dex */
public abstract class AbstractC8788o1 extends CountedCompleter implements InterfaceC8754h2 {

    /* renamed from: a */
    public final Spliterator f36893a;

    /* renamed from: b */
    public final AbstractC8715a f36894b;

    /* renamed from: c */
    public final long f36895c;

    /* renamed from: d */
    public final long f36896d;

    /* renamed from: e */
    public final long f36897e;

    /* renamed from: f */
    public int f36898f;

    /* renamed from: g */
    public int f36899g;

    public /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    public /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    public /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    /* renamed from: b */
    public abstract AbstractC8788o1 mo14609b(Spliterator spliterator, long j8, long j9);

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    public AbstractC8788o1(Spliterator spliterator, AbstractC8715a abstractC8715a, int i8) {
        this.f36893a = spliterator;
        this.f36894b = abstractC8715a;
        this.f36895c = AbstractC8731d.m14577e(spliterator.estimateSize());
        this.f36896d = 0L;
        this.f36897e = i8;
    }

    public AbstractC8788o1(AbstractC8788o1 abstractC8788o1, Spliterator spliterator, long j8, long j9, int i8) {
        super(abstractC8788o1);
        this.f36893a = spliterator;
        this.f36894b = abstractC8788o1.f36894b;
        this.f36895c = abstractC8788o1.f36895c;
        this.f36896d = j8;
        this.f36897e = j9;
        if (j8 < 0 || j9 < 0 || (j8 + j9) - 1 >= i8) {
            throw new IllegalArgumentException(String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", Long.valueOf(j8), Long.valueOf(j8), Long.valueOf(j9), Integer.valueOf(i8)));
        }
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f36893a;
        AbstractC8788o1 abstractC8788o1 = this;
        while (spliterator.estimateSize() > abstractC8788o1.f36895c && (trySplit = spliterator.trySplit()) != null) {
            abstractC8788o1.setPendingCount(1);
            long estimateSize = trySplit.estimateSize();
            AbstractC8788o1 abstractC8788o12 = abstractC8788o1;
            abstractC8788o12.mo14609b(trySplit, abstractC8788o1.f36896d, estimateSize).fork();
            abstractC8788o1 = abstractC8788o12.mo14609b(spliterator, abstractC8788o12.f36896d + estimateSize, abstractC8788o12.f36897e - estimateSize);
        }
        AbstractC8788o1 abstractC8788o13 = abstractC8788o1;
        abstractC8788o13.f36894b.m14570Q(spliterator, abstractC8788o13);
        abstractC8788o13.propagateCompletion();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        long j9 = this.f36897e;
        if (j8 > j9) {
            throw new IllegalStateException("size passed to Sink.begin exceeds array length");
        }
        int i8 = (int) this.f36896d;
        this.f36898f = i8;
        this.f36899g = i8 + ((int) j9);
    }
}
