package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.f3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8745f3 implements InterfaceC8739e2 {

    /* renamed from: a */
    public final /* synthetic */ int f36840a;

    /* renamed from: b */
    public final /* synthetic */ DoubleConsumer f36841b;

    public /* synthetic */ C8745f3(DoubleConsumer doubleConsumer, int i8) {
        this.f36840a = i8;
        this.f36841b = doubleConsumer;
    }

    /* renamed from: b */
    private final /* synthetic */ void m14581b(long j8) {
    }

    /* renamed from: c */
    private final /* synthetic */ void m14582c(long j8) {
    }

    /* renamed from: d */
    private final /* synthetic */ void m14583d() {
    }

    /* renamed from: e */
    private final /* synthetic */ void m14584e() {
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        switch (this.f36840a) {
            case 0:
                this.f36841b.accept(d8);
                break;
            default:
                ((C8639K2) this.f36841b).accept(d8);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        switch (this.f36840a) {
            case 0:
                AbstractC8808s1.m14650k();
                throw null;
            default:
                AbstractC8808s1.m14650k();
                throw null;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        switch (this.f36840a) {
            case 0:
                AbstractC8808s1.m14651l();
                throw null;
            default:
                AbstractC8808s1.m14651l();
                throw null;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        switch (this.f36840a) {
            case 0:
                mo14469q((Double) obj);
                break;
            default:
                mo14469q((Double) obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36840a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f36840a) {
        }
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
        int i8 = this.f36840a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final /* synthetic */ void mo14467m(long j8) {
        int i8 = this.f36840a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        switch (this.f36840a) {
        }
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        switch (this.f36840a) {
            case 0:
                AbstractC8808s1.m14644e(this, d8);
                break;
            default:
                AbstractC8808s1.m14644e(this, d8);
                break;
        }
    }
}
