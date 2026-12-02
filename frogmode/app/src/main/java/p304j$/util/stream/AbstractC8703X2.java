package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.X2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8703X2 implements Spliterator {

    /* renamed from: a */
    public final boolean f36768a;

    /* renamed from: b */
    public final AbstractC8715a f36769b;

    /* renamed from: c */
    public Supplier f36770c;

    /* renamed from: d */
    public Spliterator f36771d;

    /* renamed from: e */
    public InterfaceC8754h2 f36772e;

    /* renamed from: f */
    public BooleanSupplier f36773f;

    /* renamed from: g */
    public long f36774g;

    /* renamed from: h */
    public AbstractC8726c f36775h;

    /* renamed from: i */
    public boolean f36776i;

    /* renamed from: d */
    public abstract void mo14553d();

    /* renamed from: e */
    public abstract AbstractC8703X2 mo14554e(Spliterator spliterator);

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    public AbstractC8703X2(AbstractC8715a abstractC8715a, Supplier supplier, boolean z8) {
        this.f36769b = abstractC8715a;
        this.f36770c = supplier;
        this.f36771d = null;
        this.f36768a = z8;
    }

    public AbstractC8703X2(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8) {
        this.f36769b = abstractC8715a;
        this.f36770c = null;
        this.f36771d = spliterator;
        this.f36768a = z8;
    }

    /* renamed from: c */
    public final void m14552c() {
        if (this.f36771d == null) {
            this.f36771d = (Spliterator) this.f36770c.get();
            this.f36770c = null;
        }
    }

    /* renamed from: a */
    public final boolean m14550a() {
        AbstractC8726c abstractC8726c = this.f36775h;
        if (abstractC8726c == null) {
            if (this.f36776i) {
                return false;
            }
            m14552c();
            mo14553d();
            this.f36774g = 0L;
            this.f36772e.mo14467m(this.f36771d.getExactSizeIfKnown());
            return m14551b();
        }
        long j8 = this.f36774g + 1;
        this.f36774g = j8;
        boolean z8 = j8 < abstractC8726c.count();
        if (z8) {
            return z8;
        }
        this.f36774g = 0L;
        this.f36775h.clear();
        return m14551b();
    }

    @Override // p304j$.util.Spliterator
    public Spliterator trySplit() {
        if (!this.f36768a || this.f36775h != null || this.f36776i) {
            return null;
        }
        m14552c();
        Spliterator trySplit = this.f36771d.trySplit();
        if (trySplit == null) {
            return null;
        }
        return mo14554e(trySplit);
    }

    /* renamed from: b */
    public final boolean m14551b() {
        while (this.f36775h.count() == 0) {
            if (this.f36772e.mo14468o() || !this.f36773f.getAsBoolean()) {
                if (this.f36776i) {
                    return false;
                }
                this.f36772e.mo14466l();
                this.f36776i = true;
            }
        }
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        m14552c();
        return this.f36771d.estimateSize();
    }

    @Override // p304j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        m14552c();
        if (EnumC8693V2.SIZED.m14545t(this.f36769b.f36797f)) {
            return this.f36771d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        m14552c();
        int i8 = this.f36769b.f36797f;
        int i9 = i8 & ((~i8) >> 1) & EnumC8693V2.f36742j & EnumC8693V2.f36738f;
        return (i9 & 64) != 0 ? (i9 & (-16449)) | (this.f36771d.characteristics() & 16448) : i9;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC8385a.m14056q(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f36771d);
    }
}
