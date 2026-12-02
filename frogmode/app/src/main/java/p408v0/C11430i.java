package p408v0;

import android.graphics.Path;
import p041E6.EnumC0909h;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10535k;
import p359p0.C10536l;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p442z0.AbstractC12295c;

/* renamed from: v0.i */
/* loaded from: classes.dex */
public final class C11430i extends AbstractC11414D {

    /* renamed from: b */
    public AbstractC10543s f48545b;

    /* renamed from: c */
    public float f48546c = 1.0f;

    /* renamed from: d */
    public Object f48547d;

    /* renamed from: e */
    public float f48548e;

    /* renamed from: f */
    public float f48549f;

    /* renamed from: g */
    public AbstractC10543s f48550g;

    /* renamed from: h */
    public int f48551h;

    /* renamed from: i */
    public int f48552i;

    /* renamed from: j */
    public float f48553j;

    /* renamed from: k */
    public float f48554k;

    /* renamed from: l */
    public float f48555l;

    /* renamed from: m */
    public float f48556m;

    /* renamed from: n */
    public boolean f48557n;

    /* renamed from: o */
    public boolean f48558o;

    /* renamed from: p */
    public boolean f48559p;

    /* renamed from: q */
    public C10746h f48560q;

    /* renamed from: r */
    public final C10535k f48561r;

    /* renamed from: s */
    public C10535k f48562s;

    /* renamed from: t */
    public final Object f48563t;

    public C11430i() {
        int i8 = AbstractC11418H.f48460a;
        this.f48547d = C1157z.f3959m;
        this.f48548e = 1.0f;
        this.f48551h = 0;
        this.f48552i = 0;
        this.f48553j = 4.0f;
        this.f48555l = 1.0f;
        this.f48557n = true;
        this.f48558o = true;
        C10535k m16899i = AbstractC10513V.m16899i();
        this.f48561r = m16899i;
        this.f48562s = m16899i;
        this.f48563t = AbstractC12295c.m19506A(EnumC0909h.f3266o, C11429h.f48542o);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    @Override // p408v0.AbstractC11414D
    /* renamed from: a */
    public final void mo18642a(InterfaceC10742d interfaceC10742d) {
        InterfaceC10742d interfaceC10742d2;
        C10746h c10746h;
        if (this.f48557n) {
            AbstractC10102f.m16037E0(this.f48547d, this.f48561r);
            m18652e();
        } else if (this.f48559p) {
            m18652e();
        }
        this.f48557n = false;
        this.f48559p = false;
        AbstractC10543s abstractC10543s = this.f48545b;
        if (abstractC10543s != null) {
            interfaceC10742d2 = interfaceC10742d;
            AbstractC10303E.m16455i(interfaceC10742d2, this.f48562s, abstractC10543s, this.f48546c, null, 56);
        } else {
            interfaceC10742d2 = interfaceC10742d;
        }
        AbstractC10543s abstractC10543s2 = this.f48550g;
        if (abstractC10543s2 != null) {
            C10746h c10746h2 = this.f48560q;
            if (this.f48558o || c10746h2 == null) {
                C10746h c10746h3 = new C10746h(this.f48549f, this.f48553j, this.f48551h, this.f48552i, 16);
                this.f48560q = c10746h3;
                this.f48558o = false;
                c10746h = c10746h3;
            } else {
                c10746h = c10746h2;
            }
            AbstractC10303E.m16455i(interfaceC10742d2, this.f48562s, abstractC10543s2, this.f48548e, c10746h, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [E6.g, java.lang.Object] */
    /* renamed from: e */
    public final void m18652e() {
        float f8 = this.f48554k;
        C10535k c10535k = this.f48561r;
        if (f8 == 0.0f && this.f48555l == 1.0f) {
            this.f48562s = c10535k;
            return;
        }
        if (AbstractC5444k.m9023c(this.f48562s, c10535k)) {
            this.f48562s = AbstractC10513V.m16899i();
        } else {
            int i8 = this.f48562s.f44698a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f48562s.f44698a.rewind();
            this.f48562s.m17049g(i8);
        }
        ?? r02 = this.f48563t;
        ((C10536l) r02.getValue()).m17053c(c10535k);
        float m17051a = ((C10536l) r02.getValue()).m17051a();
        float f9 = this.f48554k;
        float f10 = this.f48556m;
        float f11 = ((f9 + f10) % 1.0f) * m17051a;
        float f12 = ((this.f48555l + f10) % 1.0f) * m17051a;
        if (f11 <= f12) {
            ((C10536l) r02.getValue()).m17052b(f11, f12, this.f48562s);
        } else {
            ((C10536l) r02.getValue()).m17052b(f11, m17051a, this.f48562s);
            ((C10536l) r02.getValue()).m17052b(0.0f, f12, this.f48562s);
        }
    }

    public final String toString() {
        return this.f48561r.toString();
    }
}
