package p195W6;

import java.io.Serializable;
import p249c7.InterfaceC6562a;

/* renamed from: W6.c */
/* loaded from: classes.dex */
public abstract class AbstractC5436c implements InterfaceC6562a, Serializable {

    /* renamed from: m */
    public transient InterfaceC6562a f22093m;

    /* renamed from: n */
    public final Object f22094n;

    /* renamed from: o */
    public final Class f22095o;

    /* renamed from: p */
    public final String f22096p;

    /* renamed from: q */
    public final String f22097q;

    /* renamed from: r */
    public final boolean f22098r;

    public AbstractC5436c(Object obj, Class cls, String str, String str2, boolean z8) {
        this.f22094n = obj;
        this.f22095o = cls;
        this.f22096p = str;
        this.f22097q = str2;
        this.f22098r = z8;
    }

    /* renamed from: f */
    public abstract InterfaceC6562a mo9013f();

    /* renamed from: g */
    public final InterfaceC5437d m9014g() {
        Class cls = this.f22095o;
        if (cls == null) {
            return null;
        }
        if (!this.f22098r) {
            return AbstractC5458y.m9035a(cls);
        }
        AbstractC5458y.f22114a.getClass();
        return new C5449p(cls);
    }
}
