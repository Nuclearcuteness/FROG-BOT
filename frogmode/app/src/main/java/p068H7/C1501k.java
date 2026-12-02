package p068H7;

import java.io.IOException;
import p034D7.AbstractC0640a;
import p085J7.C1967n;

/* renamed from: H7.k */
/* loaded from: classes3.dex */
public final class C1501k extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ C1508r f5264e;

    /* renamed from: f */
    public final /* synthetic */ C1516z f5265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1501k(String str, C1508r c1508r, C1516z c1516z) {
        super(str, true);
        this.f5264e = c1508r;
        this.f5265f = c1516z;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        try {
            this.f5264e.f5296m.mo2018b(this.f5265f);
            return -1L;
        } catch (IOException e3) {
            C1967n c1967n = C1967n.f7104a;
            C1967n c1967n2 = C1967n.f7104a;
            String str = "Http2Connection.Listener failure for " + this.f5264e.f5298o;
            c1967n2.getClass();
            C1967n.m4131i(4, str, e3);
            try {
                this.f5265f.m3252c(2, e3);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
