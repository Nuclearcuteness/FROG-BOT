package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.I */
/* loaded from: classes2.dex */
public final class C8626I extends AbstractC8721b {

    /* renamed from: j */
    public final C8596C f36644j;

    /* renamed from: k */
    public final boolean f36645k;

    public C8626I(C8596C c8596c, boolean z8, AbstractC8715a abstractC8715a, Spliterator spliterator) {
        super(abstractC8715a, spliterator);
        this.f36645k = z8;
        this.f36644j = c8596c;
    }

    public C8626I(C8626I c8626i, Spliterator spliterator) {
        super(c8626i, spliterator);
        this.f36645k = c8626i.f36645k;
        this.f36644j = c8626i.f36644j;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public final AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8626I(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8721b
    /* renamed from: h */
    public final Object mo14503h() {
        return this.f36644j.f36583b;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: a */
    public final Object mo14501a() {
        AbstractC8715a abstractC8715a = this.f36823a;
        InterfaceC8600C3 interfaceC8600C3 = (InterfaceC8600C3) this.f36644j.f36585d.get();
        abstractC8715a.m14570Q(this.f36824b, interfaceC8600C3);
        Object obj = interfaceC8600C3.get();
        if (this.f36645k) {
            if (obj != null) {
                AbstractC8731d abstractC8731d = this;
                while (abstractC8731d != null) {
                    AbstractC8731d abstractC8731d2 = (AbstractC8731d) abstractC8731d.getCompleter();
                    if (abstractC8731d2 != null && abstractC8731d2.f36826d != abstractC8731d) {
                        m14575g();
                        return obj;
                    }
                    abstractC8731d = abstractC8731d2;
                }
                AtomicReference atomicReference = this.f36809h;
                while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
                }
                return obj;
            }
        } else if (obj != null) {
            AtomicReference atomicReference2 = this.f36809h;
            while (!atomicReference2.compareAndSet(null, obj) && atomicReference2.get() == null) {
            }
        }
        return null;
    }

    @Override // p304j$.util.stream.AbstractC8731d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        if (this.f36645k) {
            C8626I c8626i = (C8626I) this.f36826d;
            C8626I c8626i2 = null;
            while (true) {
                if (c8626i != c8626i2) {
                    Object m14576i = c8626i.m14576i();
                    if (m14576i != null && this.f36644j.f36584c.test(m14576i)) {
                        mo14574d(m14576i);
                        AbstractC8731d abstractC8731d = this;
                        while (true) {
                            if (abstractC8731d != null) {
                                AbstractC8731d abstractC8731d2 = (AbstractC8731d) abstractC8731d.getCompleter();
                                if (abstractC8731d2 != null && abstractC8731d2.f36826d != abstractC8731d) {
                                    m14575g();
                                    break;
                                }
                                abstractC8731d = abstractC8731d2;
                            } else {
                                AtomicReference atomicReference = this.f36809h;
                                while (!atomicReference.compareAndSet(null, m14576i) && atomicReference.get() == null) {
                                }
                            }
                        }
                    } else {
                        c8626i2 = c8626i;
                        c8626i = (C8626I) this.f36827e;
                    }
                } else {
                    break;
                }
            }
        }
        super.onCompletion(countedCompleter);
    }
}
