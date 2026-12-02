package p445z3;

import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.AbstractC6206b0;
import androidx.lifecycle.C6194Q;
import androidx.lifecycle.InterfaceC6204a0;
import java.util.LinkedHashMap;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p106M1.C2998c;
import p122O1.C3239d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5438e;

/* renamed from: z3.j */
/* loaded from: classes3.dex */
public final class C12388j extends AbstractC6206b0 implements InterfaceC6204a0 {

    /* renamed from: a */
    public final C1760f f52284a;

    /* renamed from: b */
    public final AbstractC2997b f52285b;

    public C12388j(InterfaceC1761g interfaceC1761g) {
        AbstractC5444k.m9028h(interfaceC1761g, "owner");
        this.f52284a = interfaceC1761g.mo3691b();
        this.f52285b = interfaceC1761g.mo3697h();
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: a */
    public final AbstractC6201Y mo3666a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.f52285b == null) {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        C1760f c1760f = this.f52284a;
        AbstractC5444k.m9025e(c1760f);
        AbstractC2997b abstractC2997b = this.f52285b;
        AbstractC5444k.m9025e(abstractC2997b);
        C6194Q m10573b = AbstractC6195S.m10573b(c1760f, abstractC2997b, canonicalName, null);
        C12389k c12389k = new C12389k(m10573b.f24830n);
        c12389k.m10589a("androidx.lifecycle.savedstate.vm.tag", m10573b);
        return c12389k;
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: b */
    public final /* synthetic */ AbstractC6201Y mo3667b(C5438e c5438e, C2998c c2998c) {
        return AbstractC5147m.m8430a(this, c5438e, c2998c);
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: c */
    public final AbstractC6201Y mo3668c(Class cls, C2998c c2998c) {
        String str = (String) ((LinkedHashMap) c2998c.f10826a).get(C3239d.f11694a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        C1760f c1760f = this.f52284a;
        if (c1760f == null) {
            return new C12389k(AbstractC6195S.m10575d(c2998c));
        }
        AbstractC5444k.m9025e(c1760f);
        AbstractC2997b abstractC2997b = this.f52285b;
        AbstractC5444k.m9025e(abstractC2997b);
        C6194Q m10573b = AbstractC6195S.m10573b(c1760f, abstractC2997b, str, null);
        C12389k c12389k = new C12389k(m10573b.f24830n);
        c12389k.m10589a("androidx.lifecycle.savedstate.vm.tag", m10573b);
        return c12389k;
    }

    @Override // androidx.lifecycle.AbstractC6206b0
    /* renamed from: d */
    public final void mo10585d(AbstractC6201Y abstractC6201Y) {
        C1760f c1760f = this.f52284a;
        if (c1760f != null) {
            AbstractC2997b abstractC2997b = this.f52285b;
            AbstractC5444k.m9025e(abstractC2997b);
            AbstractC6195S.m10572a(abstractC6201Y, c1760f, abstractC2997b);
        }
    }
}
