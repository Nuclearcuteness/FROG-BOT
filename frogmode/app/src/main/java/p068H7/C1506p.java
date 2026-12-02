package p068H7;

import java.io.IOException;
import p034D7.AbstractC0640a;

/* renamed from: H7.p */
/* loaded from: classes3.dex */
public final class C1506p extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ C1508r f5280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1506p(String str, C1508r c1508r) {
        super(str, true);
        this.f5280e = c1508r;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        C1508r c1508r = this.f5280e;
        c1508r.getClass();
        try {
            c1508r.f5293I.m3189m(2, 0, false);
            return -1L;
        } catch (IOException e3) {
            c1508r.m3231b(2, 2, e3);
            return -1L;
        }
    }
}
