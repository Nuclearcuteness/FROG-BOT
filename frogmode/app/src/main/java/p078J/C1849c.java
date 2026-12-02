package p078J;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p035E.C0689k;
import p041E6.C0900B;
import p112N.AbstractC3104A;
import p112N.C3152z;
import p121O0.C3223k;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.C10101e;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10532h;
import p359p0.C10539o;
import p359p0.C10540p;

/* renamed from: J.c */
/* loaded from: classes3.dex */
public final class C1849c extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6609n;

    /* renamed from: o */
    public final /* synthetic */ long f6610o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1849c(int i8, long j8) {
        super(1);
        this.f6609n = i8;
        this.f6610o = j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6609n) {
            case 0:
                C10101e c10101e = (C10101e) obj;
                float m16555e = C10336f.m16555e(c10101e.f43267m.mo2995c()) / 2.0f;
                C10532h m7168j = AbstractC4002a.m7168j(c10101e, m16555e);
                int i8 = Build.VERSION.SDK_INT;
                long j8 = this.f6610o;
                return c10101e.m16032a(new C0689k(m16555e, m7168j, new C10539o(j8, 5, i8 >= 29 ? C10540p.f44706a.m17056a(j8, 5) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j8), AbstractC10513V.m16886G(5))), 1));
            default:
                ((C3223k) obj).m5610h(AbstractC3104A.f11120c, new C3152z(EnumC1835V.f6566m, this.f6610o, 2, true));
                return C0900B.f3255a;
        }
    }
}
