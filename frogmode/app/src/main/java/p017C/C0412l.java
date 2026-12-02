package p017C;

import java.util.ArrayList;
import p035E.AbstractC0653J;
import p035E.C0698o0;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p261e0.C6928a;

/* renamed from: C.l */
/* loaded from: classes.dex */
public final class C0412l extends AbstractC0653J implements InterfaceC0425y {

    /* renamed from: b */
    public final C0698o0 f1411b = new C0698o0();

    /* renamed from: c */
    public ArrayList f1412c;

    public C0412l(InterfaceC5042c interfaceC5042c) {
        interfaceC5042c.mo350c(this);
    }

    @Override // p017C.InterfaceC0425y
    /* renamed from: a */
    public final void mo986a(Object obj, String str, InterfaceC5045f interfaceC5045f) {
        this.f1411b.m1559a(1, new C0408h(obj != null ? new C0409i(0, obj) : null, new C0410j(str, 0), new C6928a(new C0411k(0, interfaceC5045f), true, -1010194746)));
    }

    @Override // p017C.InterfaceC0425y
    /* renamed from: b */
    public final void mo987b(Object obj, C6928a c6928a) {
        ArrayList arrayList = this.f1412c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f1412c = arrayList;
        }
        arrayList.add(Integer.valueOf(this.f1411b.f2457n));
        mo986a(obj, null, c6928a);
    }

    @Override // p017C.InterfaceC0425y
    /* renamed from: c */
    public final void mo988c(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C6928a c6928a) {
        this.f1411b.m1559a(i8, new C0408h(interfaceC5042c, interfaceC5042c2, c6928a));
    }

    @Override // p035E.AbstractC0653J
    /* renamed from: m */
    public final C0698o0 mo989m() {
        return this.f1411b;
    }
}
