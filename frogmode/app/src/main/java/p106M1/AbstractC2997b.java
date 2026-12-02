package p106M1;

import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6229v;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p407v.C11400u0;

/* renamed from: M1.b */
/* loaded from: classes.dex */
public abstract class AbstractC2997b {

    /* renamed from: a */
    public final Object f10826a;

    public AbstractC2997b(int i8) {
        switch (i8) {
            case 1:
                this.f10826a = new AtomicReference(null);
                break;
            case 2:
                this.f10826a = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                break;
            default:
                this.f10826a = new LinkedHashMap();
                break;
        }
    }

    /* renamed from: a */
    public abstract void mo5282a(InterfaceC6229v interfaceC6229v);

    /* renamed from: b */
    public abstract EnumC6223p mo5283b();

    /* renamed from: c */
    public abstract Object mo5284c();

    /* renamed from: d */
    public abstract Object mo5285d();

    /* renamed from: e */
    public abstract void mo5286e(InterfaceC6229v interfaceC6229v);

    /* renamed from: f */
    public abstract void mo5287f(Object obj);

    /* renamed from: g */
    public abstract void mo5288g(C11400u0 c11400u0);

    /* renamed from: h */
    public abstract void mo5289h();
}
