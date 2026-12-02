package p150R4;

import java.util.List;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p167T4.AbstractC4537L;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5988i;
import p247c4.AbstractC6513v;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p408v0.C11428g;

/* renamed from: R4.r0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3943r0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14438m = 4;

    /* renamed from: n */
    public final /* synthetic */ Object f14439n;

    /* renamed from: o */
    public final /* synthetic */ Object f14440o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0906e f14441p;

    /* renamed from: q */
    public final /* synthetic */ Object f14442q;

    /* renamed from: r */
    public final /* synthetic */ boolean f14443r;

    /* renamed from: s */
    public final /* synthetic */ int f14444s;

    /* renamed from: t */
    public final /* synthetic */ int f14445t;

    /* renamed from: u */
    public final /* synthetic */ Object f14446u;

    public /* synthetic */ C3943r0(String str, String str2, boolean z8, InterfaceC7738q interfaceC7738q, C6928a c6928a, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        this.f14446u = str;
        this.f14439n = str2;
        this.f14443r = z8;
        this.f14440o = interfaceC7738q;
        this.f14441p = c6928a;
        this.f14442q = interfaceC5040a;
        this.f14444s = i8;
        this.f14445t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14438m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14444s | 1);
                String str = (String) this.f14446u;
                Object obj3 = this.f14440o;
                boolean z8 = this.f14443r;
                AbstractC3771E0.m6980c(str, (List) this.f14439n, obj3, (InterfaceC5042c) this.f14441p, (InterfaceC5042c) this.f14442q, z8, (C5155q) obj, m8587h0, this.f14445t);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14444s | 1);
                boolean z9 = this.f14443r;
                AbstractC4537L.m7590h((List) this.f14439n, this.f14440o, (InterfaceC5042c) this.f14441p, (InterfaceC5042c) this.f14442q, (C7735n) this.f14446u, z9, (C5155q) obj, m8587h02, this.f14445t);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14444s | 1);
                String str2 = (String) this.f14446u;
                AbstractC4925I1.m8185e((List) this.f14439n, (InterfaceC5042c) this.f14441p, (InterfaceC5042c) this.f14442q, this.f14443r, (InterfaceC5040a) this.f14440o, str2, (C5155q) obj, m8587h03, this.f14445t);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f14444s | 1);
                C11428g c11428g = (C11428g) this.f14439n;
                String str3 = (String) this.f14446u;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f14442q;
                AbstractC5988i.m9857a(c11428g, str3, (String) this.f14440o, (InterfaceC5040a) this.f14441p, this.f14443r, interfaceC7738q, (C5155q) obj, m8587h04, this.f14445t);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(this.f14444s | 1);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f14442q;
                AbstractC6513v.m11418m((String) this.f14446u, (String) this.f14439n, this.f14443r, (InterfaceC7738q) this.f14440o, (C6928a) this.f14441p, interfaceC5040a, (C5155q) obj, m8587h05, this.f14445t);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3943r0(String str, List list, Object obj, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, int i8, int i9) {
        this.f14446u = str;
        this.f14439n = list;
        this.f14440o = obj;
        this.f14441p = interfaceC5042c;
        this.f14442q = interfaceC5042c2;
        this.f14443r = z8;
        this.f14444s = i8;
        this.f14445t = i9;
    }

    public /* synthetic */ C3943r0(List list, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, InterfaceC5040a interfaceC5040a, String str, int i8, int i9) {
        this.f14439n = list;
        this.f14441p = interfaceC5042c;
        this.f14442q = interfaceC5042c2;
        this.f14443r = z8;
        this.f14440o = interfaceC5040a;
        this.f14446u = str;
        this.f14444s = i8;
        this.f14445t = i9;
    }

    public /* synthetic */ C3943r0(List list, Object obj, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C7735n c7735n, boolean z8, int i8, int i9) {
        this.f14439n = list;
        this.f14440o = obj;
        this.f14441p = interfaceC5042c;
        this.f14442q = interfaceC5042c2;
        this.f14446u = c7735n;
        this.f14443r = z8;
        this.f14444s = i8;
        this.f14445t = i9;
    }

    public /* synthetic */ C3943r0(C11428g c11428g, String str, String str2, InterfaceC5040a interfaceC5040a, boolean z8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14439n = c11428g;
        this.f14446u = str;
        this.f14440o = str2;
        this.f14441p = interfaceC5040a;
        this.f14443r = z8;
        this.f14442q = interfaceC7738q;
        this.f14444s = i8;
        this.f14445t = i9;
    }
}
