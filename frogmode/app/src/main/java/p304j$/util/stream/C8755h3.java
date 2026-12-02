package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.h3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8755h3 implements InterfaceC8744f2 {

    /* renamed from: a */
    public final /* synthetic */ int f36851a;

    /* renamed from: b */
    public final /* synthetic */ IntConsumer f36852b;

    public /* synthetic */ C8755h3(IntConsumer intConsumer, int i8) {
        this.f36851a = i8;
        this.f36852b = intConsumer;
    }

    /* renamed from: b */
    private final /* synthetic */ void m14600b(long j8) {
    }

    /* renamed from: c */
    private final /* synthetic */ void m14601c(long j8) {
    }

    /* renamed from: d */
    private final /* synthetic */ void m14602d() {
    }

    /* renamed from: e */
    private final /* synthetic */ void m14603e() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        switch (this.f36851a) {
            case 0:
                AbstractC8808s1.m14643a();
                throw null;
            default:
                AbstractC8808s1.m14643a();
                throw null;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        switch (this.f36851a) {
            case 0:
                this.f36852b.accept(i8);
                break;
            default:
                ((C8649M2) this.f36852b).accept(i8);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        switch (this.f36851a) {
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
        switch (this.f36851a) {
            case 0:
                mo14500n((Integer) obj);
                break;
            default:
                mo14500n((Integer) obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36851a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f36851a) {
        }
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
        int i8 = this.f36851a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final /* synthetic */ void mo14467m(long j8) {
        int i8 = this.f36851a;
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        switch (this.f36851a) {
            case 0:
                AbstractC8808s1.m14646g(this, num);
                break;
            default:
                AbstractC8808s1.m14646g(this, num);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        switch (this.f36851a) {
        }
        return false;
    }
}
