package p093K6;

import java.io.Serializable;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K6.c */
/* loaded from: classes.dex */
public final class C2716c implements InterfaceC2723j, Serializable {

    /* renamed from: m */
    public final InterfaceC2723j f9702m;

    /* renamed from: n */
    public final InterfaceC2721h f9703n;

    public C2716c(InterfaceC2721h interfaceC2721h, InterfaceC2723j interfaceC2723j) {
        AbstractC5444k.m9028h(interfaceC2723j, "left");
        AbstractC5444k.m9028h(interfaceC2721h, "element");
        this.f9702m = interfaceC2723j;
        this.f9703n = interfaceC2721h;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: E */
    public final InterfaceC2723j mo3359E(InterfaceC2722i interfaceC2722i) {
        AbstractC5444k.m9028h(interfaceC2722i, "key");
        InterfaceC2721h interfaceC2721h = this.f9703n;
        InterfaceC2721h mo3363z = interfaceC2721h.mo3363z(interfaceC2722i);
        InterfaceC2723j interfaceC2723j = this.f9702m;
        if (mo3363z != null) {
            return interfaceC2723j;
        }
        InterfaceC2723j mo3359E = interfaceC2723j.mo3359E(interfaceC2722i);
        return mo3359E == interfaceC2723j ? this : mo3359E == C2724k.f9706m ? interfaceC2721h : new C2716c(interfaceC2721h, mo3359E);
    }

    public final boolean equals(Object obj) {
        boolean z8;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2716c) {
            C2716c c2716c = (C2716c) obj;
            c2716c.getClass();
            int i8 = 2;
            C2716c c2716c2 = c2716c;
            int i9 = 2;
            while (true) {
                InterfaceC2723j interfaceC2723j = c2716c2.f9702m;
                c2716c2 = interfaceC2723j instanceof C2716c ? (C2716c) interfaceC2723j : null;
                if (c2716c2 == null) {
                    break;
                }
                i9++;
            }
            C2716c c2716c3 = this;
            while (true) {
                InterfaceC2723j interfaceC2723j2 = c2716c3.f9702m;
                c2716c3 = interfaceC2723j2 instanceof C2716c ? (C2716c) interfaceC2723j2 : null;
                if (c2716c3 == null) {
                    break;
                }
                i8++;
            }
            if (i9 == i8) {
                C2716c c2716c4 = this;
                while (true) {
                    InterfaceC2721h interfaceC2721h = c2716c4.f9703n;
                    if (!AbstractC5444k.m9023c(c2716c.mo3363z(interfaceC2721h.getKey()), interfaceC2721h)) {
                        z8 = false;
                        break;
                    }
                    InterfaceC2723j interfaceC2723j3 = c2716c4.f9702m;
                    if (!(interfaceC2723j3 instanceof C2716c)) {
                        AbstractC5444k.m9026f(interfaceC2723j3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        InterfaceC2721h interfaceC2721h2 = (InterfaceC2721h) interfaceC2723j3;
                        z8 = AbstractC5444k.m9023c(c2716c.mo3363z(interfaceC2721h2.getKey()), interfaceC2721h2);
                        break;
                    }
                    c2716c4 = (C2716c) interfaceC2723j3;
                }
                if (z8) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9703n.hashCode() + this.f9702m.hashCode();
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: m */
    public final Object mo3361m(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(this.f9702m.mo3361m(obj, interfaceC5044e), this.f9703n);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: t */
    public final InterfaceC2723j mo3362t(InterfaceC2723j interfaceC2723j) {
        AbstractC5444k.m9028h(interfaceC2723j, "context");
        return interfaceC2723j == C2724k.f9706m ? this : (InterfaceC2723j) interfaceC2723j.mo3361m(this, new C2720g());
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("["), (String) mo3361m("", new C2715b(0)), ']');
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: z */
    public final InterfaceC2721h mo3363z(InterfaceC2722i interfaceC2722i) {
        AbstractC5444k.m9028h(interfaceC2722i, "key");
        C2716c c2716c = this;
        while (true) {
            InterfaceC2721h mo3363z = c2716c.f9703n.mo3363z(interfaceC2722i);
            if (mo3363z != null) {
                return mo3363z;
            }
            InterfaceC2723j interfaceC2723j = c2716c.f9702m;
            if (!(interfaceC2723j instanceof C2716c)) {
                return interfaceC2723j.mo3363z(interfaceC2722i);
            }
            c2716c = (C2716c) interfaceC2723j;
        }
    }
}
