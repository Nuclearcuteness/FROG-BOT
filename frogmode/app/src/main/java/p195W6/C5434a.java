package p195W6;

import java.io.Serializable;
import p008B.AbstractC0203L;

/* renamed from: W6.a */
/* loaded from: classes.dex */
public class C5434a implements InterfaceC5441h, Serializable {

    /* renamed from: m */
    public final Object f22085m;

    /* renamed from: n */
    public final Class f22086n;

    /* renamed from: o */
    public final String f22087o;

    /* renamed from: p */
    public final String f22088p;

    /* renamed from: q */
    public final boolean f22089q = false;

    /* renamed from: r */
    public final int f22090r;

    /* renamed from: s */
    public final int f22091s;

    public C5434a(int i8, int i9, Class cls, Object obj, String str, String str2) {
        this.f22085m = obj;
        this.f22086n = cls;
        this.f22087o = str;
        this.f22088p = str2;
        this.f22090r = i8;
        this.f22091s = i9 >> 1;
    }

    @Override // p195W6.InterfaceC5441h
    /* renamed from: d */
    public final int mo5484d() {
        return this.f22090r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5434a)) {
            return false;
        }
        C5434a c5434a = (C5434a) obj;
        return this.f22089q == c5434a.f22089q && this.f22090r == c5434a.f22090r && this.f22091s == c5434a.f22091s && AbstractC5444k.m9023c(this.f22085m, c5434a.f22085m) && this.f22086n.equals(c5434a.f22086n) && this.f22087o.equals(c5434a.f22087o) && this.f22088p.equals(c5434a.f22088p);
    }

    public final int hashCode() {
        Object obj = this.f22085m;
        return ((((AbstractC0203L.m503d(AbstractC0203L.m503d((this.f22086n.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.f22087o), 31, this.f22088p) + (this.f22089q ? 1231 : 1237)) * 31) + this.f22090r) * 31) + this.f22091s;
    }

    public final String toString() {
        AbstractC5458y.f22114a.getClass();
        return C5459z.m9036a(this);
    }
}
