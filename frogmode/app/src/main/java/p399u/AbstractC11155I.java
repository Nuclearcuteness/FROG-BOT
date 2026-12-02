package p399u;

import java.util.LinkedHashMap;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p244c1.C6454i;
import p244c1.C6457l;
import p295i0.C7723b;
import p407v.AbstractC11330D0;
import p407v.AbstractC11344K0;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11328C0;
import p407v.C11368e0;
import p407v.InterfaceC11325B;

/* renamed from: u.I */
/* loaded from: classes.dex */
public abstract class AbstractC11155I {

    /* renamed from: a */
    public static final C11328C0 f47475a;

    /* renamed from: b */
    public static final C11368e0 f47476b;

    /* renamed from: c */
    public static final C11368e0 f47477c;

    /* renamed from: d */
    public static final C11368e0 f47478d;

    static {
        C11196s c11196s = C11196s.f47609q;
        C11196s c11196s2 = C11196s.f47610r;
        C11328C0 c11328c0 = AbstractC11330D0.f48070a;
        f47475a = new C11328C0(c11196s, c11196s2);
        f47476b = AbstractC11365d.m18586q(0.0f, 400.0f, 5, null);
        Object obj = AbstractC11344K0.f48129a;
        f47477c = AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6454i(AbstractC3489c.m6465j(1, 1)));
        f47478d = AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6457l(AbstractC3487a.m6332g(1, 1)));
    }

    /* renamed from: a */
    public static C11160N m18400a() {
        Object obj = AbstractC11344K0.f48129a;
        return new C11160N(new C11183f0((C11162P) null, (C11179d0) null, new C11147A(C7723b.f31607u, C11196s.f47611s, AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6457l(AbstractC3487a.m6332g(1, 1)))), (C11167V) null, (LinkedHashMap) null, 59));
    }

    /* renamed from: b */
    public static C11160N m18401b(C11326B0 c11326b0, int i8) {
        InterfaceC11325B interfaceC11325B = c11326b0;
        if ((i8 & 1) != 0) {
            interfaceC11325B = AbstractC11365d.m18586q(0.0f, 400.0f, 5, null);
        }
        return new C11160N(new C11183f0(new C11162P(interfaceC11325B), (C11179d0) null, (C11147A) null, (C11167V) null, (LinkedHashMap) null, 62));
    }

    /* renamed from: c */
    public static C11161O m18402c(C11326B0 c11326b0, int i8) {
        InterfaceC11325B interfaceC11325B = c11326b0;
        if ((i8 & 1) != 0) {
            interfaceC11325B = AbstractC11365d.m18586q(0.0f, 400.0f, 5, null);
        }
        return new C11161O(new C11183f0(new C11162P(interfaceC11325B), (C11179d0) null, (C11147A) null, (C11167V) null, (LinkedHashMap) null, 62));
    }

    /* renamed from: d */
    public static C11161O m18403d() {
        Object obj = AbstractC11344K0.f48129a;
        return new C11161O(new C11183f0((C11162P) null, (C11179d0) null, new C11147A(C7723b.f31607u, C11176c.f47541u, AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6457l(AbstractC3487a.m6332g(1, 1)))), (C11167V) null, (LinkedHashMap) null, 59));
    }
}
