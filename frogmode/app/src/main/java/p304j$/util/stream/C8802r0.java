package p304j$.util.stream;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.C8555s;

/* renamed from: j$.util.stream.r0 */
/* loaded from: classes2.dex */
public final class C8802r0 extends AbstractC8721b {

    /* renamed from: j */
    public final C8555s f36922j;

    public C8802r0(C8555s c8555s, AbstractC8715a abstractC8715a, Spliterator spliterator) {
        super(abstractC8715a, spliterator);
        this.f36922j = c8555s;
    }

    public C8802r0(C8802r0 c8802r0, Spliterator spliterator) {
        super(c8802r0, spliterator);
        this.f36922j = c8802r0.f36922j;
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: c */
    public final AbstractC8731d mo14502c(Spliterator spliterator) {
        return new C8802r0(this, spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8731d
    /* renamed from: a */
    public final Object mo14501a() {
        AbstractC8715a abstractC8715a = this.f36823a;
        AbstractC8792p0 abstractC8792p0 = (AbstractC8792p0) ((Supplier) this.f36922j.f36514c).get();
        abstractC8715a.m14570Q(this.f36824b, abstractC8792p0);
        boolean z8 = abstractC8792p0.f36906b;
        if (z8 == ((EnumC8797q0) this.f36922j.f36513b).f36913b) {
            Boolean valueOf = Boolean.valueOf(z8);
            AtomicReference atomicReference = this.f36809h;
            while (!atomicReference.compareAndSet(null, valueOf) && atomicReference.get() == null) {
            }
        }
        return null;
    }

    @Override // p304j$.util.stream.AbstractC8721b
    /* renamed from: h */
    public final Object mo14503h() {
        return Boolean.valueOf(!((EnumC8797q0) this.f36922j.f36513b).f36913b);
    }
}
