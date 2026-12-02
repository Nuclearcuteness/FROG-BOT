package p329l5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p041E6.C0900B;
import p044F0.C1001N;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p320k5.C9132P2;

/* renamed from: l5.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9987s implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42746m = 0;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f42747n;

    /* renamed from: o */
    public final /* synthetic */ String f42748o;

    /* renamed from: p */
    public final /* synthetic */ String f42749p;

    /* renamed from: q */
    public final /* synthetic */ int f42750q;

    /* renamed from: r */
    public final /* synthetic */ int f42751r;

    /* renamed from: s */
    public final /* synthetic */ Object f42752s;

    /* renamed from: t */
    public final /* synthetic */ Object f42753t;

    /* renamed from: u */
    public final /* synthetic */ Object f42754u;

    /* renamed from: v */
    public final /* synthetic */ Object f42755v;

    /* renamed from: w */
    public final /* synthetic */ Object f42756w;

    public /* synthetic */ C9987s(C9132P2 c9132p2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i8, int i9, int i10) {
        this.f42747n = c9132p2;
        this.f42748o = str;
        this.f42749p = str2;
        this.f42752s = str3;
        this.f42753t = str4;
        this.f42754u = str5;
        this.f42755v = str6;
        this.f42756w = str7;
        this.f42750q = i8;
        this.f42751r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f42746m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                C9132P2 c9132p2 = this.f42747n;
                int i8 = this.f42750q;
                int i9 = this.f42751r;
                AbstractC6689e.m11964h(c9132p2, this.f42748o, this.f42749p, (String) this.f42752s, (String) this.f42753t, (String) this.f42754u, (String) this.f42755v, (String) this.f42756w, i8, i9, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f42750q | 1);
                C9132P2 c9132p22 = this.f42747n;
                List list = (List) this.f42752s;
                C1001N c1001n = (C1001N) this.f42756w;
                AbstractC6689e.m11935D(c9132p22, this.f42748o, list, this.f42749p, (Boolean) this.f42753t, (InterfaceC5040a) this.f42754u, (InterfaceC5040a) this.f42755v, c1001n, (C5155q) obj, m8587h02, this.f42751r);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9987s(C9132P2 c9132p2, String str, List list, String str2, Boolean bool, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C1001N c1001n, int i8, int i9) {
        this.f42747n = c9132p2;
        this.f42748o = str;
        this.f42752s = list;
        this.f42749p = str2;
        this.f42753t = bool;
        this.f42754u = interfaceC5040a;
        this.f42755v = interfaceC5040a2;
        this.f42756w = c1001n;
        this.f42750q = i8;
        this.f42751r = i9;
    }
}
