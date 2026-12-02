package p239b5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5927D0;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7998V2;
import p408v0.C11428g;

/* renamed from: b5.M */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6362M implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f25708m;

    /* renamed from: n */
    public final /* synthetic */ String f25709n;

    /* renamed from: o */
    public final /* synthetic */ Object f25710o;

    /* renamed from: p */
    public final /* synthetic */ boolean f25711p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f25712q;

    /* renamed from: r */
    public final /* synthetic */ Object f25713r;

    /* renamed from: s */
    public final /* synthetic */ int f25714s;

    /* renamed from: t */
    public final /* synthetic */ int f25715t;

    public /* synthetic */ C6362M(String str, Object obj, InterfaceC5040a interfaceC5040a, Object obj2, boolean z8, int i8, int i9, int i10) {
        this.f25708m = i10;
        this.f25709n = str;
        this.f25710o = obj;
        this.f25712q = interfaceC5040a;
        this.f25713r = obj2;
        this.f25711p = z8;
        this.f25714s = i8;
        this.f25715t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f25708m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f25714s | 1);
                AbstractC6426z0.m10976b(m8587h0, this.f25715t, this.f25712q, (C5155q) obj, (InterfaceC7738q) this.f25713r, this.f25709n, (C11428g) this.f25710o, this.f25711p);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f25714s | 1);
                String str = this.f25709n;
                C11428g c11428g = (C11428g) this.f25710o;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f25713r;
                int i8 = this.f25715t;
                AbstractC7998V2.m13687i(m8587h02, i8, this.f25712q, (C5155q) obj, interfaceC7738q, str, c11428g, this.f25711p);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f25714s | 1);
                String str2 = this.f25709n;
                String str3 = (String) this.f25710o;
                C6928a c6928a = (C6928a) this.f25713r;
                boolean z8 = this.f25711p;
                AbstractC5927D0.m9796C(str2, str3, this.f25712q, c6928a, z8, (C5155q) obj, m8587h03, this.f25715t);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C6362M(String str, C11428g c11428g, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f25708m = 1;
        this.f25709n = str;
        this.f25710o = c11428g;
        this.f25711p = z8;
        this.f25712q = interfaceC5040a;
        this.f25713r = interfaceC7738q;
        this.f25714s = i8;
        this.f25715t = i9;
    }
}
