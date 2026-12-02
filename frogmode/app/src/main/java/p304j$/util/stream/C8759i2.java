package p304j$.util.stream;

/* renamed from: j$.util.stream.i2 */
/* loaded from: classes2.dex */
public final class C8759i2 extends AbstractC8734d2 {

    /* renamed from: b */
    public long f36855b;

    /* renamed from: c */
    public long f36856c;

    /* renamed from: d */
    public final /* synthetic */ C8764j2 f36857d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8759i2(C8764j2 c8764j2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36857d = c8764j2;
        this.f36855b = c8764j2.f36863m;
        long j8 = c8764j2.f36864n;
        this.f36856c = j8 < 0 ? Long.MAX_VALUE : j8;
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36831a.mo14467m(AbstractC8808s1.m14663x(j8, this.f36857d.f36863m, this.f36856c));
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        long j8 = this.f36855b;
        if (j8 == 0) {
            long j9 = this.f36856c;
            if (j9 > 0) {
                this.f36856c = j9 - 1;
                this.f36831a.m14499q((InterfaceC8754h2) obj);
                return;
            }
            return;
        }
        this.f36855b = j8 - 1;
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return this.f36856c == 0 || this.f36831a.mo14468o();
    }
}
