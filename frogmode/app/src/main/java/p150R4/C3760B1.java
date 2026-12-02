package p150R4;

import p041E6.C0900B;
import p125O4.C3419n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;
import p408v0.C11428g;

/* renamed from: R4.B1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3760B1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13586m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f13587n;

    /* renamed from: o */
    public final /* synthetic */ float f13588o;

    /* renamed from: p */
    public final /* synthetic */ int f13589p;

    /* renamed from: q */
    public final /* synthetic */ Object f13590q;

    /* renamed from: r */
    public final /* synthetic */ Object f13591r;

    /* renamed from: s */
    public final /* synthetic */ Object f13592s;

    public /* synthetic */ C3760B1(C3419n0 c3419n0, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, float f8, int i8) {
        this.f13590q = c3419n0;
        this.f13587n = z8;
        this.f13591r = interfaceC5042c;
        this.f13592s = interfaceC7738q;
        this.f13588o = f8;
        this.f13589p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f13586m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f13589p | 1);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f13591r;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f13592s;
                float f8 = this.f13588o;
                AbstractC3780G1.m7042v((C3419n0) this.f13590q, this.f13587n, interfaceC5042c, interfaceC7738q, f8, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC7937O3.m13553c((C11428g) this.f13590q, (String) this.f13591r, (InterfaceC5040a) this.f13592s, this.f13587n, this.f13588o, (C5155q) obj, AbstractC5157r.m8587h0(this.f13589p | 1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3760B1(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, boolean z8, float f8, int i8) {
        this.f13590q = c11428g;
        this.f13591r = str;
        this.f13592s = interfaceC5040a;
        this.f13587n = z8;
        this.f13588o = f8;
        this.f13589p = i8;
    }
}
