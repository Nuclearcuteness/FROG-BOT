package p017C;

import p035E.InterfaceC0711v;
import p186V6.InterfaceC5042c;
import p261e0.C6928a;

/* renamed from: C.h */
/* loaded from: classes.dex */
public final class C0408h implements InterfaceC0711v {

    /* renamed from: a */
    public final InterfaceC5042c f1402a;

    /* renamed from: b */
    public final InterfaceC5042c f1403b;

    /* renamed from: c */
    public final C6928a f1404c;

    public C0408h(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C6928a c6928a) {
        this.f1402a = interfaceC5042c;
        this.f1403b = interfaceC5042c2;
        this.f1404c = c6928a;
    }

    @Override // p035E.InterfaceC0711v
    public final InterfaceC5042c getKey() {
        return this.f1402a;
    }

    @Override // p035E.InterfaceC0711v
    public final InterfaceC5042c getType() {
        return this.f1403b;
    }
}
