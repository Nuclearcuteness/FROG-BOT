package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.util.stream.P */
/* loaded from: classes2.dex */
public final class C8661P extends CountedCompleter {

    /* renamed from: a */
    public final AbstractC8715a f36687a;

    /* renamed from: b */
    public Spliterator f36688b;

    /* renamed from: c */
    public final long f36689c;

    /* renamed from: d */
    public final ConcurrentHashMap f36690d;

    /* renamed from: e */
    public final AbstractC8656O f36691e;

    /* renamed from: f */
    public final C8661P f36692f;

    /* renamed from: g */
    public InterfaceC8602D0 f36693g;

    public C8661P(AbstractC8715a abstractC8715a, Spliterator spliterator, AbstractC8656O abstractC8656O) {
        super(null);
        this.f36687a = abstractC8715a;
        this.f36688b = spliterator;
        this.f36689c = AbstractC8731d.m14577e(spliterator.estimateSize());
        this.f36690d = new ConcurrentHashMap(Math.max(16, AbstractC8731d.f36822g << 1));
        this.f36691e = abstractC8656O;
        this.f36692f = null;
    }

    public C8661P(C8661P c8661p, Spliterator spliterator, C8661P c8661p2) {
        super(c8661p);
        this.f36687a = c8661p.f36687a;
        this.f36688b = spliterator;
        this.f36689c = c8661p.f36689c;
        this.f36690d = c8661p.f36690d;
        this.f36691e = c8661p.f36691e;
        this.f36692f = c8661p2;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f36688b;
        long j8 = this.f36689c;
        boolean z8 = false;
        C8661P c8661p = this;
        while (spliterator.estimateSize() > j8 && (trySplit = spliterator.trySplit()) != null) {
            C8661P c8661p2 = new C8661P(c8661p, trySplit, c8661p.f36692f);
            C8661P c8661p3 = new C8661P(c8661p, spliterator, c8661p2);
            c8661p.addToPendingCount(1);
            c8661p3.addToPendingCount(1);
            c8661p.f36690d.put(c8661p2, c8661p3);
            if (c8661p.f36692f != null) {
                c8661p2.addToPendingCount(1);
                if (c8661p.f36690d.replace(c8661p.f36692f, c8661p, c8661p2)) {
                    c8661p.addToPendingCount(-1);
                } else {
                    c8661p2.addToPendingCount(-1);
                }
            }
            if (z8) {
                spliterator = trySplit;
                c8661p = c8661p2;
                c8661p2 = c8661p3;
            } else {
                c8661p = c8661p3;
            }
            z8 = !z8;
            c8661p2.fork();
        }
        if (c8661p.getPendingCount() > 0) {
            C8781n c8781n = new C8781n(19);
            AbstractC8715a abstractC8715a = c8661p.f36687a;
            InterfaceC8822v0 mo14560I = abstractC8715a.mo14560I(abstractC8715a.m14567F(spliterator), c8781n);
            c8661p.f36687a.m14570Q(spliterator, mo14560I);
            c8661p.f36693g = mo14560I.mo14527a();
            c8661p.f36688b = null;
        }
        c8661p.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        InterfaceC8602D0 interfaceC8602D0 = this.f36693g;
        if (interfaceC8602D0 != null) {
            interfaceC8602D0.forEach(this.f36691e);
            this.f36693g = null;
        } else {
            Spliterator spliterator = this.f36688b;
            if (spliterator != null) {
                this.f36687a.m14570Q(spliterator, this.f36691e);
                this.f36688b = null;
            }
        }
        C8661P c8661p = (C8661P) this.f36690d.remove(this);
        if (c8661p != null) {
            c8661p.tryComplete();
        }
    }
}
