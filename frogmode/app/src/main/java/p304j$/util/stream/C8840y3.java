package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.y3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8840y3 implements InterfaceC8754h2 {

    /* renamed from: a */
    public final /* synthetic */ int f36984a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f36985b;

    public /* synthetic */ C8840y3(Consumer consumer, int i8) {
        this.f36984a = i8;
        this.f36985b = consumer;
    }

    /* renamed from: b */
    private final /* synthetic */ void m14671b(long j8) {
    }

    /* renamed from: c */
    private final /* synthetic */ void m14672c(long j8) {
    }

    /* renamed from: d */
    private final /* synthetic */ void m14673d() {
    }

    /* renamed from: e */
    private final /* synthetic */ void m14674e() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        switch (this.f36984a) {
            case 0:
                AbstractC8808s1.m14643a();
                throw null;
            default:
                AbstractC8808s1.m14643a();
                throw null;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        switch (this.f36984a) {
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
        switch (this.f36984a) {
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
    public final void m14499q(Object obj) {
        switch (this.f36984a) {
            case 0:
                ((C8673R2) this.f36985b).m14499q(obj);
                break;
            default:
                this.f36985b.m14499q(obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36984a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
        int i8 = this.f36984a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final /* synthetic */ void mo14467m(long j8) {
        int i8 = this.f36984a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        switch (this.f36984a) {
        }
        return false;
    }
}
