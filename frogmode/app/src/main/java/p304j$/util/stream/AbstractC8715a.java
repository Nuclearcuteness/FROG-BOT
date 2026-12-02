package p304j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.Supplier;
import p304j$.time.C8426e;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.a */
/* loaded from: classes2.dex */
public abstract class AbstractC8715a implements InterfaceC8746g, AutoCloseable {

    /* renamed from: a */
    public final AbstractC8715a f36792a;

    /* renamed from: b */
    public final AbstractC8715a f36793b;

    /* renamed from: c */
    public final int f36794c;

    /* renamed from: d */
    public final AbstractC8715a f36795d;

    /* renamed from: e */
    public int f36796e;

    /* renamed from: f */
    public int f36797f;

    /* renamed from: g */
    public Spliterator f36798g;

    /* renamed from: h */
    public boolean f36799h;

    /* renamed from: i */
    public final boolean f36800i;

    /* renamed from: j */
    public Runnable f36801j;

    /* renamed from: k */
    public boolean f36802k;

    /* renamed from: E */
    public abstract InterfaceC8602D0 mo14557E(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8, IntFunction intFunction);

    /* renamed from: G */
    public abstract boolean mo14558G(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2);

    /* renamed from: H */
    public abstract EnumC8698W2 mo14559H();

    /* renamed from: I */
    public abstract InterfaceC8822v0 mo14560I(long j8, IntFunction intFunction);

    /* renamed from: L */
    public abstract boolean mo14549L();

    /* renamed from: M */
    public abstract InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2);

    /* renamed from: P */
    public abstract Spliterator mo14561P(AbstractC8715a abstractC8715a, Supplier supplier, boolean z8);

    public AbstractC8715a(Spliterator spliterator, int i8, boolean z8) {
        this.f36793b = null;
        this.f36798g = spliterator;
        this.f36792a = this;
        int i9 = EnumC8693V2.f36739g & i8;
        this.f36794c = i9;
        this.f36797f = (~(i9 << 1)) & EnumC8693V2.f36744l;
        this.f36796e = 0;
        this.f36802k = z8;
    }

    public AbstractC8715a(AbstractC8715a abstractC8715a, int i8) {
        if (abstractC8715a.f36799h) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        abstractC8715a.f36799h = true;
        abstractC8715a.f36795d = this;
        this.f36793b = abstractC8715a;
        this.f36794c = EnumC8693V2.f36740h & i8;
        this.f36797f = EnumC8693V2.m14541o(i8, abstractC8715a.f36797f);
        AbstractC8715a abstractC8715a2 = abstractC8715a.f36792a;
        this.f36792a = abstractC8715a2;
        if (mo14549L()) {
            abstractC8715a2.f36800i = true;
        }
        this.f36796e = abstractC8715a.f36796e + 1;
    }

    /* renamed from: C */
    public final Object m14565C(InterfaceC8595B3 interfaceC8595B3) {
        if (this.f36799h) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f36799h = true;
        if (this.f36792a.f36802k) {
            return interfaceC8595B3.mo14448c(this, m14568N(interfaceC8595B3.mo14449d()));
        }
        return interfaceC8595B3.mo14447b(this, m14568N(interfaceC8595B3.mo14449d()));
    }

    /* renamed from: D */
    public final InterfaceC8602D0 m14566D(IntFunction intFunction) {
        AbstractC8715a abstractC8715a;
        if (this.f36799h) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f36799h = true;
        if (this.f36792a.f36802k && (abstractC8715a = this.f36793b) != null && mo14549L()) {
            this.f36796e = 0;
            return mo14470J(abstractC8715a, abstractC8715a.m14568N(0), intFunction);
        }
        return m14564B(m14568N(0), true, intFunction);
    }

    /* renamed from: O */
    public final Spliterator m14569O() {
        AbstractC8715a abstractC8715a = this.f36792a;
        if (this != abstractC8715a) {
            throw new IllegalStateException();
        }
        if (this.f36799h) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f36799h = true;
        Spliterator spliterator = abstractC8715a.f36798g;
        if (spliterator != null) {
            abstractC8715a.f36798g = null;
            return spliterator;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g sequential() {
        this.f36792a.f36802k = false;
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g parallel() {
        this.f36792a.f36802k = true;
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f36799h = true;
        this.f36798g = null;
        AbstractC8715a abstractC8715a = this.f36792a;
        Runnable runnable = abstractC8715a.f36801j;
        if (runnable != null) {
            abstractC8715a.f36801j = null;
            runnable.run();
        }
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g onClose(Runnable runnable) {
        if (this.f36799h) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        Objects.requireNonNull(runnable);
        AbstractC8715a abstractC8715a = this.f36792a;
        Runnable runnable2 = abstractC8715a.f36801j;
        if (runnable2 != null) {
            runnable = new RunnableC8590A3(runnable2, runnable);
        }
        abstractC8715a.f36801j = runnable;
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public Spliterator spliterator() {
        if (this.f36799h) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f36799h = true;
        AbstractC8715a abstractC8715a = this.f36792a;
        if (this == abstractC8715a) {
            Spliterator spliterator = abstractC8715a.f36798g;
            if (spliterator != null) {
                abstractC8715a.f36798g = null;
                return spliterator;
            }
            throw new IllegalStateException("source already consumed or closed");
        }
        return mo14561P(this, new C8572h(this, 1), abstractC8715a.f36802k);
    }

    /* renamed from: B */
    public final InterfaceC8602D0 m14564B(Spliterator spliterator, boolean z8, IntFunction intFunction) {
        if (this.f36792a.f36802k) {
            return mo14557E(this, spliterator, z8, intFunction);
        }
        InterfaceC8822v0 mo14560I = mo14560I(m14567F(spliterator), intFunction);
        m14570Q(spliterator, mo14560I);
        return mo14560I.mo14527a();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final boolean isParallel() {
        return this.f36792a.f36802k;
    }

    /* renamed from: N */
    public final Spliterator m14568N(int i8) {
        int i9;
        int i10;
        AbstractC8715a abstractC8715a = this.f36792a;
        Spliterator spliterator = abstractC8715a.f36798g;
        if (spliterator != null) {
            abstractC8715a.f36798g = null;
            if (abstractC8715a.f36802k && abstractC8715a.f36800i) {
                AbstractC8715a abstractC8715a2 = abstractC8715a.f36795d;
                int i11 = 1;
                while (abstractC8715a != this) {
                    int i12 = abstractC8715a2.f36794c;
                    if (abstractC8715a2.mo14549L()) {
                        if (EnumC8693V2.SHORT_CIRCUIT.m14545t(i12)) {
                            i12 &= ~EnumC8693V2.f36753u;
                        }
                        spliterator = abstractC8715a2.mo14471K(abstractC8715a, spliterator);
                        if (spliterator.hasCharacteristics(64)) {
                            i9 = (~EnumC8693V2.f36752t) & i12;
                            i10 = EnumC8693V2.f36751s;
                        } else {
                            i9 = (~EnumC8693V2.f36751s) & i12;
                            i10 = EnumC8693V2.f36752t;
                        }
                        i12 = i9 | i10;
                        i11 = 0;
                    }
                    int i13 = i11 + 1;
                    abstractC8715a2.f36796e = i11;
                    abstractC8715a2.f36797f = EnumC8693V2.m14541o(i12, abstractC8715a.f36797f);
                    AbstractC8715a abstractC8715a3 = abstractC8715a2;
                    abstractC8715a2 = abstractC8715a2.f36795d;
                    abstractC8715a = abstractC8715a3;
                    i11 = i13;
                }
            }
            if (i8 != 0) {
                this.f36797f = EnumC8693V2.m14541o(i8, this.f36797f);
            }
            return spliterator;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    /* renamed from: F */
    public final long m14567F(Spliterator spliterator) {
        if (EnumC8693V2.SIZED.m14545t(this.f36797f)) {
            return spliterator.getExactSizeIfKnown();
        }
        return -1L;
    }

    /* renamed from: Q */
    public final InterfaceC8754h2 m14570Q(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        m14573z(spliterator, m14571R((InterfaceC8754h2) Objects.requireNonNull(interfaceC8754h2)));
        return interfaceC8754h2;
    }

    /* renamed from: z */
    public final void m14573z(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        Objects.requireNonNull(interfaceC8754h2);
        if (!EnumC8693V2.SHORT_CIRCUIT.m14545t(this.f36797f)) {
            interfaceC8754h2.mo14467m(spliterator.getExactSizeIfKnown());
            spliterator.forEachRemaining(interfaceC8754h2);
            interfaceC8754h2.mo14466l();
            return;
        }
        m14563A(spliterator, interfaceC8754h2);
    }

    /* renamed from: A */
    public final boolean m14563A(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        AbstractC8715a abstractC8715a = this;
        while (abstractC8715a.f36796e > 0) {
            abstractC8715a = abstractC8715a.f36793b;
        }
        interfaceC8754h2.mo14467m(spliterator.getExactSizeIfKnown());
        boolean mo14558G = abstractC8715a.mo14558G(spliterator, interfaceC8754h2);
        interfaceC8754h2.mo14466l();
        return mo14558G;
    }

    /* renamed from: R */
    public final InterfaceC8754h2 m14571R(InterfaceC8754h2 interfaceC8754h2) {
        Objects.requireNonNull(interfaceC8754h2);
        AbstractC8715a abstractC8715a = this;
        while (abstractC8715a.f36796e > 0) {
            AbstractC8715a abstractC8715a2 = abstractC8715a.f36793b;
            interfaceC8754h2 = abstractC8715a.mo14472M(abstractC8715a2.f36797f, interfaceC8754h2);
            abstractC8715a = abstractC8715a2;
        }
        return interfaceC8754h2;
    }

    /* renamed from: S */
    public final Spliterator m14572S(Spliterator spliterator) {
        return this.f36796e == 0 ? spliterator : mo14561P(this, new C8572h(spliterator, 2), this.f36792a.f36802k);
    }

    /* renamed from: J */
    public InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    /* renamed from: K */
    public Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return mo14470J(abstractC8715a, spliterator, new C8426e(15)).spliterator();
    }
}
