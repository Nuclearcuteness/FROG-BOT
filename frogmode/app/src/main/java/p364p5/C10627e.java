package p364p5;

import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;

/* renamed from: p5.e */
/* loaded from: classes3.dex */
public final class C10627e implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10627e f45318a = new C10627e();

    /* renamed from: b */
    public static final C10354c f45319b = C10354c.m16581a("eventTimeMs");

    /* renamed from: c */
    public static final C10354c f45320c = C10354c.m16581a("eventCode");

    /* renamed from: d */
    public static final C10354c f45321d = C10354c.m16581a("eventUptimeMs");

    /* renamed from: e */
    public static final C10354c f45322e = C10354c.m16581a("sourceExtension");

    /* renamed from: f */
    public static final C10354c f45323f = C10354c.m16581a("sourceExtensionJsonProto3");

    /* renamed from: g */
    public static final C10354c f45324g = C10354c.m16581a("timezoneOffsetSeconds");

    /* renamed from: h */
    public static final C10354c f45325h = C10354c.m16581a("networkConnectionInfo");

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        C10633k c10633k = (C10633k) ((AbstractC10640r) obj);
        interfaceC10356e.mo16582a(f45319b, c10633k.f45351a);
        interfaceC10356e.mo16583d(f45320c, c10633k.f45352b);
        interfaceC10356e.mo16582a(f45321d, c10633k.f45353c);
        interfaceC10356e.mo16583d(f45322e, c10633k.f45354d);
        interfaceC10356e.mo16583d(f45323f, c10633k.f45355e);
        interfaceC10356e.mo16582a(f45324g, c10633k.f45356f);
        interfaceC10356e.mo16583d(f45325h, c10633k.f45357g);
    }
}
