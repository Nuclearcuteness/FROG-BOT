package p273f5;

import java.util.List;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;
import p300i5.AbstractC7937O3;

/* renamed from: f5.N */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7217N implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29317m;

    /* renamed from: n */
    public final /* synthetic */ boolean f29318n;

    /* renamed from: o */
    public final /* synthetic */ Object f29319o;

    /* renamed from: p */
    public final /* synthetic */ Object f29320p;

    /* renamed from: q */
    public final /* synthetic */ boolean f29321q;

    /* renamed from: r */
    public final /* synthetic */ Object f29322r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f29323s;

    /* renamed from: t */
    public final /* synthetic */ Object f29324t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC0906e f29325u;

    public /* synthetic */ C7217N(String str, String str2, String str3, String str4, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, boolean z8, boolean z9, int i8) {
        this.f29317m = 2;
        this.f29319o = str;
        this.f29320p = str2;
        this.f29322r = str3;
        this.f29324t = str4;
        this.f29323s = interfaceC5040a;
        this.f29325u = interfaceC5040a2;
        this.f29318n = z8;
        this.f29321q = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f29317m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(102236545);
                C6928a c6928a = (C6928a) this.f29325u;
                AbstractC7277l1.m12541D(this.f29318n, (List) this.f29319o, (C7301t1) this.f29320p, this.f29321q, (InterfaceC5042c) this.f29322r, this.f29323s, (C6928a) this.f29324t, c6928a, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(102236545);
                C6928a c6928a2 = (C6928a) this.f29325u;
                AbstractC7277l1.m12541D(this.f29318n, (List) this.f29319o, (C7301t1) this.f29320p, this.f29321q, (InterfaceC5042c) this.f29322r, this.f29323s, (C6928a) this.f29324t, c6928a2, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(3463);
                String str = (String) this.f29319o;
                String str2 = (String) this.f29322r;
                String str3 = (String) this.f29324t;
                boolean z8 = this.f29318n;
                boolean z9 = this.f29321q;
                AbstractC7937O3.m13554d(str, (String) this.f29320p, str2, str3, this.f29323s, (InterfaceC5040a) this.f29325u, z8, z9, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7217N(boolean z8, List list, C7301t1 c7301t1, boolean z9, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C6928a c6928a, C6928a c6928a2, int i8, int i9) {
        this.f29317m = i9;
        this.f29318n = z8;
        this.f29319o = list;
        this.f29320p = c7301t1;
        this.f29321q = z9;
        this.f29322r = interfaceC5042c;
        this.f29323s = interfaceC5040a;
        this.f29324t = c6928a;
        this.f29325u = c6928a2;
    }
}
