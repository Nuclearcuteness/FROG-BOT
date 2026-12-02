package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: R4.z */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3982z implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14656m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f14657n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f14658o;

    /* renamed from: p */
    public final /* synthetic */ String f14659p;

    /* renamed from: q */
    public final /* synthetic */ String f14660q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f14661r;

    /* renamed from: s */
    public final /* synthetic */ int f14662s;

    public /* synthetic */ C3982z(int i8, int i9, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, String str, String str2, String str3) {
        this.f14662s = i8;
        this.f14657n = str;
        this.f14659p = str2;
        this.f14661r = interfaceC5040a;
        this.f14660q = str3;
        this.f14658o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14656m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                String str = this.f14660q;
                InterfaceC5042c interfaceC5042c = this.f14658o;
                int i8 = this.f14662s;
                String str2 = this.f14657n;
                String str3 = this.f14659p;
                AbstractC3774F.m6984a(i8, m8587h0, this.f14661r, interfaceC5042c, (C5155q) obj, str2, str3, str);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14662s | 1);
                String str4 = this.f14659p;
                String str5 = this.f14660q;
                InterfaceC5040a interfaceC5040a = this.f14661r;
                AbstractC3780G1.m6996L(this.f14657n, this.f14658o, str4, str5, interfaceC5040a, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3982z(String str, InterfaceC5042c interfaceC5042c, String str2, String str3, InterfaceC5040a interfaceC5040a, int i8) {
        this.f14657n = str;
        this.f14658o = interfaceC5042c;
        this.f14659p = str2;
        this.f14660q = str3;
        this.f14661r = interfaceC5040a;
        this.f14662s = i8;
    }
}
