package p437y4;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6491A;

/* renamed from: y4.A */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12115A implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f51121m = 0;

    /* renamed from: n */
    public final /* synthetic */ int f51122n;

    /* renamed from: o */
    public final /* synthetic */ double f51123o;

    /* renamed from: p */
    public final /* synthetic */ Object f51124p;

    public /* synthetic */ C12115A(int i8, double d8, String str) {
        this.f51122n = i8;
        this.f51123o = d8;
        this.f51124p = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f51121m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "provider");
                String str2 = (String) this.f51124p;
                long m19389O = C12221l1.m19389O(str2, str);
                C3057n0 c3057n0 = C3057n0.f11008a;
                boolean equals = str.equals(str2);
                StringBuilder m8452w = AbstractC5147m.m8452w("Source resolve attempt provider=", str, " id=");
                m8452w.append(this.f51122n);
                m8452w.append(" episode=");
                m8452w.append(this.f51123o);
                m8452w.append(" timeoutMs=");
                m8452w.append(m19389O);
                m8452w.append(" interactiveChallenge=");
                m8452w.append(equals);
                c3057n0.m5415e(m8452w.toString());
                break;
            default:
                C12117A1 c12117a1 = (C12117A1) obj;
                AbstractC5444k.m9028h(c12117a1, "candidate");
                C6491A c6491a = ((C12221l1) this.f51124p).f51600m;
                String str3 = c12117a1.f51131a;
                EnumC12162P1 enumC12162P1 = EnumC12162P1.f51305o;
                int i8 = this.f51122n;
                double d8 = this.f51123o;
                long m11261P = C6491A.m11261P(c6491a, str3, i8, d8, enumC12162P1, null, c12117a1.f51133c, null, null, 208);
                C3057n0 c3057n02 = C3057n0.f11008a;
                StringBuilder m519t = AbstractC0203L.m519t("Source resolve empty provider=", str3, " variant=", c12117a1.f51133c.getRoute(), " id=");
                m519t.append(i8);
                m519t.append(" episode=");
                m519t.append(d8);
                m519t.append(" cooldownMs=");
                m519t.append(m11261P);
                c3057n02.m5415e(m519t.toString());
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C12115A(C12221l1 c12221l1, int i8, double d8) {
        this.f51124p = c12221l1;
        this.f51122n = i8;
        this.f51123o = d8;
    }
}
