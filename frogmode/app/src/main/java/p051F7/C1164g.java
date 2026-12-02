package p051F7;

import java.util.ArrayList;
import p042E7.C0932e;
import p042E7.C0933f;
import p042E7.C0937j;
import p068H7.C1497g;
import p195W6.AbstractC5444k;
import p449z7.C12476J;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;

/* renamed from: F7.g */
/* loaded from: classes.dex */
public final class C1164g {

    /* renamed from: a */
    public final C0937j f3967a;

    /* renamed from: b */
    public final ArrayList f3968b;

    /* renamed from: c */
    public final int f3969c;

    /* renamed from: d */
    public final C0932e f3970d;

    /* renamed from: e */
    public final C1497g f3971e;

    /* renamed from: f */
    public final int f3972f;

    /* renamed from: g */
    public final int f3973g;

    /* renamed from: h */
    public final int f3974h;

    /* renamed from: i */
    public int f3975i;

    public C1164g(C0937j c0937j, ArrayList arrayList, int i8, C0932e c0932e, C1497g c1497g, int i9, int i10, int i11) {
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(c1497g, "request");
        this.f3967a = c0937j;
        this.f3968b = arrayList;
        this.f3969c = i8;
        this.f3970d = c0932e;
        this.f3971e = c1497g;
        this.f3972f = i9;
        this.f3973g = i10;
        this.f3974h = i11;
    }

    /* renamed from: a */
    public static C1164g m2380a(C1164g c1164g, int i8, C0932e c0932e, C1497g c1497g, int i9) {
        if ((i9 & 1) != 0) {
            i8 = c1164g.f3969c;
        }
        int i10 = i8;
        if ((i9 & 2) != 0) {
            c0932e = c1164g.f3970d;
        }
        C0932e c0932e2 = c0932e;
        if ((i9 & 4) != 0) {
            c1497g = c1164g.f3971e;
        }
        C1497g c1497g2 = c1497g;
        AbstractC5444k.m9028h(c1497g2, "request");
        return new C1164g(c1164g.f3967a, c1164g.f3968b, i10, c0932e2, c1497g2, c1164g.f3972f, c1164g.f3973g, c1164g.f3974h);
    }

    /* renamed from: b */
    public final C12476J m2381b(C1497g c1497g) {
        AbstractC5444k.m9028h(c1497g, "request");
        ArrayList arrayList = this.f3968b;
        int size = arrayList.size();
        int i8 = this.f3969c;
        if (i8 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f3975i++;
        C0932e c0932e = this.f3970d;
        if (c0932e != null) {
            if (!((C0933f) c0932e.f3312d).m2002b((C12505z) c1497g.f5254b)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i8 - 1) + " must retain the same host and port").toString());
            }
            if (this.f3975i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i8 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i9 = i8 + 1;
        C1164g m2380a = m2380a(this, i9, null, c1497g, 58);
        InterfaceC12467A interfaceC12467A = (InterfaceC12467A) arrayList.get(i8);
        C12476J mo1178a = interfaceC12467A.mo1178a(m2380a);
        if (mo1178a == null) {
            throw new NullPointerException("interceptor " + interfaceC12467A + " returned null");
        }
        if (c0932e != null && i9 < arrayList.size() && m2380a.f3975i != 1) {
            throw new IllegalStateException(("network interceptor " + interfaceC12467A + " must call proceed() exactly once").toString());
        }
        if (mo1178a.f52606s != null) {
            return mo1178a;
        }
        throw new IllegalStateException(("interceptor " + interfaceC12467A + " returned a response with no body").toString());
    }
}
