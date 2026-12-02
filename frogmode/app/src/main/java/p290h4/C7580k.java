package p290h4;

import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p195W6.C5434a;
import p195W6.InterfaceC5440g;
import p322k7.InterfaceC9519i;

/* renamed from: h4.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C7580k implements InterfaceC9519i, InterfaceC5440g {

    /* renamed from: m */
    public final /* synthetic */ C7583n f31300m;

    public C7580k(C7583n c7583n) {
        this.f31300m = c7583n;
    }

    @Override // p195W6.InterfaceC5440g
    /* renamed from: a */
    public final InterfaceC0906e mo5125a() {
        return new C5434a(2, 4, C7583n.class, this.f31300m, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V");
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC9519i) && (obj instanceof InterfaceC5440g)) {
            return mo5125a().equals(((InterfaceC5440g) obj).mo5125a());
        }
        return false;
    }

    public final int hashCode() {
        return mo5125a().hashCode();
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        this.f31300m.m13181l((AbstractC7578i) obj);
        C0900B c0900b = C0900B.f3255a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return c0900b;
    }
}
