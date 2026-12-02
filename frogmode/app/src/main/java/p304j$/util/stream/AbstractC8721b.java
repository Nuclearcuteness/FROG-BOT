package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.b */
/* loaded from: classes2.dex */
public abstract class AbstractC8721b extends AbstractC8731d {

    /* renamed from: h */
    public final AtomicReference f36809h;

    /* renamed from: i */
    public volatile boolean f36810i;

    /* renamed from: h */
    public abstract Object mo14503h();

    public AbstractC8721b(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        super(abstractC8715a, spliterator);
        this.f36809h = new AtomicReference(null);
    }

    public AbstractC8721b(AbstractC8721b abstractC8721b, Spliterator spliterator) {
        super(abstractC8721b, spliterator);
        this.f36809h = abstractC8721b.f36809h;
    }

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    public final void compute() {
        Object obj;
        Spliterator trySplit;
        Spliterator spliterator = this.f36824b;
        long estimateSize = spliterator.estimateSize();
        long j8 = this.f36825c;
        if (j8 == 0) {
            j8 = AbstractC8731d.m14577e(estimateSize);
            this.f36825c = j8;
        }
        AtomicReference atomicReference = this.f36809h;
        boolean z8 = false;
        AbstractC8721b abstractC8721b = this;
        while (true) {
            obj = atomicReference.get();
            if (obj != null) {
                break;
            }
            boolean z9 = abstractC8721b.f36810i;
            if (!z9) {
                CountedCompleter<?> completer = abstractC8721b.getCompleter();
                while (true) {
                    AbstractC8721b abstractC8721b2 = (AbstractC8721b) ((AbstractC8731d) completer);
                    if (z9 || abstractC8721b2 == null) {
                        break;
                    }
                    z9 = abstractC8721b2.f36810i;
                    completer = abstractC8721b2.getCompleter();
                }
            }
            if (z9) {
                obj = abstractC8721b.mo14503h();
                break;
            }
            if (estimateSize <= j8 || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            AbstractC8721b abstractC8721b3 = (AbstractC8721b) abstractC8721b.mo14502c(trySplit);
            abstractC8721b.f36826d = abstractC8721b3;
            AbstractC8721b abstractC8721b4 = (AbstractC8721b) abstractC8721b.mo14502c(spliterator);
            abstractC8721b.f36827e = abstractC8721b4;
            abstractC8721b.setPendingCount(1);
            if (z8) {
                spliterator = trySplit;
                abstractC8721b = abstractC8721b3;
                abstractC8721b3 = abstractC8721b4;
            } else {
                abstractC8721b = abstractC8721b4;
            }
            z8 = !z8;
            abstractC8721b3.fork();
            estimateSize = spliterator.estimateSize();
        }
        obj = abstractC8721b.mo14501a();
        abstractC8721b.mo14574d(obj);
        abstractC8721b.tryComplete();
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: d */
    public final void mo14574d(Object obj) {
        if (!m14578b()) {
            this.f36828f = obj;
        } else if (obj != null) {
            AtomicReference atomicReference = this.f36809h;
            while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
            }
        }
    }

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final Object getRawResult() {
        return m14576i();
    }

    /* renamed from: i */
    public final Object m14576i() {
        if (m14578b()) {
            Object obj = this.f36809h.get();
            return obj == null ? mo14503h() : obj;
        }
        return this.f36828f;
    }

    /* renamed from: f */
    public void mo14540f() {
        this.f36810i = true;
    }

    /* renamed from: g */
    public final void m14575g() {
        AbstractC8721b abstractC8721b = this;
        for (AbstractC8721b abstractC8721b2 = (AbstractC8721b) ((AbstractC8731d) getCompleter()); abstractC8721b2 != null; abstractC8721b2 = (AbstractC8721b) ((AbstractC8731d) abstractC8721b2.getCompleter())) {
            if (abstractC8721b2.f36826d == abstractC8721b) {
                AbstractC8721b abstractC8721b3 = (AbstractC8721b) abstractC8721b2.f36827e;
                if (!abstractC8721b3.f36810i) {
                    abstractC8721b3.mo14540f();
                }
            }
            abstractC8721b = abstractC8721b2;
        }
    }
}
