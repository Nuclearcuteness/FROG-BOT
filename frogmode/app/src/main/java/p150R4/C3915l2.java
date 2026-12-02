package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;

/* renamed from: R4.l2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3915l2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14308m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f14309n;

    /* renamed from: o */
    public final /* synthetic */ String f14310o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f14311p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f14312q;

    /* renamed from: r */
    public final /* synthetic */ int f14313r;

    public /* synthetic */ C3915l2(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8) {
        this.f14309n = str;
        this.f14310o = str2;
        this.f14311p = interfaceC5040a;
        this.f14312q = interfaceC7738q;
        this.f14313r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14308m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14313r | 1);
                String str = this.f14310o;
                InterfaceC5040a interfaceC5040a = this.f14311p;
                InterfaceC7738q interfaceC7738q = this.f14312q;
                AbstractC3780G1.m6995K(this.f14309n, str, interfaceC5040a, interfaceC7738q, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                String str2 = this.f14309n;
                String str3 = this.f14310o;
                InterfaceC7738q interfaceC7738q2 = this.f14312q;
                int i8 = this.f14313r;
                AbstractC7937O3.m13552b(str2, str3, this.f14311p, interfaceC7738q2, (C5155q) obj, m8587h02, i8);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3915l2(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14309n = str;
        this.f14310o = str2;
        this.f14311p = interfaceC5040a;
        this.f14312q = interfaceC7738q;
        this.f14313r = i9;
    }
}
