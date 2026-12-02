package p109M4;

import p041E6.C0900B;
import p167T4.AbstractC4537L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p295i0.C7735n;

/* renamed from: M4.H */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3012H implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f10850m = 1;

    /* renamed from: n */
    public final /* synthetic */ String f10851n;

    /* renamed from: o */
    public final /* synthetic */ String f10852o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f10853p;

    /* renamed from: q */
    public final /* synthetic */ String f10854q;

    /* renamed from: r */
    public final /* synthetic */ String f10855r;

    /* renamed from: s */
    public final /* synthetic */ boolean f10856s;

    /* renamed from: t */
    public final /* synthetic */ boolean f10857t;

    /* renamed from: u */
    public final /* synthetic */ int f10858u;

    /* renamed from: v */
    public final /* synthetic */ int f10859v;

    /* renamed from: w */
    public final /* synthetic */ Object f10860w;

    /* renamed from: x */
    public final /* synthetic */ Object f10861x;

    public /* synthetic */ C3012H(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C7735n c7735n, String str3, String str4, boolean z8, boolean z9, int i8, int i9) {
        this.f10851n = str;
        this.f10852o = str2;
        this.f10853p = interfaceC5040a;
        this.f10860w = interfaceC5040a2;
        this.f10861x = c7735n;
        this.f10854q = str3;
        this.f10855r = str4;
        this.f10856s = z8;
        this.f10857t = z9;
        this.f10858u = i8;
        this.f10859v = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f10850m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f10858u | 1);
                String str = this.f10851n;
                String str2 = this.f10852o;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f10861x;
                AbstractC5852a.m9665d(str, str2, this.f10854q, this.f10856s, this.f10855r, this.f10857t, (String) this.f10860w, this.f10853p, interfaceC5042c, (C5155q) obj, m8587h0, this.f10859v);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f10858u | 1);
                String str3 = this.f10851n;
                boolean z8 = this.f10857t;
                AbstractC4537L.m7589g(str3, this.f10852o, this.f10853p, (InterfaceC5040a) this.f10860w, (C7735n) this.f10861x, this.f10854q, this.f10855r, this.f10856s, z8, (C5155q) obj, m8587h02, this.f10859v);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3012H(String str, String str2, String str3, boolean z8, String str4, boolean z9, String str5, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, int i8, int i9) {
        this.f10851n = str;
        this.f10852o = str2;
        this.f10854q = str3;
        this.f10856s = z8;
        this.f10855r = str4;
        this.f10857t = z9;
        this.f10860w = str5;
        this.f10853p = interfaceC5040a;
        this.f10861x = interfaceC5042c;
        this.f10858u = i8;
        this.f10859v = i9;
    }
}
