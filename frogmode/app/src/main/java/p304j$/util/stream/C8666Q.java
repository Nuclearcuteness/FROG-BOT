package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.Q */
/* loaded from: classes2.dex */
public final class C8666Q extends CountedCompleter {

    /* renamed from: a */
    public Spliterator f36703a;

    /* renamed from: b */
    public final InterfaceC8754h2 f36704b;

    /* renamed from: c */
    public final AbstractC8715a f36705c;

    /* renamed from: d */
    public long f36706d;

    public C8666Q(AbstractC8715a abstractC8715a, Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        super(null);
        this.f36704b = interfaceC8754h2;
        this.f36705c = abstractC8715a;
        this.f36703a = spliterator;
        this.f36706d = 0L;
    }

    public C8666Q(C8666Q c8666q, Spliterator spliterator) {
        super(c8666q);
        this.f36703a = spliterator;
        this.f36704b = c8666q.f36704b;
        this.f36706d = c8666q.f36706d;
        this.f36705c = c8666q.f36705c;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f36703a;
        long estimateSize = spliterator.estimateSize();
        long j8 = this.f36706d;
        if (j8 == 0) {
            j8 = AbstractC8731d.m14577e(estimateSize);
            this.f36706d = j8;
        }
        boolean m14545t = EnumC8693V2.SHORT_CIRCUIT.m14545t(this.f36705c.f36797f);
        InterfaceC8754h2 interfaceC8754h2 = this.f36704b;
        boolean z8 = false;
        C8666Q c8666q = this;
        while (true) {
            if (m14545t && interfaceC8754h2.mo14468o()) {
                break;
            }
            if (estimateSize <= j8 || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            C8666Q c8666q2 = new C8666Q(c8666q, trySplit);
            c8666q.addToPendingCount(1);
            if (z8) {
                spliterator = trySplit;
            } else {
                C8666Q c8666q3 = c8666q;
                c8666q = c8666q2;
                c8666q2 = c8666q3;
            }
            z8 = !z8;
            c8666q.fork();
            c8666q = c8666q2;
            estimateSize = spliterator.estimateSize();
        }
        c8666q.f36705c.m14573z(spliterator, interfaceC8754h2);
        c8666q.f36703a = null;
        c8666q.propagateCompletion();
    }
}
