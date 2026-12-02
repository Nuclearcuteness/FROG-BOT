package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.d */
/* loaded from: classes2.dex */
public abstract class AbstractC8731d extends CountedCompleter {

    /* renamed from: g */
    public static final int f36822g = ForkJoinPool.getCommonPoolParallelism() << 2;

    /* renamed from: a */
    public final AbstractC8715a f36823a;

    /* renamed from: b */
    public Spliterator f36824b;

    /* renamed from: c */
    public long f36825c;

    /* renamed from: d */
    public AbstractC8731d f36826d;

    /* renamed from: e */
    public AbstractC8731d f36827e;

    /* renamed from: f */
    public Object f36828f;

    /* renamed from: a */
    public abstract Object mo14501a();

    /* renamed from: c */
    public abstract AbstractC8731d mo14502c(Spliterator spliterator);

    public AbstractC8731d(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        super(null);
        this.f36823a = abstractC8715a;
        this.f36824b = spliterator;
        this.f36825c = 0L;
    }

    public AbstractC8731d(AbstractC8731d abstractC8731d, Spliterator spliterator) {
        super(abstractC8731d);
        this.f36824b = spliterator;
        this.f36823a = abstractC8731d.f36823a;
        this.f36825c = abstractC8731d.f36825c;
    }

    /* renamed from: e */
    public static long m14577e(long j8) {
        long j9 = j8 / f36822g;
        if (j9 > 0) {
            return j9;
        }
        return 1L;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public Object getRawResult() {
        return this.f36828f;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final void setRawResult(Object obj) {
        if (obj != null) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: d */
    public void mo14574d(Object obj) {
        this.f36828f = obj;
    }

    /* renamed from: b */
    public final boolean m14578b() {
        return ((AbstractC8731d) getCompleter()) == null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f36824b;
        long estimateSize = spliterator.estimateSize();
        long j8 = this.f36825c;
        if (j8 == 0) {
            j8 = m14577e(estimateSize);
            this.f36825c = j8;
        }
        boolean z8 = false;
        AbstractC8731d abstractC8731d = this;
        while (estimateSize > j8 && (trySplit = spliterator.trySplit()) != null) {
            AbstractC8731d mo14502c = abstractC8731d.mo14502c(trySplit);
            abstractC8731d.f36826d = mo14502c;
            AbstractC8731d mo14502c2 = abstractC8731d.mo14502c(spliterator);
            abstractC8731d.f36827e = mo14502c2;
            abstractC8731d.setPendingCount(1);
            if (z8) {
                spliterator = trySplit;
                abstractC8731d = mo14502c;
                mo14502c = mo14502c2;
            } else {
                abstractC8731d = mo14502c2;
            }
            z8 = !z8;
            mo14502c.fork();
            estimateSize = spliterator.estimateSize();
        }
        abstractC8731d.mo14574d(abstractC8731d.mo14501a());
        abstractC8731d.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(CountedCompleter countedCompleter) {
        this.f36824b = null;
        this.f36827e = null;
        this.f36826d = null;
    }
}
