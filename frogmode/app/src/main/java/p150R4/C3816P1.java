package p150R4;

import android.os.SystemClock;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.C5132e0;

/* renamed from: R4.P1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3816P1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f13845m;

    /* renamed from: n */
    public final /* synthetic */ C5130d0 f13846n;

    /* renamed from: o */
    public final /* synthetic */ C5132e0 f13847o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f13848p;

    public /* synthetic */ C3816P1(C5130d0 c5130d0, C5132e0 c5132e0, InterfaceC5040a interfaceC5040a, int i8) {
        this.f13845m = i8;
        this.f13846n = c5130d0;
        this.f13847o = c5132e0;
        this.f13848p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f13845m) {
            case 0:
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C5132e0 c5132e0 = this.f13847o;
                long m8391f = elapsedRealtime - c5132e0.m8391f();
                C5130d0 c5130d0 = this.f13846n;
                c5130d0.m8390g(m8391f <= 900 ? 1 + c5130d0.m8389f() : 1);
                c5132e0.m8392g(elapsedRealtime);
                if (c5130d0.m8389f() >= 3) {
                    c5130d0.m8390g(0);
                    this.f13848p.mo15a();
                }
                break;
            default:
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                C5132e0 c5132e02 = this.f13847o;
                long m8391f2 = elapsedRealtime2 - c5132e02.m8391f();
                C5130d0 c5130d02 = this.f13846n;
                c5130d02.m8390g(m8391f2 <= 900 ? 1 + c5130d02.m8389f() : 1);
                c5132e02.m8392g(elapsedRealtime2);
                if (c5130d02.m8389f() >= 3) {
                    c5130d02.m8390g(0);
                    this.f13848p.mo15a();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
