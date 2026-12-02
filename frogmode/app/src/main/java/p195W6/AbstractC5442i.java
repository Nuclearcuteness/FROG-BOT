package p195W6;

import p008B.AbstractC0203L;
import p041E6.InterfaceC0906e;
import p188W.AbstractC5147m;
import p249c7.InterfaceC6562a;

/* renamed from: W6.i */
/* loaded from: classes.dex */
public abstract class AbstractC5442i extends AbstractC5436c implements InterfaceC5441h, InterfaceC6562a, InterfaceC0906e {

    /* renamed from: s */
    public final int f22103s;

    /* renamed from: t */
    public final int f22104t;

    public AbstractC5442i(int i8, Class cls, String str, String str2, int i9) {
        this(i8, i9, cls, C5435b.f22092m, str, str2);
    }

    @Override // p195W6.InterfaceC5441h
    /* renamed from: d */
    public final int mo5484d() {
        return this.f22103s;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5442i) {
            AbstractC5442i abstractC5442i = (AbstractC5442i) obj;
            return this.f22096p.equals(abstractC5442i.f22096p) && this.f22097q.equals(abstractC5442i.f22097q) && this.f22104t == abstractC5442i.f22104t && this.f22103s == abstractC5442i.f22103s && AbstractC5444k.m9023c(this.f22094n, abstractC5442i.f22094n) && AbstractC5444k.m9023c(m9014g(), abstractC5442i.m9014g());
        }
        if (!(obj instanceof AbstractC5442i)) {
            return false;
        }
        InterfaceC6562a interfaceC6562a = this.f22093m;
        if (interfaceC6562a == null) {
            mo9013f();
            this.f22093m = this;
            interfaceC6562a = this;
        }
        return obj.equals(interfaceC6562a);
    }

    @Override // p195W6.AbstractC5436c
    /* renamed from: f */
    public final InterfaceC6562a mo9013f() {
        AbstractC5458y.f22114a.getClass();
        return this;
    }

    public final int hashCode() {
        return this.f22097q.hashCode() + AbstractC0203L.m503d(m9014g() == null ? 0 : m9014g().hashCode() * 31, 31, this.f22096p);
    }

    public final String toString() {
        InterfaceC6562a interfaceC6562a = this.f22093m;
        if (interfaceC6562a == null) {
            mo9013f();
            this.f22093m = this;
            interfaceC6562a = this;
        }
        if (interfaceC6562a != this) {
            return interfaceC6562a.toString();
        }
        String str = this.f22096p;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC5147m.m8443n("function ", str, " (Kotlin reflection is not available)");
    }

    public AbstractC5442i(int i8, int i9, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i9 & 1) == 1);
        this.f22103s = i8;
        this.f22104t = 0;
    }
}
