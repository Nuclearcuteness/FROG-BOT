package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.u1 */
/* loaded from: classes2.dex */
public final class C8818u1 extends AbstractC8658O1 implements InterfaceC8653N1, InterfaceC8749g2 {

    /* renamed from: b */
    public final /* synthetic */ Supplier f36952b;

    /* renamed from: c */
    public final /* synthetic */ ObjLongConsumer f36953c;

    /* renamed from: d */
    public final /* synthetic */ C8786o f36954d;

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

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        this.f36685a = this.f36954d.apply(this.f36685a, ((C8818u1) interfaceC8653N1).f36685a);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36685a = this.f36952b.get();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        this.f36953c.accept(this.f36685a, j8);
    }

    public C8818u1(Supplier supplier, ObjLongConsumer objLongConsumer, C8786o c8786o) {
        this.f36952b = supplier;
        this.f36953c = objLongConsumer;
        this.f36954d = c8786o;
    }
}
