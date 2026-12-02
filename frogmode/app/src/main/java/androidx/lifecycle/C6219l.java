package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
import p073I3.C1760f;
import p106M1.AbstractC2997b;

/* renamed from: androidx.lifecycle.l */
/* loaded from: classes3.dex */
public final class C6219l implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ int f24872m = 0;

    /* renamed from: n */
    public final Object f24873n;

    /* renamed from: o */
    public final Object f24874o;

    public C6219l(InterfaceC6229v interfaceC6229v) {
        this.f24873n = interfaceC6229v;
        C6209d c6209d = C6209d.f24861c;
        Class<?> cls = interfaceC6229v.getClass();
        C6205b c6205b = (C6205b) c6209d.f24862a.get(cls);
        this.f24874o = c6205b == null ? c6209d.m10596a(cls, null) : c6205b;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        switch (this.f24872m) {
            case 0:
                if (enumC6222o == EnumC6222o.ON_START) {
                    ((AbstractC2997b) this.f24873n).mo5286e(this);
                    ((C1760f) this.f24874o).m3842d();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((C6205b) this.f24874o).f24856a;
                List list = (List) hashMap.get(enumC6222o);
                InterfaceC6229v interfaceC6229v = (InterfaceC6229v) this.f24873n;
                C6205b.m10593a(list, interfaceC6230w, enumC6222o, interfaceC6229v);
                C6205b.m10593a((List) hashMap.get(EnumC6222o.ON_ANY), interfaceC6230w, enumC6222o, interfaceC6229v);
                break;
        }
    }

    public C6219l(C1760f c1760f, AbstractC2997b abstractC2997b) {
        this.f24873n = abstractC2997b;
        this.f24874o = c1760f;
    }
}
