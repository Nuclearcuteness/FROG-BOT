package p112N;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.C10101e;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10532h;
import p359p0.C10539o;
import p359p0.C10540p;

/* renamed from: N.h */
/* loaded from: classes3.dex */
public final class C3134h extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ long f11231n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f11232o;

    /* renamed from: p */
    public final /* synthetic */ boolean f11233p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3134h(long j8, InterfaceC5040a interfaceC5040a, boolean z8) {
        super(1);
        this.f11231n = j8;
        this.f11232o = interfaceC5040a;
        this.f11233p = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10101e c10101e = (C10101e) obj;
        C10532h m7168j = AbstractC4002a.m7168j(c10101e, C10336f.m16555e(c10101e.f43267m.mo2995c()) / 2.0f);
        int i8 = Build.VERSION.SDK_INT;
        long j8 = this.f11231n;
        return c10101e.m16032a(new C3133g(this.f11232o, this.f11233p, m7168j, new C10539o(j8, 5, i8 >= 29 ? C10540p.f44706a.m17056a(j8, 5) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j8), AbstractC10513V.m16886G(5)))));
    }
}
