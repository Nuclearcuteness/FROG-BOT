package p070I0;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.p231ui.focus.C6094b;
import java.security.SecureRandom;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p091K4.C2471i9;
import p091K4.C2699z;
import p096L0.AbstractC2780g;
import p096L0.AbstractC2781h;
import p096L0.C2778e;
import p150R4.C3858a0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5442i;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p251d.C6786J;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p342n0.C10246e;
import p342n0.C10263v;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;
import p342n0.InterfaceC10254m;
import p384s.C10812C;

/* renamed from: I0.q */
/* loaded from: classes.dex */
public final /* synthetic */ class C1633q extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ int f5697u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1633q(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f5697u = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        ContentCaptureSession m5076a;
        C10812C c10812c;
        long j8;
        long j9;
        char c6;
        C10812C c10812c2;
        Object[] objArr;
        long[] jArr;
        C10812C c10812c3;
        Object[] objArr2;
        long j10;
        long[] jArr2;
        C5707d c5707d;
        C5707d c5707d2;
        long[] jArr3;
        long j11;
        int i8;
        C5707d c5707d3;
        Object[] objArr3;
        C10812C c10812c4;
        Object[] objArr4;
        long j12;
        C5707d c5707d4;
        C5707d c5707d5;
        C10812C c10812c5;
        Object[] objArr5;
        int i9;
        switch (this.f5697u) {
            case 0:
                View view = (View) this.f22094n;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    AbstractC2781h.m5077a(view, 1);
                }
                if (i10 < 29 || (m5076a = AbstractC2780g.m5076a(view)) == null) {
                    return null;
                }
                return new C2778e(m5076a, view);
            case 1:
                C1660z c1660z = (C1660z) this.f22094n;
                if (c1660z.isFocused() || c1660z.hasFocus()) {
                    c1660z.clearFocus();
                }
                return C0900B.f3255a;
            case 2:
                return ((C1660z) this.f22094n).m3574A();
            case 3:
                ((C2699z) this.f22094n).getClass();
                SecureRandom secureRandom = new SecureRandom();
                StringBuilder sb = new StringBuilder(10);
                for (int i11 = 0; i11 < 10; i11++) {
                    sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(secureRandom.nextInt(62)));
                }
                return sb.toString();
            case 4:
                ((C2471i9) this.f22094n).getClass();
                return Long.valueOf(System.nanoTime() / 1000000);
            case 5:
                ((C6786J) this.f22094n).m12115e();
                return C0900B.f3255a;
            case 6:
                ((C6786J) this.f22094n).m12115e();
                return C0900B.f3255a;
            case 7:
                C10246e c10246e = (C10246e) this.f22094n;
                C10812C c10812c6 = c10246e.f43694e;
                Object[] objArr6 = c10812c6.f46015b;
                long[] jArr4 = c10812c6.f46014a;
                int length = jArr4.length - 2;
                char c8 = 7;
                long j13 = -9187201950435737472L;
                C10812C c10812c7 = c10246e.f43692c;
                if (length >= 0) {
                    int i12 = 0;
                    j9 = 255;
                    while (true) {
                        long j14 = jArr4[i12];
                        int i13 = i12;
                        if ((((~j14) << c8) & j14 & j13) != j13) {
                            int i14 = 8 - ((~(i13 - length)) >>> 31);
                            int i15 = 0;
                            while (i15 < i14) {
                                if ((j14 & 255) < 128) {
                                    AbstractC7737p abstractC7737p = (AbstractC7737p) ((InterfaceC10254m) objArr6[(i13 << 3) + i15]);
                                    j12 = j13;
                                    AbstractC7737p abstractC7737p2 = abstractC7737p.f31625m;
                                    if (abstractC7737p2.f31637y) {
                                        C5707d c5707d6 = null;
                                        while (abstractC7737p2 != null) {
                                            if (abstractC7737p2 instanceof C10263v) {
                                                c10812c7.m17351a((C10263v) abstractC7737p2);
                                            } else if ((abstractC7737p2.f31627o & 1024) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                                                AbstractC7737p abstractC7737p3 = ((AbstractC1398o) abstractC7737p2).f4900A;
                                                c10812c5 = c10812c6;
                                                int i16 = 0;
                                                while (abstractC7737p3 != null) {
                                                    Object[] objArr7 = objArr6;
                                                    if ((abstractC7737p3.f31627o & 1024) != 0) {
                                                        i16++;
                                                        if (i16 == 1) {
                                                            abstractC7737p2 = abstractC7737p3;
                                                        } else {
                                                            if (c5707d6 == null) {
                                                                i9 = i16;
                                                                c5707d6 = new C5707d(new AbstractC7737p[16]);
                                                            } else {
                                                                i9 = i16;
                                                            }
                                                            if (abstractC7737p2 != null) {
                                                                c5707d6.m9502b(abstractC7737p2);
                                                                abstractC7737p2 = null;
                                                            }
                                                            c5707d6.m9502b(abstractC7737p3);
                                                            i16 = i9;
                                                        }
                                                    }
                                                    abstractC7737p3 = abstractC7737p3.f31630r;
                                                    objArr6 = objArr7;
                                                }
                                                objArr5 = objArr6;
                                                if (i16 == 1) {
                                                    c10812c6 = c10812c5;
                                                    objArr6 = objArr5;
                                                }
                                                abstractC7737p2 = AbstractC1382g.m3003d(c5707d6);
                                                c10812c6 = c10812c5;
                                                objArr6 = objArr5;
                                            }
                                            c10812c5 = c10812c6;
                                            objArr5 = objArr6;
                                            abstractC7737p2 = AbstractC1382g.m3003d(c5707d6);
                                            c10812c6 = c10812c5;
                                            objArr6 = objArr5;
                                        }
                                        c10812c4 = c10812c6;
                                        objArr4 = objArr6;
                                        AbstractC7737p abstractC7737p4 = abstractC7737p.f31625m;
                                        if (!abstractC7737p4.f31637y) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        C5707d c5707d7 = new C5707d(new AbstractC7737p[16]);
                                        AbstractC7737p abstractC7737p5 = abstractC7737p4.f31630r;
                                        if (abstractC7737p5 == null) {
                                            AbstractC1382g.m3000a(c5707d7, abstractC7737p4);
                                        } else {
                                            c5707d7.m9502b(abstractC7737p5);
                                        }
                                        while (c5707d7.m9512l()) {
                                            AbstractC7737p abstractC7737p6 = (AbstractC7737p) c5707d7.m9514n(c5707d7.f22632o - 1);
                                            if ((abstractC7737p6.f31628p & 1024) == 0) {
                                                AbstractC1382g.m3000a(c5707d7, abstractC7737p6);
                                            } else {
                                                while (true) {
                                                    if (abstractC7737p6 == null) {
                                                        break;
                                                    }
                                                    if ((abstractC7737p6.f31627o & 1024) != 0) {
                                                        C5707d c5707d8 = null;
                                                        while (abstractC7737p6 != null) {
                                                            if (abstractC7737p6 instanceof C10263v) {
                                                                c10812c7.m17351a((C10263v) abstractC7737p6);
                                                            } else if ((abstractC7737p6.f31627o & 1024) != 0 && (abstractC7737p6 instanceof AbstractC1398o)) {
                                                                AbstractC7737p abstractC7737p7 = ((AbstractC1398o) abstractC7737p6).f4900A;
                                                                int i17 = 0;
                                                                while (abstractC7737p7 != null) {
                                                                    if ((abstractC7737p7.f31627o & 1024) != 0) {
                                                                        i17++;
                                                                        if (i17 == 1) {
                                                                            c5707d5 = c5707d7;
                                                                            abstractC7737p6 = abstractC7737p7;
                                                                        } else {
                                                                            if (c5707d8 == null) {
                                                                                c5707d5 = c5707d7;
                                                                                c5707d8 = new C5707d(new AbstractC7737p[16]);
                                                                            } else {
                                                                                c5707d5 = c5707d7;
                                                                            }
                                                                            if (abstractC7737p6 != null) {
                                                                                c5707d8.m9502b(abstractC7737p6);
                                                                                abstractC7737p6 = null;
                                                                            }
                                                                            c5707d8.m9502b(abstractC7737p7);
                                                                        }
                                                                    } else {
                                                                        c5707d5 = c5707d7;
                                                                    }
                                                                    abstractC7737p7 = abstractC7737p7.f31630r;
                                                                    c5707d7 = c5707d5;
                                                                }
                                                                c5707d4 = c5707d7;
                                                                if (i17 == 1) {
                                                                    c5707d7 = c5707d4;
                                                                }
                                                                abstractC7737p6 = AbstractC1382g.m3003d(c5707d8);
                                                                c5707d7 = c5707d4;
                                                            }
                                                            c5707d4 = c5707d7;
                                                            abstractC7737p6 = AbstractC1382g.m3003d(c5707d8);
                                                            c5707d7 = c5707d4;
                                                        }
                                                    } else {
                                                        abstractC7737p6 = abstractC7737p6.f31630r;
                                                        c5707d7 = c5707d7;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c10812c4 = c10812c6;
                                        objArr4 = objArr6;
                                    }
                                } else {
                                    c10812c4 = c10812c6;
                                    objArr4 = objArr6;
                                    j12 = j13;
                                }
                                j14 >>= 8;
                                i15++;
                                j13 = j12;
                                c10812c6 = c10812c4;
                                objArr6 = objArr4;
                            }
                            c10812c = c10812c6;
                            objArr3 = objArr6;
                            j8 = j13;
                            c6 = 7;
                            if (i14 != 8) {
                            }
                        } else {
                            c10812c = c10812c6;
                            objArr3 = objArr6;
                            j8 = j13;
                            c6 = 7;
                        }
                        if (i13 != length) {
                            i12 = i13 + 1;
                            j13 = j8;
                            c10812c6 = c10812c;
                            objArr6 = objArr3;
                            c8 = 7;
                        }
                    }
                } else {
                    c10812c = c10812c6;
                    j8 = -9187201950435737472L;
                    j9 = 255;
                    c6 = 7;
                }
                c10812c.m17352b();
                C10812C c10812c8 = c10246e.f43693d;
                Object[] objArr8 = c10812c8.f46015b;
                long[] jArr5 = c10812c8.f46014a;
                int length2 = jArr5.length - 2;
                C10812C c10812c9 = c10246e.f43695f;
                if (length2 >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j15 = jArr5[i18];
                        if ((((~j15) << c6) & j15 & j8) != j8) {
                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                            int i20 = 0;
                            while (i20 < i19) {
                                if ((j15 & j9) < 128) {
                                    InterfaceC10244c interfaceC10244c = (InterfaceC10244c) objArr8[(i18 << 3) + i20];
                                    AbstractC7737p abstractC7737p8 = (AbstractC7737p) interfaceC10244c;
                                    c10812c3 = c10812c8;
                                    AbstractC7737p abstractC7737p9 = abstractC7737p8.f31625m;
                                    objArr2 = objArr8;
                                    boolean z8 = abstractC7737p9.f31637y;
                                    EnumC10262u enumC10262u = EnumC10262u.f43731o;
                                    if (z8) {
                                        C10263v c10263v = null;
                                        C5707d c5707d9 = null;
                                        AbstractC7737p abstractC7737p10 = abstractC7737p9;
                                        boolean z9 = true;
                                        boolean z10 = false;
                                        while (abstractC7737p10 != null) {
                                            EnumC10262u enumC10262u2 = enumC10262u;
                                            if (abstractC7737p10 instanceof C10263v) {
                                                C10263v c10263v2 = (C10263v) abstractC7737p10;
                                                if (c10263v != null) {
                                                    z10 = true;
                                                }
                                                if (c10812c7.m17353c(c10263v2)) {
                                                    c10812c9.m17351a(c10263v2);
                                                    z9 = false;
                                                }
                                                c10263v = c10263v2;
                                            } else if ((abstractC7737p10.f31627o & 1024) != 0 && (abstractC7737p10 instanceof AbstractC1398o)) {
                                                AbstractC7737p abstractC7737p11 = ((AbstractC1398o) abstractC7737p10).f4900A;
                                                jArr3 = jArr5;
                                                int i21 = 0;
                                                while (abstractC7737p11 != null) {
                                                    long j16 = j15;
                                                    if ((abstractC7737p11.f31627o & 1024) != 0) {
                                                        i21++;
                                                        if (i21 == 1) {
                                                            abstractC7737p10 = abstractC7737p11;
                                                        } else {
                                                            if (c5707d9 == null) {
                                                                i8 = i21;
                                                                c5707d3 = new C5707d(new AbstractC7737p[16]);
                                                            } else {
                                                                i8 = i21;
                                                                c5707d3 = c5707d9;
                                                            }
                                                            if (abstractC7737p10 != null) {
                                                                c5707d3.m9502b(abstractC7737p10);
                                                                abstractC7737p10 = null;
                                                            }
                                                            c5707d3.m9502b(abstractC7737p11);
                                                            c5707d9 = c5707d3;
                                                            i21 = i8;
                                                        }
                                                    }
                                                    abstractC7737p11 = abstractC7737p11.f31630r;
                                                    j15 = j16;
                                                }
                                                j11 = j15;
                                                if (i21 == 1) {
                                                    enumC10262u = enumC10262u2;
                                                    jArr5 = jArr3;
                                                    j15 = j11;
                                                }
                                                abstractC7737p10 = AbstractC1382g.m3003d(c5707d9);
                                                enumC10262u = enumC10262u2;
                                                jArr5 = jArr3;
                                                j15 = j11;
                                            }
                                            jArr3 = jArr5;
                                            j11 = j15;
                                            abstractC7737p10 = AbstractC1382g.m3003d(c5707d9);
                                            enumC10262u = enumC10262u2;
                                            jArr5 = jArr3;
                                            j15 = j11;
                                        }
                                        EnumC10262u enumC10262u3 = enumC10262u;
                                        jArr2 = jArr5;
                                        j10 = j15;
                                        AbstractC7737p abstractC7737p12 = abstractC7737p8.f31625m;
                                        if (!abstractC7737p12.f31637y) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        C5707d c5707d10 = new C5707d(new AbstractC7737p[16]);
                                        AbstractC7737p abstractC7737p13 = abstractC7737p12.f31630r;
                                        if (abstractC7737p13 == null) {
                                            AbstractC1382g.m3000a(c5707d10, abstractC7737p12);
                                        } else {
                                            c5707d10.m9502b(abstractC7737p13);
                                        }
                                        while (c5707d10.m9512l()) {
                                            AbstractC7737p abstractC7737p14 = (AbstractC7737p) c5707d10.m9514n(c5707d10.f22632o - 1);
                                            if ((abstractC7737p14.f31628p & 1024) == 0) {
                                                AbstractC1382g.m3000a(c5707d10, abstractC7737p14);
                                            } else {
                                                while (abstractC7737p14 != null) {
                                                    if ((abstractC7737p14.f31627o & 1024) != 0) {
                                                        C5707d c5707d11 = null;
                                                        while (abstractC7737p14 != null) {
                                                            if (abstractC7737p14 instanceof C10263v) {
                                                                C10263v c10263v3 = (C10263v) abstractC7737p14;
                                                                if (c10263v != null) {
                                                                    z10 = true;
                                                                }
                                                                if (c10812c7.m17353c(c10263v3)) {
                                                                    c10812c9.m17351a(c10263v3);
                                                                    z9 = false;
                                                                }
                                                                c10263v = c10263v3;
                                                            } else if ((abstractC7737p14.f31627o & 1024) != 0 && (abstractC7737p14 instanceof AbstractC1398o)) {
                                                                AbstractC7737p abstractC7737p15 = ((AbstractC1398o) abstractC7737p14).f4900A;
                                                                int i22 = 0;
                                                                while (abstractC7737p15 != null) {
                                                                    if ((abstractC7737p15.f31627o & 1024) != 0) {
                                                                        i22++;
                                                                        if (i22 == 1) {
                                                                            c5707d2 = c5707d10;
                                                                            abstractC7737p14 = abstractC7737p15;
                                                                        } else {
                                                                            if (c5707d11 == null) {
                                                                                c5707d2 = c5707d10;
                                                                                c5707d11 = new C5707d(new AbstractC7737p[16]);
                                                                            } else {
                                                                                c5707d2 = c5707d10;
                                                                            }
                                                                            if (abstractC7737p14 != null) {
                                                                                c5707d11.m9502b(abstractC7737p14);
                                                                                abstractC7737p14 = null;
                                                                            }
                                                                            c5707d11.m9502b(abstractC7737p15);
                                                                            abstractC7737p15 = abstractC7737p15.f31630r;
                                                                            c5707d10 = c5707d2;
                                                                        }
                                                                    } else {
                                                                        c5707d2 = c5707d10;
                                                                    }
                                                                    abstractC7737p15 = abstractC7737p15.f31630r;
                                                                    c5707d10 = c5707d2;
                                                                }
                                                                c5707d = c5707d10;
                                                                if (i22 == 1) {
                                                                    c5707d10 = c5707d;
                                                                }
                                                                abstractC7737p14 = AbstractC1382g.m3003d(c5707d11);
                                                                c5707d10 = c5707d;
                                                            }
                                                            c5707d = c5707d10;
                                                            abstractC7737p14 = AbstractC1382g.m3003d(c5707d11);
                                                            c5707d10 = c5707d;
                                                        }
                                                    } else {
                                                        abstractC7737p14 = abstractC7737p14.f31630r;
                                                        c5707d10 = c5707d10;
                                                    }
                                                }
                                            }
                                            c5707d10 = c5707d10;
                                        }
                                        if (z9) {
                                            interfaceC10244c.mo2992A(z10 ? AbstractC10102f.m16056d0(interfaceC10244c) : c10263v != null ? c10263v.m16374z0() : enumC10262u3);
                                        }
                                        j15 = j10 >> 8;
                                        i20++;
                                        c10812c8 = c10812c3;
                                        objArr8 = objArr2;
                                        jArr5 = jArr2;
                                    } else {
                                        interfaceC10244c.mo2992A(enumC10262u);
                                    }
                                } else {
                                    c10812c3 = c10812c8;
                                    objArr2 = objArr8;
                                }
                                jArr2 = jArr5;
                                j10 = j15;
                                j15 = j10 >> 8;
                                i20++;
                                c10812c8 = c10812c3;
                                objArr8 = objArr2;
                                jArr5 = jArr2;
                            }
                            c10812c2 = c10812c8;
                            objArr = objArr8;
                            jArr = jArr5;
                            if (i19 != 8) {
                            }
                        } else {
                            c10812c2 = c10812c8;
                            objArr = objArr8;
                            jArr = jArr5;
                        }
                        if (i18 != length2) {
                            i18++;
                            c10812c8 = c10812c2;
                            objArr8 = objArr;
                            jArr5 = jArr;
                        }
                    }
                } else {
                    c10812c2 = c10812c8;
                }
                c10812c2.m17352b();
                Object[] objArr9 = c10812c7.f46015b;
                long[] jArr6 = c10812c7.f46014a;
                int length3 = jArr6.length - 2;
                if (length3 >= 0) {
                    int i23 = 0;
                    while (true) {
                        long j17 = jArr6[i23];
                        if ((((~j17) << c6) & j17 & j8) != j8) {
                            int i24 = 8 - ((~(i23 - length3)) >>> 31);
                            for (int i25 = 0; i25 < i24; i25++) {
                                if ((j17 & j9) < 128) {
                                    C10263v c10263v4 = (C10263v) objArr9[(i23 << 3) + i25];
                                    if (c10263v4.f31637y) {
                                        EnumC10262u m16374z0 = c10263v4.m16374z0();
                                        c10263v4.m16371C0();
                                        if (m16374z0 != c10263v4.m16374z0() || c10812c9.m17353c(c10263v4)) {
                                            AbstractC10102f.m16073u0(c10263v4);
                                        }
                                    }
                                }
                                j17 >>= 8;
                            }
                            if (i24 != 8) {
                            }
                        }
                        if (i23 != length3) {
                            i23++;
                        }
                    }
                }
                c10812c7.m17352b();
                c10812c9.m17352b();
                c10246e.f43691b.mo15a();
                if (!c10812c.m17357g()) {
                    AbstractC5779a.m9577U("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!c10812c2.m17357g()) {
                    AbstractC5779a.m9577U("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (c10812c7.m17357g()) {
                    return C0900B.f3255a;
                }
                AbstractC5779a.m9577U("Unprocessed FocusTarget nodes");
                throw null;
            case 8:
                C6094b c6094b = (C6094b) this.f22094n;
                if (c6094b.f24518f.m16374z0() == EnumC10262u.f43731o) {
                    c6094b.f24515c.mo15a();
                }
                return C0900B.f3255a;
            default:
                ((C3858a0) this.f22094n).m7074b();
                return C0900B.f3255a;
        }
    }
}
