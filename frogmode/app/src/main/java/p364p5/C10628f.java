package p364p5;

import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;

/* renamed from: p5.f */
/* loaded from: classes3.dex */
public final class C10628f implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10628f f45326a = new C10628f();

    /* renamed from: b */
    public static final C10354c f45327b = C10354c.m16581a("requestTimeMs");

    /* renamed from: c */
    public static final C10354c f45328c = C10354c.m16581a("requestUptimeMs");

    /* renamed from: d */
    public static final C10354c f45329d = C10354c.m16581a("clientInfo");

    /* renamed from: e */
    public static final C10354c f45330e = C10354c.m16581a("logSource");

    /* renamed from: f */
    public static final C10354c f45331f = C10354c.m16581a("logSourceName");

    /* renamed from: g */
    public static final C10354c f45332g = C10354c.m16581a("logEvent");

    /* renamed from: h */
    public static final C10354c f45333h = C10354c.m16581a("qosTier");

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        C10634l c10634l = (C10634l) ((AbstractC10641s) obj);
        interfaceC10356e.mo16582a(f45327b, c10634l.f45358a);
        interfaceC10356e.mo16582a(f45328c, c10634l.f45359b);
        interfaceC10356e.mo16583d(f45329d, c10634l.f45360c);
        interfaceC10356e.mo16583d(f45330e, c10634l.f45361d);
        interfaceC10356e.mo16583d(f45331f, c10634l.f45362e);
        interfaceC10356e.mo16583d(f45332g, c10634l.f45363f);
        interfaceC10356e.mo16583d(f45333h, EnumC10645w.f45373m);
    }
}
