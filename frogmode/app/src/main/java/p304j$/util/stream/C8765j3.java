package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.j3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8765j3 implements InterfaceC8749g2 {

    /* renamed from: a */
    public final /* synthetic */ int f36865a;

    /* renamed from: b */
    public final /* synthetic */ LongConsumer f36866b;

    public /* synthetic */ C8765j3(LongConsumer longConsumer, int i8) {
        this.f36865a = i8;
        this.f36866b = longConsumer;
    }

    /* renamed from: b */
    private final /* synthetic */ void m14605b(long j8) {
    }

    /* renamed from: c */
    private final /* synthetic */ void m14606c(long j8) {
    }

    /* renamed from: d */
    private final /* synthetic */ void m14607d() {
    }

    /* renamed from: e */
    private final /* synthetic */ void m14608e() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        switch (this.f36865a) {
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
        switch (this.f36865a) {
            case 0:
                AbstractC8808s1.m14650k();
                throw null;
            default:
                AbstractC8808s1.m14650k();
                throw null;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        switch (this.f36865a) {
            case 0:
                this.f36866b.accept(j8);
                break;
            default:
                ((C8659O2) this.f36866b).accept(j8);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        switch (this.f36865a) {
            case 0:
                mo14523k((Long) obj);
                break;
            default:
                mo14523k((Long) obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36865a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f36865a) {
        }
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2
    /* renamed from: k */
    public final /* synthetic */ void mo14523k(Long l8) {
        switch (this.f36865a) {
            case 0:
                AbstractC8808s1.m14648i(this, l8);
                break;
            default:
                AbstractC8808s1.m14648i(this, l8);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
        int i8 = this.f36865a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final /* synthetic */ void mo14467m(long j8) {
        int i8 = this.f36865a;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        switch (this.f36865a) {
        }
        return false;
    }
}
