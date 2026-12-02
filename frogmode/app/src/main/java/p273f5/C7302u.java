package p273f5;

import java.util.ArrayList;
import p017C.InterfaceC0425y;
import p091K4.C2377c;
import p133P4.C3510a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p248c5.C6554s;
import p261e0.C6928a;

/* renamed from: f5.u */
/* loaded from: classes3.dex */
public final class C7302u implements InterfaceC0425y {

    /* renamed from: a */
    public final ArrayList f29990a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f29991b = new ArrayList();

    @Override // p017C.InterfaceC0425y
    /* renamed from: a */
    public final void mo986a(Object obj, String str, InterfaceC5045f interfaceC5045f) {
        AbstractC5444k.m9028h(interfaceC5045f, "content");
        this.f29990a.add(obj);
        this.f29991b.add(new C3510a(obj, str, interfaceC5045f));
    }

    @Override // p017C.InterfaceC0425y
    /* renamed from: b */
    public final void mo987b(Object obj, C6928a c6928a) {
        this.f29990a.add(obj);
        this.f29991b.add(new C6554s(obj, 5, c6928a));
    }

    @Override // p017C.InterfaceC0425y
    /* renamed from: c */
    public final void mo988c(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C6928a c6928a) {
        for (int i9 = 0; i9 < i8; i9++) {
            this.f29990a.add(interfaceC5042c != null ? interfaceC5042c.mo350c(Integer.valueOf(i9)) : null);
        }
        this.f29991b.add(new C2377c(i8, interfaceC5042c, interfaceC5042c2, c6928a, 7));
    }
}
