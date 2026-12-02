package p304j$.util.stream;

/* renamed from: j$.util.stream.m2 */
/* loaded from: classes2.dex */
public final class C8779m2 extends AbstractC8729c2 {

    /* renamed from: b */
    public long f36884b;

    /* renamed from: c */
    public long f36885c;

    /* renamed from: d */
    public final /* synthetic */ C8784n2 f36886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8779m2(C8784n2 c8784n2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36886d = c8784n2;
        this.f36884b = c8784n2.f36889m;
        long j8 = c8784n2.f36890n;
        this.f36885c = j8 < 0 ? Long.MAX_VALUE : j8;
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36820a.mo14467m(AbstractC8808s1.m14663x(j8, this.f36886d.f36889m, this.f36885c));
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        long j9 = this.f36884b;
        if (j9 == 0) {
            long j10 = this.f36885c;
            if (j10 > 0) {
                this.f36885c = j10 - 1;
                this.f36820a.accept(j8);
                return;
            }
            return;
        }
        this.f36884b = j9 - 1;
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return this.f36885c == 0 || this.f36820a.mo14468o();
    }
}
