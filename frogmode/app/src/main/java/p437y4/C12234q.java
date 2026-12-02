package p437y4;

import com.anilili.MiruroApp;
import com.anilili.data.model.DiscoverFilters;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0916o;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p244c1.AbstractC6463r;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7641I;
import p340m7.C10207e;
import p357o7.C10363e;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: y4.q */
/* loaded from: classes.dex */
public final class C12234q {

    /* renamed from: g */
    public static final Set f51674g = AbstractC12295c.m19518M("MUSIC");

    /* renamed from: a */
    public final MiruroApp f51675a;

    /* renamed from: b */
    public final C11862s f51676b;

    /* renamed from: c */
    public final C10207e f51677c = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: d */
    public final C0916o f51678d;

    /* renamed from: e */
    public final C0916o f51679e;

    /* renamed from: f */
    public final C0916o f51680f;

    public C12234q(MiruroApp miruroApp, C11862s c11862s) {
        this.f51675a = miruroApp;
        this.f51676b = c11862s;
        final int i8 = 0;
        this.f51678d = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: y4.g

            /* renamed from: n */
            public final /* synthetic */ C12234q f51521n;

            {
                this.f51521n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                switch (i8) {
                    case 0:
                        C12234q c12234q = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q.f51677c, null, null, new C12216k(c12234q, null), 3);
                    case 1:
                        C12234q c12234q2 = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q2.f51677c, null, null, new C12222m(c12234q2, null), 3);
                    default:
                        C12234q c12234q3 = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q3.f51677c, null, null, new C12219l(c12234q3, null), 3);
                }
            }
        });
        final int i9 = 1;
        this.f51679e = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: y4.g

            /* renamed from: n */
            public final /* synthetic */ C12234q f51521n;

            {
                this.f51521n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                switch (i9) {
                    case 0:
                        C12234q c12234q = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q.f51677c, null, null, new C12216k(c12234q, null), 3);
                    case 1:
                        C12234q c12234q2 = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q2.f51677c, null, null, new C12222m(c12234q2, null), 3);
                    default:
                        C12234q c12234q3 = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q3.f51677c, null, null, new C12219l(c12234q3, null), 3);
                }
            }
        });
        final int i10 = 2;
        this.f51680f = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: y4.g

            /* renamed from: n */
            public final /* synthetic */ C12234q f51521n;

            {
                this.f51521n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                switch (i10) {
                    case 0:
                        C12234q c12234q = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q.f51677c, null, null, new C12216k(c12234q, null), 3);
                    case 1:
                        C12234q c12234q2 = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q2.f51677c, null, null, new C12222m(c12234q2, null), 3);
                    default:
                        C12234q c12234q3 = this.f51521n;
                        return AbstractC7635F.m13224e(c12234q3.f51677c, null, null, new C12219l(c12234q3, null), 3);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19452a(DiscoverFilters discoverFilters, int i8, boolean z8, int i9, AbstractC3097c abstractC3097c) {
        C12207h c12207h;
        int i10;
        if (abstractC3097c instanceof C12207h) {
            c12207h = (C12207h) abstractC3097c;
            int i11 = c12207h.f51535u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12207h.f51535u = i11 - Integer.MIN_VALUE;
                Object obj = c12207h.f51533s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c12207h.f51535u;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12207h.f51530p = discoverFilters;
                    c12207h.f51531q = i8;
                    c12207h.f51532r = i9;
                    c12207h.f51535u = 1;
                    obj = z8 ? ((InterfaceC7641I) this.f51680f.getValue()).mo13253A(c12207h) : ((InterfaceC7641I) this.f51678d.getValue()).mo13253A(c12207h);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = c12207h.f51532r;
                    i8 = c12207h.f51531q;
                    discoverFilters = c12207h.f51530p;
                    AbstractC4759u.m7881Y(obj);
                }
                return AbstractC6463r.m11205y((List) obj, discoverFilters, i8, i9);
            }
        }
        c12207h = new C12207h(this, abstractC3097c);
        Object obj2 = c12207h.f51533s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c12207h.f51535u;
        if (i10 != 0) {
        }
        return AbstractC6463r.m11205y((List) obj2, discoverFilters, i8, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19453b(AbstractC3097c abstractC3097c) {
        C12210i c12210i;
        int i8;
        if (abstractC3097c instanceof C12210i) {
            c12210i = (C12210i) abstractC3097c;
            int i9 = c12210i.f51545r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12210i.f51545r = i9 - Integer.MIN_VALUE;
                Object obj = c12210i.f51543p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12210i.f51545r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12210i.f51545r = 1;
                    obj = ((InterfaceC7641I) this.f51678d.getValue()).mo13253A(c12210i);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return AbstractC6463r.m11167A((List) obj);
            }
        }
        c12210i = new C12210i(this, abstractC3097c);
        Object obj2 = c12210i.f51543p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12210i.f51545r;
        if (i8 != 0) {
        }
        return AbstractC6463r.m11167A((List) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19454c(int i8, AbstractC3097c abstractC3097c) {
        C12213j c12213j;
        int i9;
        Iterator it;
        Object obj;
        C12243t c12243t;
        if (abstractC3097c instanceof C12213j) {
            c12213j = (C12213j) abstractC3097c;
            int i10 = c12213j.f51558s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12213j.f51558s = i10 - Integer.MIN_VALUE;
                Object obj2 = c12213j.f51556q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12213j.f51558s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    c12213j.f51555p = i8;
                    c12213j.f51558s = 1;
                    obj2 = ((InterfaceC7641I) this.f51678d.getValue()).mo13253A(c12213j);
                    if (obj2 == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c12213j.f51555p;
                    AbstractC4759u.m7881Y(obj2);
                }
                it = ((Iterable) obj2).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((C12243t) obj).m19459a() == i8) {
                        break;
                    }
                }
                c12243t = (C12243t) obj;
                if (c12243t == null) {
                    return c12243t.m19460b();
                }
                return null;
            }
        }
        c12213j = new C12213j(this, abstractC3097c);
        Object obj22 = c12213j.f51556q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12213j.f51558s;
        if (i9 != 0) {
        }
        it = ((Iterable) obj22).iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        c12243t = (C12243t) obj;
        if (c12243t == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (r14 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19455d(String str, boolean z8, int i8, AbstractC3097c abstractC3097c) {
        C12225n c12225n;
        int i9;
        if (abstractC3097c instanceof C12225n) {
            c12225n = (C12225n) abstractC3097c;
            int i10 = c12225n.f51642u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12225n.f51642u = i10 - Integer.MIN_VALUE;
                Object obj = c12225n.f51640s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12225n.f51642u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC7641I interfaceC7641I = (InterfaceC7641I) this.f51679e.getValue();
                    c12225n.f51637p = str;
                    c12225n.f51638q = z8;
                    c12225n.f51639r = i8;
                    c12225n.f51642u = 1;
                    obj = interfaceC7641I.mo13253A(c12225n);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    i8 = c12225n.f51639r;
                    z8 = c12225n.f51638q;
                    str = c12225n.f51637p;
                    AbstractC4759u.m7881Y(obj);
                }
                String str2 = str;
                boolean z9 = z8;
                int i11 = i8;
                C10363e c10363e = AbstractC7655P.f31475a;
                C12228o c12228o = new C12228o((C12167R1) obj, str2, z9, i11, null);
                c12225n.f51637p = null;
                c12225n.f51642u = 2;
                Object m13216H = AbstractC7635F.m13216H(c10363e, c12228o, c12225n);
                return m13216H != enumC2975a ? enumC2975a : m13216H;
            }
        }
        c12225n = new C12225n(this, abstractC3097c);
        Object obj2 = c12225n.f51640s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12225n.f51642u;
        if (i9 != 0) {
        }
        String str22 = str;
        boolean z92 = z8;
        int i112 = i8;
        C10363e c10363e2 = AbstractC7655P.f31475a;
        C12228o c12228o2 = new C12228o((C12167R1) obj2, str22, z92, i112, null);
        c12225n.f51637p = null;
        c12225n.f51642u = 2;
        Object m13216H2 = AbstractC7635F.m13216H(c10363e2, c12228o2, c12225n);
        if (m13216H2 != enumC2975a2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m19456e(String str, boolean z8, int i8, AbstractC3097c abstractC3097c) {
        C12231p c12231p;
        int i9;
        if (abstractC3097c instanceof C12231p) {
            c12231p = (C12231p) abstractC3097c;
            int i10 = c12231p.f51667t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12231p.f51667t = i10 - Integer.MIN_VALUE;
                Object obj = c12231p.f51665r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12231p.f51667t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12231p.f51663p = str;
                    c12231p.f51664q = i8;
                    c12231p.f51667t = 1;
                    obj = z8 ? ((InterfaceC7641I) this.f51680f.getValue()).mo13253A(c12231p) : ((InterfaceC7641I) this.f51678d.getValue()).mo13253A(c12231p);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c12231p.f51664q;
                    str = c12231p.f51663p;
                    AbstractC4759u.m7881Y(obj);
                }
                return (Serializable) AbstractC6463r.m11174H(i8, str, (List) obj);
            }
        }
        c12231p = new C12231p(this, abstractC3097c);
        Object obj2 = c12231p.f51665r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12231p.f51667t;
        if (i9 != 0) {
        }
        return (Serializable) AbstractC6463r.m11174H(i8, str, (List) obj2);
    }
}
