package p068H7;

import java.io.IOException;
import p034D7.AbstractC0640a;

/* renamed from: H7.q */
/* loaded from: classes3.dex */
public final class C1507q extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ C1508r f5281e;

    /* renamed from: f */
    public final /* synthetic */ int f5282f;

    /* renamed from: g */
    public final /* synthetic */ long f5283g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1507q(String str, C1508r c1508r, int i8, long j8) {
        super(str, true);
        this.f5281e = c1508r;
        this.f5282f = i8;
        this.f5283g = j8;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        C1508r c1508r = this.f5281e;
        try {
            c1508r.f5293I.m3192u(this.f5282f, this.f5283g);
            return -1L;
        } catch (IOException e3) {
            c1508r.m3231b(2, 2, e3);
            return -1L;
        }
    }
}
