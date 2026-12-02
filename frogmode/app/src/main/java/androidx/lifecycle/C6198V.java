package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import p071I1.C1678P;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p106M1.C2998c;
import p122O1.C3239d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5438e;
import p442z0.AbstractC12295c;

/* renamed from: androidx.lifecycle.V */
/* loaded from: classes.dex */
public final class C6198V extends AbstractC6206b0 implements InterfaceC6204a0 {

    /* renamed from: a */
    public final Application f24841a;

    /* renamed from: b */
    public final C6202Z f24842b;

    /* renamed from: c */
    public final Bundle f24843c;

    /* renamed from: d */
    public final AbstractC2997b f24844d;

    /* renamed from: e */
    public final C1760f f24845e;

    public C6198V(Application application, InterfaceC1761g interfaceC1761g, Bundle bundle) {
        C6202Z c6202z;
        AbstractC5444k.m9028h(interfaceC1761g, "owner");
        this.f24845e = interfaceC1761g.mo3691b();
        this.f24844d = interfaceC1761g.mo3697h();
        this.f24843c = bundle;
        this.f24841a = application;
        if (application != null) {
            if (C6202Z.f24852d == null) {
                C6202Z.f24852d = new C6202Z(application);
            }
            c6202z = C6202Z.f24852d;
            AbstractC5444k.m9025e(c6202z);
        } else {
            c6202z = new C6202Z(null);
        }
        this.f24842b = c6202z;
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: a */
    public final AbstractC6201Y mo3666a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m10586e(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: b */
    public final /* synthetic */ AbstractC6201Y mo3667b(C5438e c5438e, C2998c c2998c) {
        return AbstractC5147m.m8430a(this, c5438e, c2998c);
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: c */
    public final AbstractC6201Y mo3668c(Class cls, C2998c c2998c) {
        C3239d c3239d = C3239d.f11694a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2998c.f10826a;
        String str = (String) linkedHashMap.get(c3239d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(AbstractC6195S.f24832a) == null || linkedHashMap.get(AbstractC6195S.f24833b) == null) {
            if (this.f24844d != null) {
                return m10586e(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C6202Z.f24853e);
        boolean isAssignableFrom = AbstractC6203a.class.isAssignableFrom(cls);
        Constructor m10587a = (!isAssignableFrom || application == null) ? AbstractC6199W.m10587a(cls, AbstractC6199W.f24847b) : AbstractC6199W.m10587a(cls, AbstractC6199W.f24846a);
        return m10587a == null ? this.f24842b.mo3668c(cls, c2998c) : (!isAssignableFrom || application == null) ? AbstractC6199W.m10588b(cls, m10587a, AbstractC6195S.m10575d(c2998c)) : AbstractC6199W.m10588b(cls, m10587a, application, AbstractC6195S.m10575d(c2998c));
    }

    @Override // androidx.lifecycle.AbstractC6206b0
    /* renamed from: d */
    public final void mo10585d(AbstractC6201Y abstractC6201Y) {
        AbstractC2997b abstractC2997b = this.f24844d;
        if (abstractC2997b != null) {
            C1760f c1760f = this.f24845e;
            AbstractC5444k.m9025e(c1760f);
            AbstractC6195S.m10572a(abstractC6201Y, c1760f, abstractC2997b);
        }
    }

    /* renamed from: e */
    public final AbstractC6201Y m10586e(Class cls, String str) {
        AbstractC2997b abstractC2997b = this.f24844d;
        if (abstractC2997b == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC6203a.class.isAssignableFrom(cls);
        Application application = this.f24841a;
        Constructor m10587a = (!isAssignableFrom || application == null) ? AbstractC6199W.m10587a(cls, AbstractC6199W.f24847b) : AbstractC6199W.m10587a(cls, AbstractC6199W.f24846a);
        if (m10587a == null) {
            if (application != null) {
                return this.f24842b.mo3666a(cls);
            }
            if (C1678P.f5905b == null) {
                C1678P.f5905b = new C1678P(2);
            }
            AbstractC5444k.m9025e(C1678P.f5905b);
            return AbstractC12295c.m19539p(cls);
        }
        C1760f c1760f = this.f24845e;
        AbstractC5444k.m9025e(c1760f);
        C6194Q m10573b = AbstractC6195S.m10573b(c1760f, abstractC2997b, str, this.f24843c);
        C6193P c6193p = m10573b.f24830n;
        AbstractC6201Y m10588b = (!isAssignableFrom || application == null) ? AbstractC6199W.m10588b(cls, m10587a, c6193p) : AbstractC6199W.m10588b(cls, m10587a, application, c6193p);
        m10588b.m10589a("androidx.lifecycle.savedstate.vm.tag", m10573b);
        return m10588b;
    }
}
