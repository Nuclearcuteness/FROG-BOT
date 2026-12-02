package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8579m;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.M1 */
/* loaded from: classes2.dex */
public final class C8648M1 implements InterfaceC8653N1, InterfaceC8749g2 {

    /* renamed from: a */
    public boolean f36678a;

    /* renamed from: b */
    public long f36679b;

    /* renamed from: c */
    public final /* synthetic */ LongBinaryOperator f36680c;

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14523k((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2
    /* renamed from: k */
    public final /* synthetic */ void mo14523k(Long l8) {
        AbstractC8808s1.m14648i(this, l8);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    public C8648M1(LongBinaryOperator longBinaryOperator) {
        this.f36680c = longBinaryOperator;
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        C8648M1 c8648m1 = (C8648M1) interfaceC8653N1;
        if (c8648m1.f36678a) {
            return;
        }
        accept(c8648m1.f36679b);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36678a = true;
        this.f36679b = 0L;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        if (this.f36678a) {
            this.f36678a = false;
            this.f36679b = j8;
        } else {
            this.f36679b = this.f36680c.applyAsLong(this.f36679b, j8);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f36678a ? C8579m.f36561c : new C8579m(this.f36679b);
    }
}
