package p184V4;

import android.support.v4.media.session.C6062z;
import com.anilili.data.model.Media;
import java.util.List;
import java.util.Map;
import p008B.C0253r0;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5927D0;
import p239b5.AbstractC6419w;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p329l5.AbstractC9778V1;
import p342n0.C10257p;

/* renamed from: V4.e1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4973e1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f20020m = 0;

    /* renamed from: n */
    public final /* synthetic */ Object f20021n;

    /* renamed from: o */
    public final /* synthetic */ int f20022o;

    /* renamed from: p */
    public final /* synthetic */ int f20023p;

    /* renamed from: q */
    public final /* synthetic */ Object f20024q;

    /* renamed from: r */
    public final /* synthetic */ Object f20025r;

    /* renamed from: s */
    public final /* synthetic */ Object f20026s;

    /* renamed from: t */
    public final /* synthetic */ Object f20027t;

    /* renamed from: u */
    public final /* synthetic */ Object f20028u;

    /* renamed from: v */
    public final /* synthetic */ Object f20029v;

    public /* synthetic */ C4973e1(Media media, String str, String str2, int i8, int i9, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C10257p c10257p, int i10) {
        this.f20024q = media;
        this.f20025r = str;
        this.f20026s = str2;
        this.f20022o = i8;
        this.f20023p = i9;
        this.f20021n = interfaceC5042c;
        this.f20027t = interfaceC5042c2;
        this.f20028u = interfaceC5042c3;
        this.f20029v = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f20020m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(113246209);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f20028u;
                C10257p c10257p = (C10257p) this.f20029v;
                AbstractC4925I1.m8186f((Media) this.f20024q, (String) this.f20025r, (String) this.f20026s, this.f20022o, this.f20023p, (InterfaceC5042c) this.f20021n, (InterfaceC5042c) this.f20027t, interfaceC5042c, c10257p, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f20022o | 1);
                List list = (List) this.f20024q;
                List list2 = (List) this.f20025r;
                C6062z c6062z = (C6062z) this.f20027t;
                C0253r0 c0253r0 = (C0253r0) this.f20029v;
                AbstractC5927D0.m9817g(list, list2, (Map) this.f20026s, (InterfaceC5042c) this.f20021n, c6062z, (InterfaceC7738q) this.f20028u, c0253r0, (C5155q) obj, m8587h02, this.f20023p);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f20022o | 1);
                String str = (String) this.f20026s;
                C6928a c6928a = (C6928a) this.f20029v;
                AbstractC6419w.m10972e((String) this.f20025r, str, (InterfaceC5042c) this.f20021n, (InterfaceC5040a) this.f20024q, (String) this.f20027t, (String) this.f20028u, c6928a, (C5155q) obj, m8587h03, this.f20023p);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f20022o | 1);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f20029v;
                AbstractC9778V1.m15951m((C9132P2) this.f20024q, (InterfaceC5040a) this.f20026s, (InterfaceC7738q) this.f20021n, (Float) this.f20027t, (Integer) this.f20028u, (String) this.f20025r, interfaceC5040a, (C5155q) obj, m8587h04, this.f20023p);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4973e1(String str, String str2, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, String str3, String str4, C6928a c6928a, int i8, int i9) {
        this.f20025r = str;
        this.f20026s = str2;
        this.f20021n = interfaceC5042c;
        this.f20024q = interfaceC5040a;
        this.f20027t = str3;
        this.f20028u = str4;
        this.f20029v = c6928a;
        this.f20022o = i8;
        this.f20023p = i9;
    }

    public /* synthetic */ C4973e1(List list, List list2, Map map, InterfaceC5042c interfaceC5042c, C6062z c6062z, InterfaceC7738q interfaceC7738q, C0253r0 c0253r0, int i8, int i9) {
        this.f20024q = list;
        this.f20025r = list2;
        this.f20026s = map;
        this.f20021n = interfaceC5042c;
        this.f20027t = c6062z;
        this.f20028u = interfaceC7738q;
        this.f20029v = c0253r0;
        this.f20022o = i8;
        this.f20023p = i9;
    }

    public /* synthetic */ C4973e1(C9132P2 c9132p2, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, Float f8, Integer num, String str, InterfaceC5040a interfaceC5040a2, int i8, int i9) {
        this.f20024q = c9132p2;
        this.f20026s = interfaceC5040a;
        this.f20021n = interfaceC7738q;
        this.f20027t = f8;
        this.f20028u = num;
        this.f20025r = str;
        this.f20029v = interfaceC5040a2;
        this.f20022o = i8;
        this.f20023p = i9;
    }
}
