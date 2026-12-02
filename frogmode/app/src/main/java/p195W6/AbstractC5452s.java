package p195W6;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p249c7.InterfaceC6562a;
import p249c7.InterfaceC6566e;

/* renamed from: W6.s */
/* loaded from: classes.dex */
public abstract class AbstractC5452s extends AbstractC5436c implements InterfaceC6566e {

    /* renamed from: s */
    public final boolean f22108s;

    public AbstractC5452s(Object obj, Class cls, String str, String str2, int i8) {
        super(obj, cls, str, str2, (i8 & 1) == 1);
        this.f22108s = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5452s) {
            AbstractC5452s abstractC5452s = (AbstractC5452s) obj;
            return m9014g().equals(abstractC5452s.m9014g()) && this.f22096p.equals(abstractC5452s.f22096p) && this.f22097q.equals(abstractC5452s.f22097q) && AbstractC5444k.m9023c(this.f22094n, abstractC5452s.f22094n);
        }
        if (obj instanceof InterfaceC6566e) {
            return obj.equals(m9034h());
        }
        return false;
    }

    /* renamed from: h */
    public final InterfaceC6562a m9034h() {
        if (this.f22108s) {
            return this;
        }
        InterfaceC6562a interfaceC6562a = this.f22093m;
        if (interfaceC6562a != null) {
            return interfaceC6562a;
        }
        InterfaceC6562a mo9013f = mo9013f();
        this.f22093m = mo9013f;
        return mo9013f;
    }

    public final int hashCode() {
        return this.f22097q.hashCode() + AbstractC0203L.m503d(m9014g().hashCode() * 31, 31, this.f22096p);
    }

    public final String toString() {
        InterfaceC6562a m9034h = m9034h();
        return m9034h != this ? m9034h.toString() : AbstractC5147m.m8448s(new StringBuilder("property "), this.f22096p, " (Kotlin reflection is not available)");
    }
}
