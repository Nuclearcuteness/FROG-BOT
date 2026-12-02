package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p239b5.AbstractC6426z0;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC7998V2;
import p329l5.AbstractC9778V1;
import p408v0.C11420J;

/* renamed from: S4.A */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4055A implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14835m = 2;

    /* renamed from: n */
    public final /* synthetic */ String f14836n;

    /* renamed from: o */
    public final /* synthetic */ Object f14837o;

    /* renamed from: p */
    public final /* synthetic */ int f14838p;

    /* renamed from: q */
    public final /* synthetic */ boolean f14839q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f14840r;

    /* renamed from: s */
    public final /* synthetic */ Object f14841s;

    public /* synthetic */ C4055A(String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, Integer num, boolean z8, int i8) {
        this.f14836n = str;
        this.f14840r = interfaceC5040a;
        this.f14837o = interfaceC7738q;
        this.f14841s = num;
        this.f14839q = z8;
        this.f14838p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14835m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f14839q;
                AbstractC4167m0.m7362s(this.f14836n, (String) this.f14837o, this.f14840r, (Integer) this.f14841s, z8, (C5155q) obj, m8587h0, this.f14838p);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                InterfaceC5040a interfaceC5040a = this.f14840r;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f14841s;
                AbstractC6426z0.m10980f(this.f14836n, (String) this.f14837o, this.f14838p, this.f14839q, interfaceC5040a, interfaceC7738q, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14838p | 1);
                Integer num = (Integer) this.f14841s;
                boolean z9 = this.f14839q;
                AbstractC7979T1.m13637q(this.f14836n, this.f14840r, (InterfaceC7738q) this.f14837o, num, z9, (C5155q) obj, m8587h03);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f14838p | 1);
                String str = this.f14836n;
                InterfaceC5040a interfaceC5040a2 = this.f14840r;
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) this.f14841s;
                AbstractC7998V2.m13688j(str, (C11420J) this.f14837o, this.f14839q, interfaceC5040a2, interfaceC7738q2, (C5155q) obj, m8587h04);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(this.f14838p | 1);
                C6928a c6928a = (C6928a) this.f14841s;
                AbstractC9778V1.m15957s(this.f14836n, this.f14839q, this.f14840r, (InterfaceC7738q) this.f14837o, c6928a, (C5155q) obj, m8587h05);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4055A(String str, String str2, int i8, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i9) {
        this.f14836n = str;
        this.f14837o = str2;
        this.f14838p = i8;
        this.f14839q = z8;
        this.f14840r = interfaceC5040a;
        this.f14841s = interfaceC7738q;
    }

    public /* synthetic */ C4055A(String str, String str2, InterfaceC5040a interfaceC5040a, Integer num, boolean z8, int i8, int i9) {
        this.f14836n = str;
        this.f14837o = str2;
        this.f14840r = interfaceC5040a;
        this.f14841s = num;
        this.f14839q = z8;
        this.f14838p = i9;
    }

    public /* synthetic */ C4055A(String str, C11420J c11420j, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8) {
        this.f14836n = str;
        this.f14837o = c11420j;
        this.f14839q = z8;
        this.f14840r = interfaceC5040a;
        this.f14841s = interfaceC7738q;
        this.f14838p = i8;
    }

    public /* synthetic */ C4055A(String str, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C6928a c6928a, int i8) {
        this.f14836n = str;
        this.f14839q = z8;
        this.f14840r = interfaceC5040a;
        this.f14837o = interfaceC7738q;
        this.f14841s = c6928a;
        this.f14838p = i8;
    }
}
