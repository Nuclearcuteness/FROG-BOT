package p304j$.util.stream;

/* renamed from: j$.util.stream.k2 */
/* loaded from: classes2.dex */
public final class C8769k2 extends AbstractC8724b2 {

    /* renamed from: b */
    public long f36873b;

    /* renamed from: c */
    public long f36874c;

    /* renamed from: d */
    public final /* synthetic */ C8774l2 f36875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8769k2(C8774l2 c8774l2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36875d = c8774l2;
        this.f36873b = c8774l2.f36881m;
        long j8 = c8774l2.f36882n;
        this.f36874c = j8 < 0 ? Long.MAX_VALUE : j8;
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36811a.mo14467m(AbstractC8808s1.m14663x(j8, this.f36875d.f36881m, this.f36874c));
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        long j8 = this.f36873b;
        if (j8 == 0) {
            long j9 = this.f36874c;
            if (j9 > 0) {
                this.f36874c = j9 - 1;
                this.f36811a.accept(i8);
                return;
            }
            return;
        }
        this.f36873b = j8 - 1;
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return this.f36874c == 0 || this.f36811a.mo14468o();
    }
}
