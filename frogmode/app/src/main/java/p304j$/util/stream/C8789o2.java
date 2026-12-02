package p304j$.util.stream;

/* renamed from: j$.util.stream.o2 */
/* loaded from: classes2.dex */
public final class C8789o2 extends AbstractC8718a2 {

    /* renamed from: b */
    public long f36900b;

    /* renamed from: c */
    public long f36901c;

    /* renamed from: d */
    public final /* synthetic */ C8794p2 f36902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8789o2(C8794p2 c8794p2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36902d = c8794p2;
        this.f36900b = c8794p2.f36907m;
        long j8 = c8794p2.f36908n;
        this.f36901c = j8 < 0 ? Long.MAX_VALUE : j8;
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36805a.mo14467m(AbstractC8808s1.m14663x(j8, this.f36902d.f36907m, this.f36901c));
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        long j8 = this.f36900b;
        if (j8 == 0) {
            long j9 = this.f36901c;
            if (j9 > 0) {
                this.f36901c = j9 - 1;
                this.f36805a.accept(d8);
                return;
            }
            return;
        }
        this.f36900b = j8 - 1;
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return this.f36901c == 0 || this.f36805a.mo14468o();
    }
}
