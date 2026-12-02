package p062H0;

import p186V6.InterfaceC5042c;
import p213Y6.AbstractC5779a;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;

/* renamed from: H0.h */
/* loaded from: classes.dex */
public final class C1384h implements InterfaceC10251j {

    /* renamed from: a */
    public static final C1384h f4877a = new C1384h();

    /* renamed from: b */
    public static Boolean f4878b;

    @Override // p342n0.InterfaceC10251j
    /* renamed from: a */
    public final /* synthetic */ void mo3052a(C10257p c10257p) {
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: b */
    public final /* synthetic */ void mo3053b(C10257p c10257p) {
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: c */
    public final boolean mo3054c() {
        Boolean bool = f4878b;
        if (bool != null) {
            return bool.booleanValue();
        }
        AbstractC5779a.m9578V("canFocus is read before it is written");
        throw null;
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: d */
    public final void mo3055d(boolean z8) {
        f4878b = Boolean.valueOf(z8);
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: e */
    public final /* synthetic */ void mo3056e(C10257p c10257p) {
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: f */
    public final /* synthetic */ void mo3057f(InterfaceC5042c interfaceC5042c) {
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: g */
    public final /* synthetic */ void mo3058g(C10257p c10257p) {
    }

    @Override // p342n0.InterfaceC10251j
    /* renamed from: h */
    public final /* synthetic */ void mo3059h(InterfaceC5042c interfaceC5042c) {
    }
}
