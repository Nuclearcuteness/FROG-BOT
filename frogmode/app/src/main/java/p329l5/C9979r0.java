package p329l5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1148q;
import p072I2.C1747s;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p244c1.C6448c;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10526e;
import p359p0.C10524d;
import p359p0.C10532h;
import p359p0.C10535k;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10739a;
import p377r0.C10740b;
import p377r0.C10746h;

/* renamed from: l5.r0 */
/* loaded from: classes3.dex */
public final class C9979r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ long f42688q;

    /* renamed from: r */
    public final /* synthetic */ C9997t0 f42689r;

    /* renamed from: s */
    public final /* synthetic */ int f42690s;

    /* renamed from: t */
    public final /* synthetic */ int f42691t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9979r0(long j8, C9997t0 c9997t0, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42688q = j8;
        this.f42689r = c9997t0;
        this.f42690s = i8;
        this.f42691t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9979r0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9979r0(this.f42688q, this.f42689r, this.f42690s, this.f42691t, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x10df  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x11ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x11b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x11bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x1190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x11aa  */
    /* JADX WARN: Type inference failed for: r0v154, types: [E6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9783V6 c9783v6;
        C10740b c10740b;
        C10740b c10740b2;
        C9783V6 c9783v62;
        C10740b c10740b3;
        C9783V6 c9783v63;
        C10740b c10740b4;
        float f8;
        long j8;
        C10740b c10740b5;
        C9783V6 c9783v64;
        float f9;
        C10740b c10740b6;
        C9783V6 c9783v65;
        int i8;
        long j9;
        C9783V6 c9783v66;
        C10740b c10740b7;
        float f10;
        int i9;
        long j10;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap.Config config;
        C10532h c10532h;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9970q0 c9970q0 = AbstractC9988s0.f42760d;
        long j11 = this.f42688q;
        C10532h c10532h2 = (C10532h) c9970q0.get(new Long(j11));
        if (c10532h2 != null) {
            return c10532h2;
        }
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        int i10 = this.f42690s;
        float f11 = 1.0f;
        int i11 = this.f42691t;
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, config2);
        AbstractC5444k.m9027g(createBitmap, "createBitmap(...)");
        C10524d m16891a = AbstractC10513V.m16891a(new C10532h(createBitmap));
        C10740b c10740b8 = new C10740b();
        C6448c m6328e = AbstractC3487a.m6328e();
        EnumC6458m enumC6458m = EnumC6458m.f25999m;
        float f12 = i10;
        float f13 = i11;
        long m16043J = AbstractC10102f.m16043J(f12, f13);
        C10739a c10739a = c10740b8.f45700m;
        InterfaceC6447b interfaceC6447b = c10739a.f45696a;
        EnumC6458m enumC6458m2 = c10739a.f45697b;
        InterfaceC10545u interfaceC10545u = c10739a.f45698c;
        long j12 = c10739a.f45699d;
        c10739a.f45696a = m6328e;
        c10739a.f45697b = enumC6458m;
        c10739a.f45698c = m16891a;
        c10739a.f45699d = m16043J;
        m16891a.mo17011m();
        C9997t0 c9997t0 = this.f42689r;
        C9783V6 c9783v67 = new C9783V6(c10740b8, c9997t0);
        long j13 = c9783v67.f41486k;
        float f14 = c9783v67.f41478c;
        float f15 = c9783v67.f41480e;
        long j14 = c9783v67.f41487l;
        long j15 = c9783v67.f41489n;
        float f16 = c9783v67.f41479d;
        C1747s c1747s = c9783v67.f41477b;
        long j16 = c9783v67.f41485j;
        Float valueOf = Float.valueOf(0.0f);
        long j17 = c9783v67.f41484i;
        float f17 = f15;
        AbstractC10303E.m16457k(c10740b8, C2792A.m5119z(new C0911j[]{new C0911j(valueOf, new C10548x(j17)), new C0911j(Float.valueOf(0.56f), new C10548x(j16)), new C0911j(Float.valueOf(1.0f), new C10548x(j13))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 126);
        int m3828b = c1747s.m3828b() % 12;
        long j18 = c9783v67.f41490o;
        long j19 = c9783v67.f41488m;
        boolean z8 = c9783v67.f41481f;
        switch (m3828b) {
            case 0:
                long j20 = j14;
                c9783v6 = c9783v67;
                if (c9783v6.f41483h) {
                    c9783v6.m15975j(c10740b8, 46, f16 * 0.5f);
                }
                c9783v6.m15969b(c10740b8, AbstractC10102f.m16042I(c1747s.m3829c(0.28f, 0.72f) * f14, c1747s.m3829c(0.3f, 0.44f) * f16), c1747s.m3829c(0.11f, 0.18f) * f17, c9783v6.f41488m, c9783v6.f41481f ? C9783V6.m15965a(c9783v6, 0.0f, 0.0f, 0.55f) : AbstractC10513V.m16913w(c9783v6.f41490o, j15, c1747s.m3827a()), c1747s.m3827a() < 0.5f ? 4 : 0);
                c10740b = c10740b8;
                int m3828b2 = (c1747s.m3828b() % 2) + 3;
                int i12 = 0;
                while (i12 < m3828b2) {
                    float f18 = i12;
                    long j21 = j20;
                    C10740b c10740b9 = c10740b;
                    C9783V6 c9783v68 = c9783v6;
                    c9783v68.m15973g(c10740b9, AbstractC10303E.m16461o(f18, 0.12f, 0.56f, f16), (0.2f - (f18 * 0.025f)) * f16, AbstractC10513V.m16913w(AbstractC10513V.m16913w(j13, j16, 0.55f), j21, ((f18 / (m3828b2 - 1.0f)) * 0.8f) + 0.2f), (c1747s.m3828b() % 5) + 7);
                    i12++;
                    c10740b = c10740b9;
                    c9783v6 = c9783v68;
                    j20 = j21;
                }
                c9783v63 = c9783v6;
                c10740b4 = c10740b;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                    Canvas m17021b = AbstractC10526e.m17021b(m16891a);
                    String format = String.format("%03d", Arrays.copyOf(new Object[]{Integer.valueOf(c9997t0.f42832b)}, 1));
                    Paint paint = new Paint(1);
                    paint.setTypeface(AbstractC9988s0.f42757a);
                    paint.setTextSize(f13 * 0.25f);
                    paint.setLetterSpacing(-0.03f);
                    float f19 = f12 * 0.06f;
                    float f20 = f13 * 0.935f;
                    float f21 = f12 * 0.016f;
                    paint.setColor(AbstractC10513V.m16884E(c9997t0.f42836f));
                    paint.setAlpha(200);
                    m17021b.drawText(format, f19 - f21, f20, paint);
                    paint.setColor(AbstractC10513V.m16884E(c9997t0.f42835e));
                    paint.setAlpha(200);
                    m17021b.drawText(format, f19 + f21, (f21 * 0.35f) + f20, paint);
                    paint.setColor(-1);
                    paint.setAlpha(255);
                    m17021b.drawText(format, f19, f20, paint);
                    Paint paint2 = new Paint(1);
                    paint2.setTypeface(AbstractC9988s0.f42758b);
                    paint2.setTextSize(f13 * 0.032f);
                    paint2.setLetterSpacing(0.2f);
                    paint2.setColor(-1);
                    paint2.setAlpha(150);
                    m17021b.save();
                    float f22 = f12 * 0.95f;
                    float f23 = f13 * 0.76f;
                    m17021b.rotate(-90.0f, f22, f23);
                    m17021b.drawText(c9997t0.f42838h, f22, f23, paint2);
                    m17021b.restore();
                }
                if (Build.VERSION.SDK_INT < 26) {
                    try {
                        config = Bitmap.Config.HARDWARE;
                        bitmap2 = createBitmap;
                        try {
                            bitmap3 = bitmap2.copy(config, false);
                        } catch (Throwable th) {
                            th = th;
                            bitmap3 = AbstractC4759u.m7903z(th);
                            bitmap = bitmap3 instanceof C0913l ? null : bitmap3;
                            if (bitmap != null) {
                            }
                            AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                            return c10532h;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap2 = createBitmap;
                    }
                    bitmap = bitmap3 instanceof C0913l ? null : bitmap3;
                } else {
                    bitmap2 = createBitmap;
                }
                if (bitmap != null) {
                    bitmap2.recycle();
                    c10532h = new C10532h(bitmap);
                } else {
                    c10532h = new C10532h(bitmap2);
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 1:
                c10740b2 = c10740b8;
                c9783v62 = c9783v67;
                c9783v62.m15974i(c10740b2);
                c9783v63 = c9783v62;
                c10740b4 = c10740b2;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 2:
                c10740b2 = c10740b8;
                c9783v62 = c9783v67;
                c9783v62.m15972e(c10740b2);
                c9783v63 = c9783v62;
                c10740b4 = c10740b2;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 3:
                c10740b2 = c10740b8;
                c9783v62 = c9783v67;
                c9783v62.m15971d(c10740b2);
                c9783v63 = c9783v62;
                c10740b4 = c10740b2;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 4:
                long j22 = j15;
                long j23 = j14;
                c9783v62 = c9783v67;
                if (c9783v62.f41483h) {
                    c9783v62.m15975j(c10740b8, 36, f16 * 0.4f);
                }
                c9783v62.m15969b(c10740b8, AbstractC10102f.m16042I(c1747s.m3829c(0.25f, 0.75f) * f14, c1747s.m3829c(0.2f, 0.32f) * f16), c1747s.m3829c(0.07f, 0.11f) * f17, c9783v62.f41488m, C9783V6.m15965a(c9783v62, 0.0f, 0.15f, 0.8f), 0);
                int i13 = 0;
                while (i13 < 3) {
                    float f24 = i13;
                    int i14 = i13;
                    float m16461o = AbstractC10303E.m16461o(f24, 0.13f, 0.66f, f16);
                    long j24 = j22;
                    long m16913w = AbstractC10513V.m16913w(AbstractC10513V.m16913w(j13, j16, 0.6f), j23, ((f24 / 2.0f) * 0.7f) + 0.3f);
                    float f25 = f16 * 0.16f;
                    float f26 = m16461o - f25;
                    AbstractC10303E.m16457k(c10740b8, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(C10548x.f44720h), new C10548x(C10548x.m17061c(0.16f, j13))), f26, m16461o, 8), AbstractC10102f.m16042I(0.0f, f26), AbstractC10102f.m16043J(f14, f25), 0.0f, null, null, 120);
                    int i15 = (i14 * 3) + 6;
                    int i16 = 0;
                    while (i16 < i15) {
                        float m3827a = ((c1747s.m3827a() + i16) * f14) / i15;
                        float f27 = m16461o;
                        int i17 = i15;
                        float m16461o2 = AbstractC10303E.m16461o(f24, 0.35f, 1.0f, c1747s.m3829c(0.14f, 0.26f) * f16);
                        float f28 = m16461o2 * 0.4f;
                        C10535k m16899i = AbstractC10513V.m16899i();
                        float f29 = f24;
                        int i18 = 0;
                        while (i18 < 3) {
                            float f30 = f27 - m16461o2;
                            float f31 = i18;
                            int i19 = i18;
                            float f32 = (m16461o2 * 0.26f * f31) + f30;
                            int i20 = i16;
                            float f33 = (((0.29f * f31) + 0.42f) * m16461o2) + f30;
                            float m16461o3 = AbstractC10303E.m16461o(f31, 0.33f, 0.34f, f28);
                            m16899i.m17046d(m3827a, f32);
                            m16899i.m17045c(m3827a + m16461o3, f33);
                            m16899i.m17045c(m3827a - m16461o3, f33);
                            m16899i.m17043a();
                            i18 = i19 + 1;
                            i16 = i20;
                            j23 = j23;
                        }
                        AbstractC10303E.m16456j(c10740b8, m16899i, m16913w, null, 60);
                        i16++;
                        m16461o = f27;
                        i15 = i17;
                        f24 = f29;
                        f11 = 1.0f;
                    }
                    float f34 = m16461o;
                    AbstractC10303E.m16458l(c10740b8, m16913w, AbstractC10102f.m16042I(0.0f, f34 - f11), AbstractC10102f.m16043J(f14, (f16 - f34) + f11), 0.0f, null, 0, 120);
                    i13 = i14 + 1;
                    j22 = j24;
                    f11 = 1.0f;
                }
                c10740b2 = c10740b8;
                int i21 = 0;
                while (true) {
                    long j25 = j22;
                    if (i21 >= 10) {
                        c9783v63 = c9783v62;
                        c10740b4 = c10740b2;
                        c9783v63.m15970c(c10740b4);
                        m16891a.mo17009k();
                        c10739a.f45696a = interfaceC6447b;
                        c10739a.f45697b = enumC6458m2;
                        c10739a.f45698c = interfaceC10545u;
                        c10739a.f45699d = j12;
                        if (c9997t0.f42837g) {
                        }
                        if (Build.VERSION.SDK_INT < 26) {
                        }
                        if (bitmap != null) {
                        }
                        AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                        return c10532h;
                    }
                    long m16042I = AbstractC10102f.m16042I(c1747s.m3827a() * f14, c1747s.m3829c(0.62f, 0.95f) * f16);
                    j22 = j25;
                    float f35 = 0.02f * f17;
                    c10740b2.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.7f, j22)), new C10548x(C10548x.f44720h)), m16042I, f35, 8), f35, m16042I);
                    AbstractC10303E.m16451e(c10740b2, c9783v62.f41488m, f17 * 0.004f, m16042I, null, 120);
                    i21++;
                }
                break;
            case 5:
                C10740b c10740b10 = c10740b8;
                C1747s c1747s2 = c1747s;
                float f36 = f14;
                c9783v62 = c9783v67;
                c9783v62.m15975j(c10740b10, 40, f16 * 0.55f);
                float m3829c = c1747s2.m3829c(0.4f, 0.6f) * f36;
                float f37 = 0.82f * f16;
                float m3829c2 = c1747s2.m3829c(0.2f, 0.3f) * f16;
                float m3829c3 = c1747s2.m3829c(0.13f, 0.19f) * f36;
                float m3829c4 = c1747s2.m3829c(0.45f, 0.75f) * m3829c3;
                long m16042I2 = AbstractC10102f.m16042I(m3829c, m3829c2);
                int i22 = 0;
                while (true) {
                    C10740b c10740b11 = c10740b10;
                    long j26 = j16;
                    long j27 = c9783v62.f41488m;
                    if (i22 >= 6) {
                        long j28 = m16042I2;
                        float f38 = f36;
                        float f39 = f17 * 0.16f;
                        c10740b11.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.85f, j27)), new C10548x(C10548x.m17061c(0.3f, j15)), new C10548x(C10548x.f44720h)), j28, f39, 8), f39, j28);
                        c9783v62.m15973g(c10740b11, f37, f16 * 0.07f, AbstractC10513V.m16913w(j26, j14, 0.7f), 8);
                        c10740b3 = c10740b11;
                        float f40 = (f16 * 0.02f) + f37;
                        C10535k m16899i2 = AbstractC10513V.m16899i();
                        float f41 = 2;
                        float f42 = m3829c4 / f41;
                        float f43 = m3829c - f42;
                        m16899i2.m17046d(f43, m3829c2);
                        m16899i2.m17045c(m3829c + f42, m3829c2);
                        float f44 = m3829c3 / f41;
                        m16899i2.m17045c(m3829c + f44, f40);
                        float f45 = m3829c - f44;
                        m16899i2.m17045c(f45, f40);
                        m16899i2.m17043a();
                        AbstractC10303E.m16456j(c10740b3, m16899i2, c9783v62.f41487l, null, 60);
                        c10740b3.mo2897Q(C10548x.m17061c(0.9f, j15), AbstractC10102f.m16042I(f43, m3829c2), AbstractC10102f.m16042I(f45, f40), f17 * 0.004f, (r19 & 16) != 0 ? 0 : 0);
                        int i23 = 0;
                        while (i23 < 2) {
                            float f46 = i23;
                            float f47 = (((f46 * 0.3f) + 0.28f) * (f37 - m3829c2)) + m3829c2;
                            float m16461o4 = AbstractC10303E.m16461o(f46, 0.5f, 1.5f, m3829c3);
                            c10740b3.mo2895M(i23 == 0 ? j15 : c9783v62.f41490o, 0.0f, 180.0f, AbstractC10102f.m16042I(m3829c - m16461o4, f47 - (m16461o4 * 0.16f)), AbstractC10102f.m16043J(m16461o4 * f41, m16461o4 * 0.32f), new C10746h(f17 * 0.006f, 0.0f, 0, 0, 30));
                            i23++;
                        }
                        AbstractC10303E.m16458l(c10740b3, c9783v62.f41487l, AbstractC10102f.m16042I(0.0f, f40), AbstractC10102f.m16043J(f38, f16), 0.0f, null, 0, 120);
                        c10740b2 = c10740b3;
                        c9783v63 = c9783v62;
                        c10740b4 = c10740b2;
                        c9783v63.m15970c(c10740b4);
                        m16891a.mo17009k();
                        c10739a.f45696a = interfaceC6447b;
                        c10739a.f45697b = enumC6458m2;
                        c10739a.f45698c = interfaceC10545u;
                        c10739a.f45699d = j12;
                        if (c9997t0.f42837g) {
                        }
                        if (Build.VERSION.SDK_INT < 26) {
                        }
                        if (bitmap != null) {
                        }
                        AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                        return c10532h;
                    }
                    long j29 = m16042I2;
                    int i24 = i22;
                    double radians = Math.toRadians(((i22 * 24) - 150.0d) + c1747s2.m3829c(-6.0f, 6.0f));
                    C10535k m16899i3 = AbstractC10513V.m16899i();
                    m16899i3.m17046d(C10333c.m16533f(j29), C10333c.m16534g(j29));
                    double d8 = radians - 0.07d;
                    double d9 = 1.2f * f17;
                    float f48 = f36;
                    C1747s c1747s3 = c1747s2;
                    m16899i3.m17045c(C10333c.m16533f(j29) + ((float) (Math.cos(d8) * d9)), C10333c.m16534g(j29) + ((float) (Math.sin(d8) * d9)));
                    double d10 = radians + 0.07d;
                    m16899i3.m17045c(((float) (Math.cos(d10) * d9)) + C10333c.m16533f(j29), C10333c.m16534g(j29) + ((float) (Math.sin(d10) * d9)));
                    m16899i3.m17043a();
                    AbstractC10303E.m16456j(c10740b11, m16899i3, C10548x.m17061c((c1747s3.m3827a() * 0.07f) + 0.05f, j27), null, 60);
                    i22 = i24 + 1;
                    c10740b10 = c10740b11;
                    m16042I2 = j29;
                    j16 = j26;
                    c1747s2 = c1747s3;
                    f36 = f48;
                }
                break;
            case 6:
                long j30 = j14;
                c9783v6 = c9783v67;
                c9783v6.m15969b(c10740b8, AbstractC10102f.m16042I(c1747s.m3829c(0.3f, 0.7f) * f14, c1747s.m3829c(0.46f, 0.58f) * f16), c1747s.m3829c(0.17f, 0.24f) * f17, c9783v6.f41488m, z8 ? C9783V6.m15965a(c9783v6, 0.0f, 0.0f, 0.5f) : AbstractC10513V.m16913w(j18, j15, c1747s.m3827a() * 0.5f), 5);
                c10740b = c10740b8;
                for (int i25 = 0; i25 < 4; i25++) {
                    long m16042I3 = AbstractC10102f.m16042I(c1747s.m3829c(0.1f, 0.9f) * f14, c1747s.m3829c(0.12f, 0.34f) * f16);
                    float m3829c5 = c1747s.m3829c(0.012f, 0.022f) * f17;
                    float f49 = m3829c5 * 0.5f;
                    float f50 = f17 * 0.003f;
                    c10740b.mo2897Q(C10548x.m17061c(0.7f, j19), AbstractC10102f.m16042I(C10333c.m16533f(m16042I3) - m3829c5, C10333c.m16534g(m16042I3) - f49), m16042I3, f50, (r19 & 16) != 0 ? 0 : 0);
                    c10740b.mo2897Q(C10548x.m17061c(0.7f, j19), m16042I3, AbstractC10102f.m16042I(C10333c.m16533f(m16042I3) + m3829c5, C10333c.m16534g(m16042I3) - f49), f50, (r19 & 16) != 0 ? 0 : 0);
                }
                int i26 = 0;
                while (i26 < 3) {
                    float f51 = i26;
                    float m16461o5 = AbstractC10303E.m16461o(f51, 0.12f, 0.66f, f16);
                    long j31 = j30;
                    long m16913w2 = AbstractC10513V.m16913w(AbstractC10513V.m16913w(j13, j16, 0.5f), j31, ((f51 / 2.0f) * 0.75f) + 0.25f);
                    C10535k m16899i4 = AbstractC10513V.m16899i();
                    m16899i4.m17046d(0.0f, f16);
                    m16899i4.m17045c(0.0f, m16461o5);
                    float f52 = 0.0f;
                    while (f52 < f14) {
                        float m3829c6 = c1747s.m3829c(0.08f, 0.22f) * f14;
                        float m3829c7 = c1747s.m3827a() < 0.55f ? m16461o5 - ((1.0f - (f51 * 0.2f)) * (c1747s.m3829c(0.08f, 0.2f) * f16)) : (c1747s.m3829c(0.0f, 0.02f) * f16) + m16461o5;
                        m16899i4.m17045c((m3829c6 * 0.12f) + f52, m3829c7);
                        f52 += m3829c6;
                        m16899i4.m17045c(f52, m3829c7);
                    }
                    m16899i4.m17045c(f14, f16);
                    m16899i4.m17043a();
                    AbstractC10303E.m16456j(c10740b, m16899i4, m16913w2, null, 60);
                    i26++;
                    j30 = j31;
                }
                c9783v63 = c9783v6;
                c10740b4 = c10740b;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 7:
                C10740b c10740b12 = c10740b8;
                C1747s c1747s4 = c1747s;
                c9783v6 = c9783v67;
                long m16042I4 = AbstractC10102f.m16042I(f14 * 0.5f, 0.42f * f16);
                float f53 = f17 * 0.5f;
                c10740b12.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.9f, j13)), new C10548x(C10548x.f44720h)), m16042I4, f53, 8), f53, m16042I4);
                C10746h c10746h = new C10746h(f17 * 0.004f, 0.0f, 0, 0, 30);
                int i27 = 0;
                while (i27 < 4) {
                    float f54 = i27;
                    float f55 = f17;
                    float m16461o6 = AbstractC10303E.m16461o(f54, 0.075f, 0.1f, f55);
                    C10740b c10740b13 = c10740b12;
                    long j32 = m16042I4;
                    AbstractC10303E.m16451e(c10740b13, C10548x.m17061c(0.55f - (f54 * 0.1f), j19), m16461o6, j32, c10746h, 104);
                    long j33 = j32;
                    if (i27 % 2 == 1) {
                        int i28 = 0;
                        while (i28 < 60) {
                            C1747s c1747s5 = c1747s4;
                            double radians2 = Math.toRadians(i28 * 6.0d);
                            float f56 = i28 % 5 == 0 ? f55 * 0.022f : 0.01f * f55;
                            long j34 = j33;
                            long m17061c = C10548x.m17061c(0.5f, j19);
                            double d11 = m16461o6;
                            long m16042I5 = AbstractC10102f.m16042I(C10333c.m16533f(j34) + ((float) (Math.cos(radians2) * d11)), C10333c.m16534g(j34) + ((float) (Math.sin(radians2) * d11)));
                            double d12 = m16461o6 + f56;
                            c10740b13.mo2897Q(m17061c, m16042I5, AbstractC10102f.m16042I(C10333c.m16533f(j34) + ((float) (Math.cos(radians2) * d12)), C10333c.m16534g(j34) + ((float) (Math.sin(radians2) * d12))), f55 * 0.0025f, (r19 & 16) != 0 ? 0 : 0);
                            i28++;
                            c1747s4 = c1747s5;
                            i27 = i27;
                            j33 = j34;
                        }
                    }
                    long j35 = j33;
                    i27++;
                    c10740b12 = c10740b13;
                    c1747s4 = c1747s4;
                    m16042I4 = j35;
                    f17 = f55;
                }
                C10740b c10740b14 = c10740b12;
                float f57 = f17;
                long j36 = m16042I4;
                C1747s c1747s6 = c1747s4;
                int m3828b3 = (c1747s6.m3828b() % 4) + 3;
                float m3829c8 = c1747s6.m3829c(0.0f, 360.0f);
                float f58 = f57 * 0.2f;
                AbstractC10303E.m16456j(c10740b14, C9783V6.m15967h(m3828b3, m3829c8, j36, f58, 0.0f), C10548x.m17061c(0.16f, j15), null, 60);
                AbstractC10303E.m16456j(c10740b14, C9783V6.m15967h(m3828b3, m3829c8, j36, f58, 0.0f), c9783v6.f41489n, new C10746h(f57 * 0.006f, 0.0f, 0, 0, 30), 52);
                c10740b = c10740b14;
                AbstractC10303E.m16456j(c10740b, C9783V6.m15967h(m3828b3, m3829c8, j36, f57 * 0.12f, 180.0f / m3828b3), C10548x.m17061c(0.85f, j18), new C10746h(f57 * 0.005f, 0.0f, 0, 0, 30), 52);
                AbstractC10303E.m16451e(c10740b, c9783v6.f41488m, f57 * 0.018f, j36, null, 120);
                float m3829c9 = c1747s6.m3829c(0.0f, 360.0f);
                float m3829c10 = c1747s6.m3829c(40.0f, 110.0f);
                float f59 = f57 * 0.29f;
                long m16042I6 = AbstractC10102f.m16042I(C10333c.m16533f(j36) - f59, C10333c.m16534g(j36) - f59);
                float f60 = f57 * 0.58f;
                c10740b.mo2895M(c9783v6.f41489n, m3829c9, m3829c10, m16042I6, AbstractC10102f.m16043J(f60, f60), new C10746h(f57 * 0.014f, 0.0f, 0, 0, 30));
                float m3829c11 = c1747s6.m3829c(0.0f, 360.0f);
                float m3829c12 = c1747s6.m3829c(30.0f, 80.0f);
                float f61 = f57 * 0.325f;
                long m16042I7 = AbstractC10102f.m16042I(C10333c.m16533f(j36) - f61, C10333c.m16534g(j36) - f61);
                float f62 = f57 * 0.65f;
                c10740b.mo2895M(c9783v6.f41490o, m3829c11, m3829c12, m16042I7, AbstractC10102f.m16043J(f62, f62), new C10746h(f57 * 0.008f, 0.0f, 0, 0, 30));
                float f63 = f57 * 0.002f;
                c10740b.mo2897Q(C10548x.m17061c(0.25f, j19), AbstractC10102f.m16042I(0.0f, C10333c.m16534g(j36)), AbstractC10102f.m16042I(f14, C10333c.m16534g(j36)), f63, (r19 & 16) != 0 ? 0 : 0);
                c10740b.mo2897Q(C10548x.m17061c(0.25f, j19), AbstractC10102f.m16042I(C10333c.m16533f(j36), 0.0f), AbstractC10102f.m16042I(C10333c.m16533f(j36), f16), f63, (r19 & 16) != 0 ? 0 : 0);
                float f64 = f57 * 0.016f;
                for (int i29 = 0; i29 < 3; i29++) {
                    for (int i30 = 0; i30 < 10; i30++) {
                        if (c1747s6.m3827a() < 0.55f) {
                            AbstractC10303E.m16458l(c10740b, C10548x.m17061c(0.55f, j19), AbstractC10102f.m16042I((i30 * f64 * 1.35f) + (f14 * 0.08f), (i29 * f64 * 1.35f) + (f16 * 0.8f)), AbstractC10102f.m16043J(f64, f64), 0.0f, null, 0, 120);
                        }
                    }
                }
                c9783v63 = c9783v6;
                c10740b4 = c10740b;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 8:
                float m3829c13 = c1747s.m3829c(0.54f, 0.62f) * f16;
                float f65 = f14 * 0.5f;
                if (c9783v67.f41483h) {
                    c9783v67.m15975j(c10740b8, 30, m3829c13 * 0.8f);
                }
                long m16042I8 = AbstractC10102f.m16042I(f65, m3829c13 - (0.05f * f17));
                float m3829c14 = c1747s.m3829c(0.17f, 0.23f) * f17;
                long m16913w3 = z8 ? j19 : AbstractC10513V.m16913w(j19, j18, 0.25f);
                if (z8) {
                    f8 = 0.0f;
                    j8 = C9783V6.m15965a(c9783v67, 0.0f, 0.0f, 0.45f);
                } else {
                    f8 = 0.0f;
                    j8 = j18;
                }
                c9783v67.m15969b(c10740b8, m16042I8, m3829c14, m16913w3, j8, 6);
                c9783v62 = c9783v67;
                c10740b3 = c10740b8;
                int i31 = 0;
                while (i31 < 2) {
                    C10535k m16899i5 = AbstractC10513V.m16899i();
                    m16899i5.m17046d(f8, m3829c13);
                    int i32 = 0;
                    while (true) {
                        m16899i5.m17045c((i32 * f14) / 8, m3829c13 - ((1.0f - (i31 * 0.35f)) * (f16 * (i32 % 2 == 1 ? c1747s.m3829c(0.07f, 0.17f) : c1747s.m3829c(f8, 0.04f)))));
                        if (i32 != 8) {
                            i32++;
                            f8 = 0.0f;
                        } else {
                            m16899i5.m17045c(f14, m3829c13);
                            m16899i5.m17043a();
                            int i33 = i31;
                            AbstractC10303E.m16456j(c10740b3, m16899i5, c9783v62.f41487l, null, 60);
                            AbstractC10303E.m16456j(c10740b3, m16899i5, C10548x.m17061c(0.75f, i33 == 0 ? j15 : j19), new C10746h(f17 * 0.004f, 0.0f, 0, 0, 30), 52);
                            i31 = i33 + 1;
                            f8 = 0.0f;
                        }
                    }
                }
                float f66 = f16 - m3829c13;
                AbstractC10303E.m16457k(c10740b3, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(AbstractC10513V.m16913w(j14, j15, 0.12f)), new C10548x(j14)), m3829c13, f16, 8), AbstractC10102f.m16042I(0.0f, m3829c13), AbstractC10102f.m16043J(f14, f66), 0.0f, null, null, 120);
                for (int i34 = 1; i34 < 10; i34++) {
                    float f67 = i34 / 9.0f;
                    float f68 = (f66 * f67 * f67) + m3829c13;
                    c10740b3.mo2897Q(C10548x.m17061c((f67 * 0.5f) + 0.25f, j15), AbstractC10102f.m16042I(0.0f, f68), AbstractC10102f.m16042I(f14, f68), f17 * 0.003f, (r19 & 16) != 0 ? 0 : 0);
                }
                for (int i35 = -9; i35 < 10; i35++) {
                    float f69 = i35 * f14;
                    c10740b3.mo2897Q(C10548x.m17061c(0.5f, j15), AbstractC10102f.m16042I((f69 * 0.04f) + f65, m3829c13), AbstractC10102f.m16042I((f69 * 0.36f) + f65, f16), f17 * 0.003f, (r19 & 16) != 0 ? 0 : 0);
                }
                c10740b3.mo2897Q(c9783v62.f41488m, AbstractC10102f.m16042I(0.0f, m3829c13), AbstractC10102f.m16042I(f14, m3829c13), f17 * 0.004f, (r19 & 16) != 0 ? 0 : 0);
                c10740b2 = c10740b3;
                c9783v63 = c9783v62;
                c10740b4 = c10740b2;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 9:
                C10740b c10740b15 = c10740b8;
                float f70 = f16;
                C9783V6 c9783v69 = c9783v67;
                c9783v69.m15975j(c10740b15, 60, f70 * 0.7f);
                float f71 = 0.011f * f17;
                int i36 = 0;
                while (i36 < 3) {
                    if (i36 == 0) {
                        f9 = f71;
                        c10740b6 = c10740b15;
                        c9783v65 = c9783v69;
                        i8 = i36;
                        j9 = j15;
                    } else if (i36 != 1) {
                        f9 = f71;
                        c10740b6 = c10740b15;
                        c9783v65 = c9783v69;
                        i8 = i36;
                        j9 = j18;
                    } else {
                        f9 = f71;
                        c10740b6 = c10740b15;
                        c9783v65 = c9783v69;
                        j9 = j19;
                        i8 = i36;
                    }
                    float m3829c15 = c1747s.m3829c(0.3f, 0.5f) * f70;
                    float m3829c16 = c1747s.m3829c(0.03f, 0.08f) * f70;
                    float m3829c17 = c1747s.m3829c(2.0f, 5.0f);
                    float m3829c18 = c1747s.m3829c(0.0f, 6.28f);
                    float f72 = f9;
                    float f73 = f70;
                    float m3829c19 = c1747s.m3829c(5.0f, 11.0f);
                    float m3829c20 = c1747s.m3829c(0.0f, 6.28f);
                    float m3829c21 = c1747s.m3829c(0.16f, 0.3f) * f73;
                    float f74 = 0.0f;
                    while (f74 <= f14) {
                        float f75 = f74 / f14;
                        float f76 = m3829c20;
                        float f77 = m3829c19;
                        float sin = (((float) Math.sin((f75 * m3829c17) + m3829c18)) * m3829c16) + m3829c15;
                        float m16461o7 = AbstractC10303E.m16461o((float) Math.sin((f75 * f77) + f76), 0.45f, 0.55f, m3829c21);
                        long j37 = C10548x.f44720h;
                        float f78 = m3829c21;
                        long j38 = j19;
                        List m2345h0 = AbstractC1148q.m2345h0(new C10548x(j37), new C10548x(C10548x.m17061c(0.42f, j9)), new C10548x(j37));
                        float f79 = sin - m16461o7;
                        float f80 = (m16461o7 * 0.15f) + sin;
                        c10740b6.mo2892E(C2792A.m5118y(m2345h0, f79, f80, 8), AbstractC10102f.m16042I(f74, f79), AbstractC10102f.m16042I(f74, f80), f72 * 1.15f, (r17 & 64) != 0 ? 1.0f : 0.0f);
                        f74 += f72;
                        m3829c19 = f77;
                        m3829c20 = f76;
                        m3829c21 = f78;
                        j15 = j15;
                        j19 = j38;
                    }
                    i36 = i8 + 1;
                    c10740b15 = c10740b6;
                    f71 = f72;
                    f70 = f73;
                    c9783v69 = c9783v65;
                }
                C9783V6 c9783v610 = c9783v69;
                float f81 = f70;
                c10740b5 = c10740b15;
                c9783v610.m15973g(c10740b5, f81 * 0.78f, f81 * 0.14f, AbstractC10513V.m16913w(j16, j14, 0.75f), 9);
                c9783v64 = c9783v610;
                c9783v64.m15973g(c10740b5, f81 * 0.9f, f81 * 0.1f, c9783v610.f41487l, 7);
                c9783v66 = c9783v64;
                c10740b7 = c10740b5;
                c10740b4 = c10740b7;
                c9783v63 = c9783v66;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            case 10:
                C10740b c10740b16 = c10740b8;
                c9783v66 = c9783v67;
                long m16042I9 = AbstractC10102f.m16042I(f14 * 0.5f, f16 * 0.43f);
                c9783v66.m15975j(c10740b16, 24, f16 * 0.3f);
                int i37 = 0;
                while (i37 < 10) {
                    float f82 = i37;
                    float f83 = (0.74f - (0.068f * f82)) * f17;
                    int i38 = i37 % 3;
                    if (i38 == 0) {
                        f10 = f82;
                        i9 = i37;
                        j10 = j19;
                    } else if (i38 != 1) {
                        f10 = f82;
                        i9 = i37;
                        j10 = j18;
                    } else {
                        f10 = f82;
                        i9 = i37;
                        j10 = j15;
                    }
                    C6491A c6491a = c10740b16.f45701n;
                    long j39 = j18;
                    float f84 = f10;
                    long m11270B = c6491a.m11270B();
                    c6491a.m11306w().mo17011m();
                    try {
                        C10740b c10740b17 = c10740b16;
                        ((C0307x) c6491a.f26214n).m721M((8.0f * f84) + 45.0f, m16042I9);
                        float f85 = f83 / 2;
                        AbstractC10303E.m16458l(c10740b17, C10548x.m17061c((f84 * 0.045f) + 0.1f, j10), AbstractC10102f.m16042I(C10333c.m16533f(m16042I9) - f85, C10333c.m16534g(m16042I9) - f85), AbstractC10102f.m16043J(f83, f83), 0.0f, new C10746h(f17 * 0.007f, 0.0f, 0, 0, 30), 0, 104);
                        c10740b16 = c10740b17;
                        c6491a.m11306w().mo17009k();
                        c6491a.m11287X(m11270B);
                        i37 = i9 + 1;
                        j18 = j39;
                    } catch (Throwable th3) {
                        AbstractC10303E.m16438B(c6491a, m11270B);
                        throw th3;
                    }
                }
                float f86 = f17 * 0.16f;
                c10740b16.mo2894J(C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(j19), new C10548x(C10548x.m17061c(0.45f, j15)), new C10548x(C10548x.f44720h)), m16042I9, f86, 8), f86, m16042I9);
                float f87 = f16 * 0.84f;
                C10740b c10740b18 = c10740b16;
                AbstractC10303E.m16458l(c10740b18, c9783v66.f41487l, AbstractC10102f.m16042I(0.0f, f87), AbstractC10102f.m16043J(f14, f16 - f87), 0.0f, null, 0, 120);
                for (int i39 = -6; i39 < 7; i39++) {
                    float f88 = i39 * f14;
                    c10740b18.mo2897Q(C10548x.m17061c(0.3f, j15), AbstractC10102f.m16042I((f88 * 0.02f) + C10333c.m16533f(m16042I9), f87), AbstractC10102f.m16042I((f88 * 0.2f) + C10333c.m16533f(m16042I9), f16), f17 * 0.003f, (r19 & 16) != 0 ? 0 : 0);
                }
                float f89 = f16 * 0.07f;
                AbstractC10303E.m16458l(c10740b18, c9783v66.f41487l, AbstractC10102f.m16042I(C10333c.m16533f(m16042I9) - (0.13f * f89), f87 - f89), AbstractC10102f.m16043J(0.26f * f89, f89), 0.0f, null, 0, 120);
                AbstractC10303E.m16451e(c10740b18, c9783v66.f41487l, f89 * 0.17f, AbstractC10102f.m16042I(C10333c.m16533f(m16042I9), f87 - (f89 * 1.12f)), null, 120);
                c10740b7 = c10740b18;
                c10740b4 = c10740b7;
                c9783v63 = c9783v66;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
            default:
                AbstractC10303E.m16457k(c10740b8, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(j17), new C10548x(AbstractC10513V.m16913w(j16, j14, 0.3f)), new C10548x(C10548x.m17061c(0.7f, j13))), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 126);
                long m16913w4 = AbstractC10513V.m16913w(j16, j14, 0.55f);
                for (int i40 = 0; i40 < 9; i40++) {
                    AbstractC10303E.m16451e(c10740b8, C10548x.m17061c(0.92f, m16913w4), c1747s.m3829c(0.1f, 0.2f) * f17, AbstractC10102f.m16042I(c1747s.m3827a() * f14, c1747s.m3829c(0.08f, 0.3f) * f16), null, 120);
                }
                for (int i41 = 0; i41 < 5; i41++) {
                    AbstractC10303E.m16451e(c10740b8, C10548x.m17061c(0.5f, AbstractC10513V.m16913w(m16913w4, j13, 0.25f)), c1747s.m3829c(0.06f, 0.12f) * f17, AbstractC10102f.m16042I(c1747s.m3827a() * f14, c1747s.m3829c(0.22f, 0.36f) * f16), null, 120);
                }
                float m3829c22 = c1747s.m3829c(0.3f, 0.7f) * f14;
                C9783V6.m15968k(c10740b8, c9783v67, m3829c22, f16 * 0.3f, f16 * 0.8f, f17 * 0.008f);
                C9783V6.m15968k(c10740b8, c9783v67, (c1747s.m3829c(-0.08f, 0.08f) * f14) + m3829c22, f16 * 0.45f, f16 * 0.66f, f17 * 0.004f);
                for (int i42 = 0; i42 < 70; i42++) {
                    long m16042I10 = AbstractC10102f.m16042I(c1747s.m3827a() * f14, c1747s.m3827a() * f16);
                    c10740b8.mo2897Q(C10548x.m17061c(0.16f, j19), m16042I10, AbstractC10102f.m16042I(C10333c.m16533f(m16042I10) - (f17 * 0.012f), (f17 * 0.045f) + C10333c.m16534g(m16042I10)), f17 * 0.002f, (r19 & 16) != 0 ? 0 : 0);
                }
                c10740b5 = c10740b8;
                c9783v64 = c9783v67;
                c9783v64.m15973g(c10740b5, f16 * 0.84f, f16 * 0.1f, c9783v67.f41487l, 9);
                c9783v66 = c9783v64;
                c10740b7 = c10740b5;
                c10740b4 = c10740b7;
                c9783v63 = c9783v66;
                c9783v63.m15970c(c10740b4);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m2;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j12;
                if (c9997t0.f42837g) {
                }
                if (Build.VERSION.SDK_INT < 26) {
                }
                if (bitmap != null) {
                }
                AbstractC9988s0.f42760d.put(new Long(j11), c10532h);
                return c10532h;
        }
    }
}
