package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Objects;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.b2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8724b2 implements InterfaceC8744f2 {

    /* renamed from: a */
    public final InterfaceC8754h2 f36811a;

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
    }

    public AbstractC8724b2(InterfaceC8754h2 interfaceC8754h2) {
        this.f36811a = (InterfaceC8754h2) Objects.requireNonNull(interfaceC8754h2);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        this.f36811a.mo14467m(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public void mo14466l() {
        this.f36811a.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public boolean mo14468o() {
        return this.f36811a.mo14468o();
    }
}
