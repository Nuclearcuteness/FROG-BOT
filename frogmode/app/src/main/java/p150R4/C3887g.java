package p150R4;

import com.anilili.data.model.Media;
import java.util.Map;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p248c5.AbstractC6526I;
import p248c5.C6542g;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p415w.C11633D0;

/* renamed from: R4.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3887g implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14173m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f14174n;

    /* renamed from: o */
    public final /* synthetic */ Object f14175o;

    /* renamed from: p */
    public final /* synthetic */ boolean f14176p;

    /* renamed from: q */
    public final /* synthetic */ int f14177q;

    /* renamed from: r */
    public final /* synthetic */ int f14178r;

    /* renamed from: s */
    public final /* synthetic */ Object f14179s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC0906e f14180t;

    /* renamed from: u */
    public final /* synthetic */ Object f14181u;

    /* renamed from: v */
    public final /* synthetic */ Object f14182v;

    public /* synthetic */ C3887g(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, C6928a c6928a, C6928a c6928a2, C11633D0 c11633d0, C6928a c6928a3, int i8, int i9) {
        this.f14174n = interfaceC5040a;
        this.f14175o = interfaceC7738q;
        this.f14176p = z8;
        this.f14179s = c6928a;
        this.f14180t = c6928a2;
        this.f14181u = c11633d0;
        this.f14182v = c6928a3;
        this.f14177q = i8;
        this.f14178r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14173m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14177q | 1);
                Integer num = (Integer) this.f14182v;
                AbstractC3902j.m7090b((Media) this.f14179s, this.f14174n, (InterfaceC7738q) this.f14175o, this.f14176p, (String) this.f14181u, (InterfaceC5040a) this.f14180t, num, (C5155q) obj, m8587h0, this.f14178r);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14177q | 1);
                C6928a c6928a = (C6928a) this.f14182v;
                AbstractC4582z.m7608g(this.f14174n, (InterfaceC7738q) this.f14175o, this.f14176p, (C6928a) this.f14179s, (C6928a) this.f14180t, (C11633D0) this.f14181u, c6928a, (C5155q) obj, m8587h02, this.f14178r);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14177q | 1);
                Map map = (Map) this.f14182v;
                AbstractC6526I.m11464i((C6542g) this.f14179s, this.f14174n, (InterfaceC5042c) this.f14175o, (InterfaceC5042c) this.f14181u, (InterfaceC5040a) this.f14180t, this.f14176p, map, (C5155q) obj, m8587h03, this.f14178r);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3887g(C6542g c6542g, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a2, boolean z8, Map map, int i8, int i9) {
        this.f14179s = c6542g;
        this.f14174n = interfaceC5040a;
        this.f14175o = interfaceC5042c;
        this.f14181u = interfaceC5042c2;
        this.f14180t = interfaceC5040a2;
        this.f14176p = z8;
        this.f14182v = map;
        this.f14177q = i8;
        this.f14178r = i9;
    }

    public /* synthetic */ C3887g(Media media, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, String str, InterfaceC5040a interfaceC5040a2, Integer num, int i8, int i9) {
        this.f14179s = media;
        this.f14174n = interfaceC5040a;
        this.f14175o = interfaceC7738q;
        this.f14176p = z8;
        this.f14181u = str;
        this.f14180t = interfaceC5040a2;
        this.f14182v = num;
        this.f14177q = i8;
        this.f14178r = i9;
    }
}
