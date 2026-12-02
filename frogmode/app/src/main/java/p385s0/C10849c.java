package p385s0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import com.google.android.gms.internal.cast.AbstractC6569A;
import p004A3.C0109A;
import p009B0.C0309z;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p316k1.AbstractC8970b;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10526e;
import p359p0.C10507O;
import p359p0.C10508P;
import p359p0.C10509Q;
import p359p0.C10532h;
import p359p0.C10533i;
import p359p0.C10535k;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10741c;
import p384s.AbstractC10816G;
import p384s.C10812C;

/* renamed from: s0.c */
/* loaded from: classes.dex */
public final class C10849c {

    /* renamed from: x */
    public static final InterfaceC10859m f46128x;

    /* renamed from: a */
    public final InterfaceC10852f f46129a;

    /* renamed from: f */
    public Outline f46134f;

    /* renamed from: j */
    public float f46138j;

    /* renamed from: k */
    public AbstractC10510S f46139k;

    /* renamed from: l */
    public C10535k f46140l;

    /* renamed from: m */
    public C10535k f46141m;

    /* renamed from: n */
    public boolean f46142n;

    /* renamed from: o */
    public C10533i f46143o;

    /* renamed from: p */
    public int f46144p;

    /* renamed from: r */
    public boolean f46146r;

    /* renamed from: s */
    public long f46147s;

    /* renamed from: t */
    public long f46148t;

    /* renamed from: u */
    public long f46149u;

    /* renamed from: v */
    public boolean f46150v;

    /* renamed from: w */
    public RectF f46151w;

    /* renamed from: b */
    public InterfaceC6447b f46130b = AbstractC10741c.f45704a;

    /* renamed from: c */
    public EnumC6458m f46131c = EnumC6458m.f25999m;

    /* renamed from: d */
    public AbstractC5445l f46132d = C10847a.f46124n;

    /* renamed from: e */
    public final C0109A f46133e = new C0109A(27, this);

    /* renamed from: g */
    public boolean f46135g = true;

    /* renamed from: h */
    public long f46136h = 0;

    /* renamed from: i */
    public long f46137i = 9205357640488583168L;

    /* renamed from: q */
    public final C0309z f46145q = new C0309z();

    static {
        boolean z8 = AbstractC10858l.f46243a;
        boolean z9 = AbstractC10858l.f46243a;
        InterfaceC10859m interfaceC10859m = C10851e.f46154c;
        if (!z9) {
            if (Build.VERSION.SDK_INT >= 28) {
                interfaceC10859m = C10863q.f46250a;
            } else if (C10851e.f46156e.m17482b()) {
                interfaceC10859m = C10851e.f46155d;
            }
        }
        f46128x = interfaceC10859m;
    }

    public C10849c(InterfaceC10852f interfaceC10852f) {
        this.f46129a = interfaceC10852f;
        interfaceC10852f.mo17519x(false);
        this.f46147s = 0L;
        this.f46148t = 0L;
        this.f46149u = 9205357640488583168L;
    }

    /* renamed from: a */
    public final void m17471a() {
        Outline outline;
        if (this.f46135g) {
            boolean z8 = this.f46150v;
            InterfaceC10852f interfaceC10852f = this.f46129a;
            Outline outline2 = null;
            if (z8 || interfaceC10852f.mo17489F() > 0.0f) {
                C10535k c10535k = this.f46140l;
                if (c10535k != null) {
                    RectF rectF = this.f46151w;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f46151w = rectF;
                    }
                    Path path = c10535k.f44698a;
                    path.computeBounds(rectF, false);
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 > 28 || path.isConvex()) {
                        outline = this.f46134f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f46134f = outline;
                        }
                        if (i8 >= 30) {
                            C10864r.f46251a.m17545a(outline, c10535k);
                        } else {
                            outline.setConvexPath(path);
                        }
                        this.f46142n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f46134f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f46142n = true;
                        outline = null;
                    }
                    this.f46140l = c10535k;
                    if (outline != null) {
                        outline.setAlpha(interfaceC10852f.mo17496a());
                        outline2 = outline;
                    }
                    interfaceC10852f.mo17514s(outline2, AbstractC3487a.m6332g(Math.round(rectF.width()), Math.round(rectF.height())));
                    if (this.f46142n && this.f46150v) {
                        interfaceC10852f.mo17519x(false);
                        interfaceC10852f.mo17503h();
                    } else {
                        interfaceC10852f.mo17519x(this.f46150v);
                    }
                } else {
                    interfaceC10852f.mo17519x(this.f46150v);
                    Outline outline4 = this.f46134f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f46134f = outline4;
                    }
                    Outline outline5 = outline4;
                    long m6335h0 = AbstractC3487a.m6335h0(this.f46148t);
                    long j8 = this.f46136h;
                    long j9 = this.f46137i;
                    long j10 = j9 == 9205357640488583168L ? m6335h0 : j9;
                    outline5.setRoundRect(Math.round(C10333c.m16533f(j8)), Math.round(C10333c.m16534g(j8)), Math.round(C10336f.m16555e(j10) + C10333c.m16533f(j8)), Math.round(C10336f.m16552b(j10) + C10333c.m16534g(j8)), this.f46138j);
                    outline5.setAlpha(interfaceC10852f.mo17496a());
                    interfaceC10852f.mo17514s(outline5, (Math.round(C10336f.m16555e(j10)) << 32) | (Math.round(C10336f.m16552b(j10)) & 4294967295L));
                }
            } else {
                interfaceC10852f.mo17519x(false);
                interfaceC10852f.mo17514s(null, 0L);
            }
        }
        this.f46135g = false;
    }

    /* renamed from: b */
    public final void m17472b() {
        if (this.f46146r && this.f46144p == 0) {
            C0309z c0309z = this.f46145q;
            C10849c c10849c = (C10849c) c0309z.f1003b;
            if (c10849c != null) {
                c10849c.m17475e();
                c0309z.f1003b = null;
            }
            C10812C c10812c = (C10812C) c0309z.f1005d;
            if (c10812c != null) {
                Object[] objArr = c10812c.f46015b;
                long[] jArr = c10812c.f46014a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j8 = jArr[i8];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8 - ((~(i8 - length)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((255 & j8) < 128) {
                                    ((C10849c) objArr[(i8 << 3) + i10]).m17475e();
                                }
                                j8 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            }
                        }
                        if (i8 == length) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                c10812c.m17352b();
            }
            this.f46129a.mo17503h();
        }
    }

    /* renamed from: c */
    public final void m17473c(InterfaceC10545u interfaceC10545u, C10849c c10849c) {
        boolean z8;
        float f8;
        if (this.f46146r) {
            return;
        }
        m17471a();
        InterfaceC10852f interfaceC10852f = this.f46129a;
        if (!interfaceC10852f.mo17508m()) {
            try {
                m17477g();
            } catch (Throwable unused) {
            }
        }
        boolean z9 = interfaceC10852f.mo17489F() > 0.0f;
        if (z9) {
            interfaceC10545u.mo17016r();
        }
        Canvas m17021b = AbstractC10526e.m17021b(interfaceC10545u);
        boolean isHardwareAccelerated = m17021b.isHardwareAccelerated();
        if (!isHardwareAccelerated) {
            m17021b.save();
            long j8 = this.f46147s;
            float f9 = (int) (j8 >> 32);
            float f10 = (int) (j8 & 4294967295L);
            long j9 = this.f46148t;
            float f11 = ((int) (j9 >> 32)) + f9;
            float f12 = ((int) (j9 & 4294967295L)) + f10;
            float mo17496a = interfaceC10852f.mo17496a();
            int mo17493J = interfaceC10852f.mo17493J();
            if (mo17496a < 1.0f || mo17493J != 3 || interfaceC10852f.mo17520y() == 1) {
                C10533i c10533i = this.f46143o;
                if (c10533i == null) {
                    c10533i = AbstractC10513V.m16898h();
                    this.f46143o = c10533i;
                }
                c10533i.m17033c(mo17496a);
                c10533i.m17034d(mo17493J);
                c10533i.m17036f(null);
                m17021b = m17021b;
                f8 = f9;
                m17021b.saveLayer(f8, f10, f11, f12, c10533i.f44692a);
            } else {
                m17021b.save();
                m17021b = m17021b;
                f8 = f9;
            }
            m17021b.translate(f8, f10);
            m17021b.concat(interfaceC10852f.mo17487D());
        }
        boolean z10 = !isHardwareAccelerated && this.f46150v;
        if (z10) {
            interfaceC10545u.mo17011m();
            AbstractC10510S m17474d = m17474d();
            if (m17474d instanceof C10508P) {
                interfaceC10545u.mo16999a(m17474d.mo16879a());
            } else if (m17474d instanceof C10509Q) {
                C10535k c10535k = this.f46141m;
                if (c10535k != null) {
                    c10535k.f44698a.rewind();
                } else {
                    c10535k = AbstractC10513V.m16899i();
                    this.f46141m = c10535k;
                }
                AbstractC10303E.m16450d(c10535k, ((C10509Q) m17474d).f44624a);
                interfaceC10545u.mo17001c(c10535k);
            } else if (m17474d instanceof C10507O) {
                interfaceC10545u.mo17001c(((C10507O) m17474d).f44622a);
            }
        }
        if (c10849c != null) {
            C0309z c0309z = c10849c.f46145q;
            if (!c0309z.f1002a) {
                AbstractC6569A.m11646Y("Only add dependencies during a tracking");
                throw null;
            }
            C10812C c10812c = (C10812C) c0309z.f1005d;
            if (c10812c != null) {
                c10812c.m17351a(this);
            } else if (((C10849c) c0309z.f1003b) != null) {
                int i8 = AbstractC10816G.f46022a;
                C10812C c10812c2 = new C10812C();
                C10849c c10849c2 = (C10849c) c0309z.f1003b;
                AbstractC5444k.m9025e(c10849c2);
                c10812c2.m17351a(c10849c2);
                c10812c2.m17351a(this);
                c0309z.f1005d = c10812c2;
                c0309z.f1003b = null;
            } else {
                c0309z.f1003b = this;
            }
            C10812C c10812c3 = (C10812C) c0309z.f1006e;
            if (c10812c3 != null) {
                z8 = !c10812c3.m17360j(this);
            } else if (((C10849c) c0309z.f1004c) != this) {
                z8 = true;
            } else {
                c0309z.f1004c = null;
                z8 = false;
            }
            if (z8) {
                this.f46144p++;
            }
        }
        interfaceC10852f.mo17515t(interfaceC10545u);
        if (z10) {
            interfaceC10545u.mo17009k();
        }
        if (z9) {
            interfaceC10545u.mo17012n();
        }
        if (isHardwareAccelerated) {
            return;
        }
        m17021b.restore();
    }

    /* renamed from: d */
    public final AbstractC10510S m17474d() {
        AbstractC10510S c10508p;
        AbstractC10510S abstractC10510S = this.f46139k;
        C10535k c10535k = this.f46140l;
        if (abstractC10510S != null) {
            return abstractC10510S;
        }
        if (c10535k != null) {
            C10507O c10507o = new C10507O(c10535k);
            this.f46139k = c10507o;
            return c10507o;
        }
        long m6335h0 = AbstractC3487a.m6335h0(this.f46148t);
        long j8 = this.f46136h;
        long j9 = this.f46137i;
        if (j9 != 9205357640488583168L) {
            m6335h0 = j9;
        }
        float m16533f = C10333c.m16533f(j8);
        float m16534g = C10333c.m16534g(j8);
        float m16555e = C10336f.m16555e(m6335h0) + m16533f;
        float m16552b = C10336f.m16552b(m6335h0) + m16534g;
        float f8 = this.f46138j;
        if (f8 > 0.0f) {
            long m15017b = AbstractC8970b.m15017b(f8, f8);
            long m15017b2 = AbstractC8970b.m15017b(AbstractC10331a.m16523b(m15017b), AbstractC10331a.m16524c(m15017b));
            c10508p = new C10509Q(new C10335e(m16533f, m16534g, m16555e, m16552b, m15017b2, m15017b2, m15017b2, m15017b2));
        } else {
            c10508p = new C10508P(new C10334d(m16533f, m16534g, m16555e, m16552b));
        }
        this.f46139k = c10508p;
        return c10508p;
    }

    /* renamed from: e */
    public final void m17475e() {
        this.f46144p--;
        m17472b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final void m17476f(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m, long j8, InterfaceC5042c interfaceC5042c) {
        if (!C6457l.m11147a(this.f46148t, j8)) {
            this.f46148t = j8;
            long j9 = this.f46147s;
            this.f46129a.mo17517v((int) (j9 >> 32), j8, (int) (j9 & 4294967295L));
            if (this.f46137i == 9205357640488583168L) {
                this.f46135g = true;
                m17471a();
            }
        }
        this.f46130b = interfaceC6447b;
        this.f46131c = enumC6458m;
        this.f46132d = (AbstractC5445l) interfaceC5042c;
        m17477g();
    }

    /* renamed from: g */
    public final void m17477g() {
        C0309z c0309z = this.f46145q;
        c0309z.f1004c = (C10849c) c0309z.f1003b;
        C10812C c10812c = (C10812C) c0309z.f1005d;
        if (c10812c != null && c10812c.m17358h()) {
            C10812C c10812c2 = (C10812C) c0309z.f1006e;
            if (c10812c2 == null) {
                int i8 = AbstractC10816G.f46022a;
                c10812c2 = new C10812C();
                c0309z.f1006e = c10812c2;
            }
            c10812c2.m17359i(c10812c);
            c10812c.m17352b();
        }
        c0309z.f1002a = true;
        this.f46129a.mo17485B(this.f46130b, this.f46131c, this, this.f46133e);
        c0309z.f1002a = false;
        C10849c c10849c = (C10849c) c0309z.f1004c;
        if (c10849c != null) {
            c10849c.m17475e();
        }
        C10812C c10812c3 = (C10812C) c0309z.f1006e;
        if (c10812c3 == null || !c10812c3.m17358h()) {
            return;
        }
        Object[] objArr = c10812c3.f46015b;
        long[] jArr = c10812c3.f46014a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j8 = jArr[i9];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j8) < 128) {
                            ((C10849c) objArr[(i9 << 3) + i11]).m17475e();
                        }
                        j8 >>= 8;
                    }
                    if (i10 != 8) {
                        break;
                    }
                }
                if (i9 == length) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        c10812c3.m17352b();
    }

    /* renamed from: h */
    public final void m17478h(float f8) {
        InterfaceC10852f interfaceC10852f = this.f46129a;
        if (interfaceC10852f.mo17496a() == f8) {
            return;
        }
        interfaceC10852f.mo17498c(f8);
    }

    /* renamed from: i */
    public final void m17479i(long j8, long j9, float f8) {
        if (C10333c.m16530c(this.f46136h, j8) && C10336f.m16551a(this.f46137i, j9) && this.f46138j == f8 && this.f46140l == null) {
            return;
        }
        this.f46139k = null;
        this.f46140l = null;
        this.f46135g = true;
        this.f46142n = false;
        this.f46136h = j8;
        this.f46137i = j9;
        this.f46138j = f8;
        m17471a();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17480j(AbstractC3097c abstractC3097c) {
        C10848b c10848b;
        int i8;
        if (abstractC3097c instanceof C10848b) {
            c10848b = (C10848b) abstractC3097c;
            int i9 = c10848b.f46127r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c10848b.f46127r = i9 - Integer.MIN_VALUE;
                Object obj = c10848b.f46125p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10848b.f46127r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c10848b.f46127r = 1;
                    obj = f46128x.mo17481a(this, c10848b);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return new C10532h((Bitmap) obj);
            }
        }
        c10848b = new C10848b(this, abstractC3097c);
        Object obj2 = c10848b.f46125p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10848b.f46127r;
        if (i8 != 0) {
        }
        return new C10532h((Bitmap) obj2);
    }
}
