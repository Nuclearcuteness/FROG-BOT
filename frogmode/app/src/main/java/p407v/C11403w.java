package p407v;

import p003A2.C0064d0;
import p009B0.C0307x;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p399u.AbstractC11165T;
import p399u.AbstractC11174b;
import p399u.C11163Q;
import p399u.C11164S;

/* renamed from: v.w */
/* loaded from: classes3.dex */
public final class C11403w implements InterfaceC11373h {

    /* renamed from: a */
    public final C0064d0 f48413a;

    /* renamed from: b */
    public final C11328C0 f48414b;

    /* renamed from: c */
    public final Object f48415c;

    /* renamed from: d */
    public final AbstractC11393r f48416d;

    /* renamed from: e */
    public final AbstractC11393r f48417e;

    /* renamed from: f */
    public final AbstractC11393r f48418f;

    /* renamed from: g */
    public final Object f48419g;

    /* renamed from: h */
    public final long f48420h;

    public C11403w(C11405x c11405x, C11328C0 c11328c0, Object obj, AbstractC11393r abstractC11393r) {
        C0064d0 c0064d0 = new C0064d0(c11405x.f48422a);
        this.f48413a = c0064d0;
        this.f48414b = c11328c0;
        this.f48415c = obj;
        AbstractC11393r abstractC11393r2 = (AbstractC11393r) c11328c0.f48066a.mo350c(obj);
        this.f48416d = abstractC11393r2;
        this.f48417e = AbstractC11365d.m18580k(abstractC11393r);
        this.f48419g = c11328c0.f48067b.mo350c(c0064d0.m224t(abstractC11393r2, abstractC11393r));
        if (((AbstractC11393r) c0064d0.f165p) == null) {
            c0064d0.f165p = abstractC11393r2.mo18610c();
        }
        AbstractC11393r abstractC11393r3 = (AbstractC11393r) c0064d0.f165p;
        if (abstractC11393r3 == null) {
            AbstractC5444k.m9032l("velocityVector");
            throw null;
        }
        int mo18609b = abstractC11393r3.mo18609b();
        long j8 = 0;
        for (int i8 = 0; i8 < mo18609b; i8++) {
            abstractC11393r2.getClass();
            float mo18608a = abstractC11393r.mo18608a(i8);
            C11164S c11164s = (C11164S) ((C0307x) c0064d0.f163n).f990n;
            c11164s.getClass();
            float[] fArr = AbstractC11174b.f47534a;
            j8 = Math.max(j8, ((long) (Math.exp(AbstractC11174b.m18409a(mo18608a, c11164s.f47509a * c11164s.f47510b) / (AbstractC11165T.f47511a - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f48420h = j8;
        AbstractC11393r m18580k = AbstractC11365d.m18580k(this.f48413a.m225u(j8, this.f48416d, abstractC11393r));
        this.f48418f = m18580k;
        int mo18609b2 = m18580k.mo18609b();
        for (int i9 = 0; i9 < mo18609b2; i9++) {
            AbstractC11393r abstractC11393r4 = this.f48418f;
            float mo18608a2 = abstractC11393r4.mo18608a(i9);
            this.f48413a.getClass();
            this.f48413a.getClass();
            abstractC11393r4.mo18612e(i9, AbstractC3487a.m6300D(mo18608a2, -0.0f, 0.0f));
        }
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: b */
    public final boolean mo18593b() {
        return false;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: c */
    public final Object mo18594c(long j8) {
        if (AbstractC11375i.m18600a(this, j8)) {
            return this.f48419g;
        }
        InterfaceC5042c interfaceC5042c = this.f48414b.f48067b;
        C0064d0 c0064d0 = this.f48413a;
        AbstractC11393r abstractC11393r = (AbstractC11393r) c0064d0.f164o;
        AbstractC11393r abstractC11393r2 = this.f48416d;
        if (abstractC11393r == null) {
            c0064d0.f164o = abstractC11393r2.mo18610c();
        }
        AbstractC11393r abstractC11393r3 = (AbstractC11393r) c0064d0.f164o;
        String str = "valueVector";
        if (abstractC11393r3 == null) {
            AbstractC5444k.m9032l("valueVector");
            throw null;
        }
        int mo18609b = abstractC11393r3.mo18609b();
        int i8 = 0;
        while (i8 < mo18609b) {
            AbstractC11393r abstractC11393r4 = (AbstractC11393r) c0064d0.f164o;
            if (abstractC11393r4 == null) {
                AbstractC5444k.m9032l(str);
                throw null;
            }
            float mo18608a = abstractC11393r2.mo18608a(i8);
            long j9 = j8 / 1000000;
            C11163Q m18407a = ((C11164S) ((C0307x) c0064d0.f163n).f990n).m18407a(this.f48417e.mo18608a(i8));
            String str2 = str;
            long j10 = m18407a.f47508c;
            abstractC11393r4.mo18612e(i8, (Math.signum(m18407a.f47506a) * m18407a.f47507b * AbstractC11174b.m18410b(j10 > 0 ? j9 / j10 : 1.0f).f47527a) + mo18608a);
            i8++;
            str = str2;
        }
        String str3 = str;
        AbstractC11393r abstractC11393r5 = (AbstractC11393r) c0064d0.f164o;
        if (abstractC11393r5 != null) {
            return interfaceC5042c.mo350c(abstractC11393r5);
        }
        AbstractC5444k.m9032l(str3);
        throw null;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: d */
    public final long mo18595d() {
        return this.f48420h;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: e */
    public final C11328C0 mo18596e() {
        return this.f48414b;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: f */
    public final Object mo18597f() {
        return this.f48419g;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: g */
    public final AbstractC11393r mo18598g(long j8) {
        if (AbstractC11375i.m18600a(this, j8)) {
            return this.f48418f;
        }
        return this.f48413a.m225u(j8, this.f48416d, this.f48417e);
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: h */
    public final /* synthetic */ boolean mo18599h(long j8) {
        return AbstractC11375i.m18600a(this, j8);
    }
}
