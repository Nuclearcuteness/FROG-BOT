package p068H7;

import java.io.IOException;
import p034D7.AbstractC0640a;
import p188W.AbstractC5147m;

/* renamed from: H7.l */
/* loaded from: classes3.dex */
public final class C1502l extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ int f5266e;

    /* renamed from: f */
    public final /* synthetic */ C1508r f5267f;

    /* renamed from: g */
    public final /* synthetic */ int f5268g;

    /* renamed from: h */
    public final /* synthetic */ int f5269h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1502l(String str, C1508r c1508r, int i8, int i9, int i10) {
        super(str, true);
        this.f5266e = i10;
        this.f5267f = c1508r;
        this.f5268g = i8;
        this.f5269h = i9;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        switch (this.f5266e) {
            case 0:
                int i8 = this.f5268g;
                int i9 = this.f5269h;
                C1508r c1508r = this.f5267f;
                c1508r.getClass();
                try {
                    c1508r.f5293I.m3189m(i8, i9, true);
                    return -1L;
                } catch (IOException e3) {
                    c1508r.m3231b(2, 2, e3);
                    return -1L;
                }
            case 1:
                C1488D c1488d = this.f5267f.f5306w;
                int i10 = this.f5269h;
                c1488d.getClass();
                AbstractC5147m.m8455z(i10, "errorCode");
                synchronized (this.f5267f) {
                    this.f5267f.f5295K.remove(Integer.valueOf(this.f5268g));
                }
                return -1L;
            default:
                C1508r c1508r2 = this.f5267f;
                try {
                    int i11 = this.f5268g;
                    int i12 = this.f5269h;
                    c1508r2.getClass();
                    AbstractC5147m.m8455z(i12, "statusCode");
                    c1508r2.f5293I.m3190q(i11, i12);
                    return -1L;
                } catch (IOException e8) {
                    c1508r2.m3231b(2, 2, e8);
                    return -1L;
                }
        }
    }
}
