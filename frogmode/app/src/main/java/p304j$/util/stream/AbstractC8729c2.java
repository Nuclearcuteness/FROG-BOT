package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Objects;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.c2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8729c2 implements InterfaceC8749g2 {

    /* renamed from: a */
    public final InterfaceC8754h2 f36820a;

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
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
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

    public AbstractC8729c2(InterfaceC8754h2 interfaceC8754h2) {
        this.f36820a = (InterfaceC8754h2) Objects.requireNonNull(interfaceC8754h2);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        this.f36820a.mo14467m(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public void mo14466l() {
        this.f36820a.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public boolean mo14468o() {
        return this.f36820a.mo14468o();
    }
}
