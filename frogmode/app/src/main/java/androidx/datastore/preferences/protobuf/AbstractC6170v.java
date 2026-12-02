package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.v */
/* loaded from: classes.dex */
public abstract class AbstractC6170v implements Cloneable {

    /* renamed from: m */
    public final AbstractC6174x f24750m;

    /* renamed from: n */
    public AbstractC6174x f24751n;

    public AbstractC6170v(AbstractC6174x abstractC6174x) {
        this.f24750m = abstractC6174x;
        if (abstractC6174x.m10552g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f24751n = abstractC6174x.m10554i();
    }

    /* renamed from: a */
    public final AbstractC6174x m10545a() {
        AbstractC6174x m10546b = m10546b();
        m10546b.getClass();
        if (AbstractC6174x.m10550f(m10546b, true)) {
            return m10546b;
        }
        throw new C6141g0();
    }

    /* renamed from: b */
    public final AbstractC6174x m10546b() {
        if (!this.f24751n.m10552g()) {
            return this.f24751n;
        }
        AbstractC6174x abstractC6174x = this.f24751n;
        abstractC6174x.getClass();
        C6125X c6125x = C6125X.f24658c;
        c6125x.getClass();
        c6125x.m10372a(abstractC6174x.getClass()).mo10353e(abstractC6174x);
        abstractC6174x.m10553h();
        return this.f24751n;
    }

    /* renamed from: c */
    public final void m10547c() {
        if (this.f24751n.m10552g()) {
            return;
        }
        AbstractC6174x m10554i = this.f24750m.m10554i();
        AbstractC6174x abstractC6174x = this.f24751n;
        C6125X c6125x = C6125X.f24658c;
        c6125x.getClass();
        c6125x.m10372a(m10554i.getClass()).mo10349a(m10554i, abstractC6174x);
        this.f24751n = m10554i;
    }

    public final Object clone() {
        AbstractC6170v abstractC6170v = (AbstractC6170v) this.f24750m.mo778c(5);
        abstractC6170v.f24751n = m10546b();
        return abstractC6170v;
    }
}
