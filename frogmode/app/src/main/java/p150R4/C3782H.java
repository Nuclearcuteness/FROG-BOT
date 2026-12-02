package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p446z4.EnumC12436d;

/* renamed from: R4.H */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3782H implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13683m;

    /* renamed from: n */
    public final /* synthetic */ int f13684n;

    /* renamed from: o */
    public final /* synthetic */ String f13685o;

    /* renamed from: p */
    public final /* synthetic */ String f13686p;

    /* renamed from: q */
    public final /* synthetic */ EnumC12436d f13687q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f13688r;

    /* renamed from: s */
    public final /* synthetic */ String f13689s;

    /* renamed from: t */
    public final /* synthetic */ int f13690t;

    public /* synthetic */ C3782H(int i8, String str, String str2, EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, String str3, int i9, int i10) {
        this.f13683m = i10;
        this.f13684n = i8;
        this.f13685o = str;
        this.f13686p = str2;
        this.f13687q = enumC12436d;
        this.f13688r = interfaceC5040a;
        this.f13689s = str3;
        this.f13690t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f13683m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f13690t | 1);
                EnumC12436d enumC12436d = this.f13687q;
                InterfaceC5040a interfaceC5040a = this.f13688r;
                String str = this.f13689s;
                AbstractC3780G1.m7017d(this.f13684n, this.f13685o, this.f13686p, enumC12436d, interfaceC5040a, str, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f13690t | 1);
                EnumC12436d enumC12436d2 = this.f13687q;
                InterfaceC5040a interfaceC5040a2 = this.f13688r;
                String str2 = this.f13689s;
                AbstractC3780G1.m7021f(this.f13684n, this.f13685o, this.f13686p, enumC12436d2, interfaceC5040a2, str2, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
