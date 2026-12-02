package p111M6;

import java.io.Serializable;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: M6.a */
/* loaded from: classes.dex */
public abstract class AbstractC3095a implements InterfaceC2717d, InterfaceC3098d, Serializable {

    /* renamed from: m */
    public final InterfaceC2717d f11110m;

    public AbstractC3095a(InterfaceC2717d interfaceC2717d) {
        this.f11110m = interfaceC2717d;
    }

    @Override // p111M6.InterfaceC3098d
    /* renamed from: f */
    public InterfaceC3098d mo4915f() {
        InterfaceC2717d interfaceC2717d = this.f11110m;
        if (interfaceC2717d instanceof InterfaceC3098d) {
            return (InterfaceC3098d) interfaceC2717d;
        }
        return null;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        InterfaceC2717d interfaceC2717d = this;
        while (true) {
            AbstractC3095a abstractC3095a = (AbstractC3095a) interfaceC2717d;
            InterfaceC2717d interfaceC2717d2 = abstractC3095a.f11110m;
            AbstractC5444k.m9025e(interfaceC2717d2);
            try {
                obj = abstractC3095a.mo5p(obj);
                if (obj == EnumC2975a.f10724m) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC4759u.m7903z(th);
            }
            abstractC3095a.mo5477q();
            if (!(interfaceC2717d2 instanceof AbstractC3095a)) {
                interfaceC2717d2.mo623k(obj);
                return;
            }
            interfaceC2717d = interfaceC2717d2;
        }
    }

    /* renamed from: m */
    public InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    /* renamed from: n */
    public StackTraceElement mo5476n() {
        return AbstractC3100f.m5483a(this);
    }

    /* renamed from: p */
    public abstract Object mo5p(Object obj);

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object mo5476n = mo5476n();
        if (mo5476n == null) {
            mo5476n = getClass().getName();
        }
        sb.append(mo5476n);
        return sb.toString();
    }

    /* renamed from: q */
    public void mo5477q() {
    }
}
