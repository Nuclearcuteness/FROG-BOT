package p333m0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.StrictMode;
import android.util.AtomicFile;
import android.util.Log;
import android.view.Window;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.gestures.AbstractC6072a;
import androidx.compose.p231ui.focus.C6094b;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.MiruroApp;
import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000A.C0013n;
import p008B.AbstractC0203L;
import p009B0.C0287d;
import p013B4.C0358t;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p043F.AbstractC0954J;
import p043F.C0976o;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p059G6.C1325c;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.C1411u0;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p070I0.C1660z;
import p074I4.C1777o;
import p091K4.AbstractC2554o8;
import p091K4.C2074Fa;
import p091K4.C2075Fb;
import p091K4.C2211P7;
import p091K4.C2254S9;
import p091K4.C2379c1;
import p091K4.C2382c4;
import p091K4.C2435g1;
import p091K4.C2438g4;
import p091K4.C2466i4;
import p091K4.C2485j9;
import p091K4.C2519m1;
import p091K4.C2695y9;
import p100L4.C2792A;
import p106M1.AbstractC2997b;
import p109M4.C3026W;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p162T.C4377j2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.C5429g;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p201X3.AbstractC5653f;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6463r;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p247c4.C6494c;
import p247c4.C6507p;
import p259d7.AbstractC6904o;
import p259d7.InterfaceC6902m;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7034a;
import p277g0.C7365r;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7669a;
import p295i0.AbstractC7737p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.util.concurrent.ConcurrentHashMap;
import p316k1.AbstractC8970b;
import p325l1.C9557e;
import p340m7.AbstractC10203a;
import p342n0.C10243b;
import p342n0.C10256o;
import p342n0.C10257p;
import p342n0.C10263v;
import p342n0.C10264w;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;
import p343n1.AbstractC10266a;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10333c;
import p359p0.C10525d0;
import p359p0.C10535k;
import p359p0.InterfaceC10511T;
import p359p0.InterfaceC10521b0;
import p369q1.C10684i;
import p383r7.C10808d;
import p384s.AbstractC10815F;
import p384s.C10846z;
import p394t1.AbstractC10944h;
import p399u.C11148B;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11176c;
import p399u.C11177c0;
import p399u.C11178d;
import p399u.C11182f;
import p399u.C11184g;
import p399u.C11186i;
import p399u.C11190m;
import p399u.C11191n;
import p406u7.InterfaceC11321a;
import p407v.AbstractC11324A0;
import p407v.AbstractC11330D0;
import p407v.AbstractC11375i;
import p407v.C11328C0;
import p407v.C11388o0;
import p407v.C11400u0;
import p408v0.AbstractC11413C;
import p408v0.C11411A;
import p408v0.C11412B;
import p408v0.C11431j;
import p408v0.C11432k;
import p408v0.C11433l;
import p408v0.C11434m;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11437p;
import p408v0.C11438q;
import p408v0.C11439r;
import p408v0.C11440s;
import p408v0.C11441t;
import p408v0.C11442u;
import p408v0.C11443v;
import p408v0.C11444w;
import p408v0.C11445x;
import p408v0.C11446y;
import p408v0.C11447z;
import p413v6.C11553f;
import p414v7.AbstractC11584b;
import p414v7.C11576U;
import p415w.AbstractC11626A;
import p415w.AbstractC11691r0;
import p415w.C11684o;
import p415w.C11687p0;
import p415w.C11689q0;
import p415w.InterfaceC11693s0;
import p423w7.AbstractC11847d;
import p423w7.C11846c;
import p423w7.C11852i;
import p423w7.C11854k;
import p423w7.C11862s;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;
import p432y.InterfaceC11990a0;
import p437y4.C12192c;
import p437y4.C12201f;
import p437y4.C12221l1;
import p437y4.C12234q;
import p445z3.AbstractC12375P;
import p445z3.AbstractC12403y;
import p445z3.C12370K;
import p445z3.C12371L;
import p445z3.C12372M;
import p445z3.C12373N;
import p445z3.C12374O;
import p445z3.C12380b;
import p445z3.C12383e;
import p445z3.C12384f;
import p445z3.C12385g;
import p445z3.C12386h;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12486g;

/* renamed from: m0.f */
/* loaded from: classes.dex */
public abstract class AbstractC10102f implements Decoder, InterfaceC11321a {

    /* renamed from: a */
    public static C12221l1 f43269a;

    /* renamed from: b */
    public static C12470D f43270b;

    /* renamed from: c */
    public static C2254S9 f43271c;

    /* renamed from: d */
    public static C2379c1 f43272d;

    /* renamed from: e */
    public static C0358t f43273e;

    /* renamed from: f */
    public static C2211P7 f43274f;

    /* renamed from: g */
    public static boolean f43275g;

    /* renamed from: h */
    public static boolean f43276h;

    /* renamed from: i */
    public static int f43277i;

    public AbstractC10102f() {
        new ConcurrentHashMap();
    }

    /* renamed from: A0 */
    public static final long m16033A0(float f8, long j8) {
        return AbstractC8970b.m15017b(Math.max(0.0f, AbstractC10331a.m16523b(j8) - f8), Math.max(0.0f, AbstractC10331a.m16524c(j8) - f8));
    }

    /* renamed from: B0 */
    public static void m16034B0(InterfaceC5044e interfaceC5044e, AbstractC7669a abstractC7669a, AbstractC7669a abstractC7669a2) {
        try {
            AbstractC10203a.m16306g(AbstractC4759u.m7870L(AbstractC4759u.m7902y(abstractC7669a, abstractC7669a2, interfaceC5044e)), C0900B.f3255a);
        } catch (Throwable th) {
            abstractC7669a2.mo623k(AbstractC4759u.m7903z(th));
            throw th;
        }
    }

    /* renamed from: C0 */
    public static final List m16035C0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(AbstractC1147p.m2299K0(list)) : C1157z.f3959m;
    }

    /* renamed from: D0 */
    public static final Map m16036D0(Map map) {
        int size = map.size();
        if (size == 0) {
            return C1119A.f3913m;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) AbstractC1147p.m2298J0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    /* renamed from: E0 */
    public static final C10535k m16037E0(List list, InterfaceC10511T interfaceC10511T) {
        int i8;
        int i9;
        Path path;
        AbstractC11413C abstractC11413C;
        float f8;
        float f9;
        float m18661b;
        float m18663d;
        float f10;
        float f11;
        float f12;
        List list2 = list;
        C10535k c10535k = (C10535k) interfaceC10511T;
        int i10 = 0;
        int i11 = c10535k.f44698a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        Path path2 = c10535k.f44698a;
        path2.rewind();
        c10535k.m17049g(i11);
        AbstractC11413C abstractC11413C2 = list2.isEmpty() ? C11432k.f48571c : (AbstractC11413C) list2.get(0);
        int size = list2.size();
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        while (i10 < size) {
            AbstractC11413C abstractC11413C3 = (AbstractC11413C) list2.get(i10);
            if (abstractC11413C3 instanceof C11432k) {
                c10535k.m17043a();
                i8 = size;
                i9 = i10;
                path = path2;
                abstractC11413C = abstractC11413C3;
                f14 = f18;
                f16 = f14;
                f15 = f19;
                f17 = f15;
            } else {
                if (abstractC11413C3 instanceof C11444w) {
                    C11444w c11444w = (C11444w) abstractC11413C3;
                    float f20 = c11444w.f48609c;
                    f16 += f20;
                    float f21 = c11444w.f48610d;
                    f17 += f21;
                    path2.rMoveTo(f20, f21);
                    i8 = size;
                    i9 = i10;
                    path = path2;
                    f18 = f16;
                    f19 = f17;
                } else if (abstractC11413C3 instanceof C11436o) {
                    C11436o c11436o = (C11436o) abstractC11413C3;
                    float f22 = c11436o.f48581c;
                    float f23 = c11436o.f48582d;
                    c10535k.m17046d(f22, f23);
                    f17 = f23;
                    f19 = f17;
                    i8 = size;
                    i9 = i10;
                    path = path2;
                    f16 = f22;
                    f18 = f16;
                } else {
                    if (abstractC11413C3 instanceof C11443v) {
                        C11443v c11443v = (C11443v) abstractC11413C3;
                        float f24 = c11443v.f48607c;
                        float f25 = c11443v.f48608d;
                        path2.rLineTo(f24, f25);
                        f16 += c11443v.f48607c;
                        f17 += f25;
                    } else if (abstractC11413C3 instanceof C11435n) {
                        C11435n c11435n = (C11435n) abstractC11413C3;
                        float f26 = c11435n.f48579c;
                        float f27 = c11435n.f48580d;
                        c10535k.m17045c(f26, f27);
                        f16 = c11435n.f48579c;
                        i8 = size;
                        i9 = i10;
                        path = path2;
                        f17 = f27;
                    } else if (abstractC11413C3 instanceof C11442u) {
                        C11442u c11442u = (C11442u) abstractC11413C3;
                        path2.rLineTo(c11442u.f48606c, f13);
                        f16 += c11442u.f48606c;
                    } else if (abstractC11413C3 instanceof C11434m) {
                        C11434m c11434m = (C11434m) abstractC11413C3;
                        c10535k.m17045c(c11434m.f48578c, f17);
                        f16 = c11434m.f48578c;
                    } else {
                        if (abstractC11413C3 instanceof C11411A) {
                            C11411A c11411a = (C11411A) abstractC11413C3;
                            path2.rLineTo(f13, c11411a.f48431c);
                            f12 = c11411a.f48431c;
                        } else if (abstractC11413C3 instanceof C11412B) {
                            C11412B c11412b = (C11412B) abstractC11413C3;
                            c10535k.m17045c(f16, c11412b.f48432c);
                            f17 = c11412b.f48432c;
                        } else if (abstractC11413C3 instanceof C11441t) {
                            C11441t c11441t = (C11441t) abstractC11413C3;
                            path2.rCubicTo(c11441t.f48600c, c11441t.f48601d, c11441t.f48602e, c11441t.f48603f, c11441t.f48604g, c11441t.f48605h);
                            f14 = c11441t.f48602e + f16;
                            f15 = c11441t.f48603f + f17;
                            f16 += c11441t.f48604g;
                            f12 = c11441t.f48605h;
                        } else {
                            if (abstractC11413C3 instanceof C11433l) {
                                C11433l c11433l = (C11433l) abstractC11413C3;
                                path2.cubicTo(c11433l.f48572c, c11433l.f48573d, c11433l.f48574e, c11433l.f48575f, c11433l.f48576g, c11433l.f48577h);
                                f14 = c11433l.f48574e;
                                f15 = c11433l.f48575f;
                                m18661b = c11433l.f48576g;
                                m18663d = c11433l.f48577h;
                            } else if (abstractC11413C3 instanceof C11446y) {
                                if (abstractC11413C2.f48433a) {
                                    f11 = f17 - f15;
                                    f10 = f16 - f14;
                                } else {
                                    f10 = 0.0f;
                                    f11 = 0.0f;
                                }
                                C11446y c11446y = (C11446y) abstractC11413C3;
                                path2.rCubicTo(f10, f11, c11446y.f48615c, c11446y.f48616d, c11446y.f48617e, c11446y.f48618f);
                                f14 = c11446y.f48615c + f16;
                                f15 = c11446y.f48616d + f17;
                                f16 += c11446y.f48617e;
                                f12 = c11446y.f48618f;
                            } else if (abstractC11413C3 instanceof C11438q) {
                                if (abstractC11413C2.f48433a) {
                                    float f28 = 2;
                                    f16 = (f16 * f28) - f14;
                                    f17 = (f28 * f17) - f15;
                                }
                                C11438q c11438q = (C11438q) abstractC11413C3;
                                path2.cubicTo(f16, f17, c11438q.f48587c, c11438q.f48588d, c11438q.f48589e, c11438q.f48590f);
                                f14 = c11438q.f48587c;
                                f15 = c11438q.f48588d;
                                m18661b = c11438q.f48589e;
                                m18663d = c11438q.f48590f;
                            } else if (abstractC11413C3 instanceof C11445x) {
                                C11445x c11445x = (C11445x) abstractC11413C3;
                                path2.rQuadTo(c11445x.m18673a(), c11445x.m18675c(), c11445x.m18674b(), c11445x.m18676d());
                                f14 = c11445x.m18673a() + f16;
                                f15 = c11445x.m18675c() + f17;
                                m18661b = c11445x.m18674b() + f16;
                                m18663d = c11445x.m18676d() + f17;
                            } else if (abstractC11413C3 instanceof C11437p) {
                                C11437p c11437p = (C11437p) abstractC11413C3;
                                path2.quadTo(c11437p.m18660a(), c11437p.m18662c(), c11437p.m18661b(), c11437p.m18663d());
                                f14 = c11437p.m18660a();
                                f15 = c11437p.m18662c();
                                m18661b = c11437p.m18661b();
                                m18663d = c11437p.m18663d();
                            } else {
                                if (abstractC11413C3 instanceof C11447z) {
                                    if (abstractC11413C2.f48434b) {
                                        f8 = f16 - f14;
                                        f9 = f17 - f15;
                                    } else {
                                        f8 = 0.0f;
                                        f9 = 0.0f;
                                    }
                                    C11447z c11447z = (C11447z) abstractC11413C3;
                                    path2.rQuadTo(f8, f9, c11447z.m18677a(), c11447z.m18678b());
                                    float f29 = f8 + f16;
                                    float f30 = f9 + f17;
                                    float m18677a = c11447z.m18677a() + f16;
                                    i8 = size;
                                    i9 = i10;
                                    path = path2;
                                    f17 = c11447z.m18678b() + f17;
                                    f16 = m18677a;
                                    abstractC11413C = abstractC11413C3;
                                    f15 = f30;
                                    f14 = f29;
                                } else if (abstractC11413C3 instanceof C11439r) {
                                    if (abstractC11413C2.f48434b) {
                                        float f31 = 2;
                                        f16 = (f16 * f31) - f14;
                                        f17 = (f31 * f17) - f15;
                                    }
                                    C11439r c11439r = (C11439r) abstractC11413C3;
                                    path2.quadTo(f16, f17, c11439r.m18664a(), c11439r.m18665b());
                                    float f32 = f16;
                                    f16 = c11439r.m18664a();
                                    f14 = f32;
                                    i8 = size;
                                    i9 = i10;
                                    path = path2;
                                    f15 = f17;
                                    abstractC11413C = abstractC11413C3;
                                    f17 = c11439r.m18665b();
                                } else {
                                    if (abstractC11413C3 instanceof C11440s) {
                                        C11440s c11440s = (C11440s) abstractC11413C3;
                                        float m18666a = c11440s.m18666a() + f16;
                                        float m18667b = c11440s.m18667b() + f17;
                                        path = path2;
                                        i9 = i10;
                                        i8 = size;
                                        abstractC11413C = abstractC11413C3;
                                        c10535k = c10535k;
                                        m16051X(c10535k, f16, f17, m18666a, m18667b, c11440s.m18668c(), c11440s.m18670e(), c11440s.m18669d(), c11440s.m18671f(), c11440s.m18672g());
                                        f14 = m18666a;
                                        f16 = f14;
                                        f15 = m18667b;
                                    } else {
                                        i8 = size;
                                        i9 = i10;
                                        path = path2;
                                        abstractC11413C = abstractC11413C3;
                                        if (abstractC11413C instanceof C11431j) {
                                            C11431j c11431j = (C11431j) abstractC11413C;
                                            m16051X(c10535k, f16, f17, c11431j.m18653a(), c11431j.m18654b(), c11431j.m18655c(), c11431j.m18657e(), c11431j.m18656d(), c11431j.m18658f(), c11431j.m18659g());
                                            f14 = c11431j.m18653a();
                                            f16 = f14;
                                            f15 = c11431j.m18654b();
                                        }
                                    }
                                    f17 = f15;
                                }
                                i10 = i9 + 1;
                                path2 = path;
                                abstractC11413C2 = abstractC11413C;
                                size = i8;
                                f13 = 0.0f;
                                list2 = list;
                            }
                            f17 = m18663d;
                            i8 = size;
                            i9 = i10;
                            path = path2;
                            f16 = m18661b;
                        }
                        f17 += f12;
                    }
                    i8 = size;
                    i9 = i10;
                    path = path2;
                }
                abstractC11413C = abstractC11413C3;
            }
            i10 = i9 + 1;
            path2 = path;
            abstractC11413C2 = abstractC11413C;
            size = i8;
            f13 = 0.0f;
            list2 = list;
        }
        return c10535k;
    }

    /* renamed from: F */
    public static final void m16038F(Object obj, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c, C7730i c7730i, String str, C11176c c11176c, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        C11176c c11176c2;
        C7730i c7730i2;
        c5155q.m8509a0(2132720749);
        int i10 = (c5155q.m8520g(obj) ? 4 : 2) | i8;
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
        }
        int i12 = i10 | 199680;
        if ((599187 & i12) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            c7730i2 = c7730i;
            c11176c2 = c11176c;
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            InterfaceC7738q interfaceC7738q3 = interfaceC7738q;
            C7730i c7730i3 = C7723b.f31599m;
            C11176c c11176c3 = C11176c.f47535o;
            m16040G(AbstractC11324A0.m18540d(obj, str, c5155q, (i12 & 14) | 48, 0), interfaceC7738q3, interfaceC5042c, c7730i3, c11176c3, c6928a, c5155q, (i12 & 8176) | 221184);
            interfaceC7738q2 = interfaceC7738q3;
            c11176c2 = c11176c3;
            c7730i2 = c7730i3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11178d(obj, interfaceC7738q2, interfaceC5042c, c7730i2, str, c11176c2, c6928a, i8, i9);
        }
    }

    /* renamed from: F0 */
    public static final C11148B m16039F0(C11160N c11160n, C11161O c11161o) {
        return new C11148B(c11160n, c11161o, 0.0f, new C11177c0(C11184g.f47574n));
    }

    /* renamed from: G */
    public static final void m16040G(C11400u0 c11400u0, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c, C7730i c7730i, InterfaceC5042c interfaceC5042c2, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        InterfaceC5042c interfaceC5042c3;
        C11191n c11191n;
        C7365r c7365r;
        C5155q c5155q2;
        C11191n c11191n2;
        boolean z8;
        int i10;
        InterfaceC5042c interfaceC5042c4 = interfaceC5042c;
        c5155q.m8509a0(-114689412);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11400u0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c4) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(c7730i) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c2) ? 16384 : 8192;
        }
        C6928a c6928a2 = c6928a;
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a2) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5042c3 = interfaceC5042c4;
            c5155q2 = c5155q;
        } else {
            InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
            int i11 = i9 & 14;
            boolean z9 = i11 == 4;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (z9 || m8497O == obj) {
                m8497O = new C11191n(c11400u0, c7730i);
                c5155q.m8525i0(m8497O);
            }
            C11191n c11191n3 = (C11191n) m8497O;
            boolean z10 = i11 == 4;
            Object m8497O2 = c5155q.m8497O();
            if (z10 || m8497O2 == obj) {
                Object[] objArr = {c11400u0.f48374a.mo5284c()};
                C7365r c7365r2 = new C7365r();
                c7365r2.addAll(AbstractC1145n.m2288v0(objArr));
                c5155q.m8525i0(c7365r2);
                m8497O2 = c7365r2;
            }
            C7365r c7365r3 = (C7365r) m8497O2;
            boolean z11 = i11 == 4;
            Object m8497O3 = c5155q.m8497O();
            if (z11 || m8497O3 == obj) {
                long[] jArr = AbstractC10815F.f46021a;
                m8497O3 = new C10846z();
                c5155q.m8525i0(m8497O3);
            }
            C10846z c10846z = (C10846z) m8497O3;
            boolean contains = c7365r3.contains(c11400u0.f48374a.mo5284c());
            AbstractC2997b abstractC2997b = c11400u0.f48374a;
            if (!contains) {
                c7365r3.clear();
                c7365r3.add(abstractC2997b.mo5284c());
            }
            Object mo5284c = abstractC2997b.mo5284c();
            C5136g0 c5136g0 = c11400u0.f48377d;
            if (AbstractC5444k.m9023c(mo5284c, c5136g0.getValue())) {
                if (c7365r3.size() != 1 || !AbstractC5444k.m9023c(c7365r3.get(0), abstractC2997b.mo5284c())) {
                    c7365r3.clear();
                    c7365r3.add(abstractC2997b.mo5284c());
                }
                if (c10846z.f46122e != 1 || c10846z.m17463b(abstractC2997b.mo5284c())) {
                    c10846z.m17462a();
                }
                c11191n3.f47588b = c7730i;
            }
            if (!AbstractC5444k.m9023c(abstractC2997b.mo5284c(), c5136g0.getValue()) && !c7365r3.contains(c5136g0.getValue())) {
                ListIterator listIterator = c7365r3.listIterator();
                int i12 = 0;
                while (true) {
                    C1325c c1325c = (C1325c) listIterator;
                    ListIterator listIterator2 = listIterator;
                    if (!c1325c.hasNext()) {
                        i10 = -1;
                        break;
                    }
                    Object mo350c = interfaceC5042c2.mo350c(c1325c.next());
                    int i13 = i12;
                    if (AbstractC5444k.m9023c(mo350c, interfaceC5042c2.mo350c(c5136g0.getValue()))) {
                        i10 = i13;
                        break;
                    } else {
                        i12 = i13 + 1;
                        listIterator = listIterator2;
                    }
                }
                if (i10 == -1) {
                    c7365r3.add(c5136g0.getValue());
                } else {
                    c7365r3.set(i10, c5136g0.getValue());
                }
            }
            if (c10846z.m17463b(c5136g0.getValue()) && c10846z.m17463b(abstractC2997b.mo5284c())) {
                c5155q.m8506Y(915535767);
                c5155q.m8536q(false);
                interfaceC5042c3 = interfaceC5042c4;
                c11191n = c11191n3;
            } else {
                c5155q.m8506Y(912931457);
                c10846z.m17462a();
                int size = c7365r3.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj2 = c7365r3.get(i14);
                    c10846z.m17470i(obj2, AbstractC6929b.m12224b(885640742, new C11182f(c11400u0, obj2, interfaceC5042c4, c11191n3, c7365r3, c6928a2), c5155q));
                    i14++;
                    interfaceC5042c4 = interfaceC5042c4;
                    c6928a2 = c6928a;
                }
                interfaceC5042c3 = interfaceC5042c4;
                c11191n = c11191n3;
                c5155q.m8536q(false);
            }
            boolean m8520g = c5155q.m8520g(c11400u0.m18630f()) | c5155q.m8520g(c11191n);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g || m8497O4 == obj) {
                m8497O4 = (C11148B) interfaceC5042c3.mo350c(c11191n);
                c5155q.m8525i0(m8497O4);
            }
            C11148B c11148b = (C11148B) m8497O4;
            c11191n.getClass();
            boolean m8520g2 = c5155q.m8520g(c11191n);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g2 || m8497O5 == obj) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O5;
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(c11148b.f47455d, c5155q);
            C11400u0 c11400u02 = c11191n.f47587a;
            if (AbstractC5444k.m9023c(c11400u02.f48374a.mo5284c(), c11400u02.f48377d.getValue())) {
                interfaceC5122Z.setValue(Boolean.FALSE);
            } else if (m8571Z.getValue() != null) {
                interfaceC5122Z.setValue(Boolean.TRUE);
            }
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(249037309);
                C11328C0 c11328c0 = AbstractC11330D0.f48077h;
                C11191n c11191n4 = c11191n;
                C11400u0 c11400u03 = c11191n4.f47587a;
                c7365r = c7365r3;
                c11191n2 = c11191n4;
                c5155q2 = c5155q;
                C11388o0 m18537a = AbstractC11324A0.m18537a(c11400u03, c11328c0, null, c5155q2, 0, 2);
                boolean m8520g3 = c5155q2.m8520g(m18537a);
                Object m8497O6 = c5155q2.m8497O();
                if (m8520g3 || m8497O6 == obj) {
                    m8497O6 = m16048O(interfaceC7738q2).mo483j(new C11190m(c11191n2, m18537a, m8571Z));
                    c5155q2.m8525i0(m8497O6);
                }
                interfaceC7738q2 = (InterfaceC7738q) m8497O6;
                c5155q2.m8536q(false);
            } else {
                c7365r = c7365r3;
                c5155q2 = c5155q;
                c11191n2 = c11191n;
                c5155q2.m8506Y(249353726);
                c5155q2.m8536q(false);
            }
            InterfaceC7738q mo483j = interfaceC7738q.mo483j(interfaceC7738q2);
            Object m8497O7 = c5155q2.m8497O();
            if (m8497O7 == obj) {
                m8497O7 = new C11186i(c11191n2);
                c5155q2.m8525i0(m8497O7);
            }
            C11186i c11186i = (C11186i) m8497O7;
            int i15 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, c11186i);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(-1491001814);
            int size2 = c7365r.size();
            int i16 = 0;
            while (i16 < size2) {
                C7365r c7365r4 = c7365r;
                Object obj3 = c7365r4.get(i16);
                c5155q2.m8504W(1908315325, interfaceC5042c2.mo350c(obj3));
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) c10846z.m17466e(obj3);
                if (interfaceC5044e == null) {
                    c5155q2.m8506Y(-971711888);
                    z8 = false;
                } else {
                    z8 = false;
                    c5155q2.m8506Y(1908317105);
                    interfaceC5044e.mo3i(c5155q2, 0);
                }
                c5155q2.m8536q(z8);
                c5155q2.m8536q(z8);
                i16++;
                c7365r = c7365r4;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4377j2(c11400u0, interfaceC7738q, interfaceC5042c3, c7730i, interfaceC5042c2, c6928a, i8);
        }
    }

    /* renamed from: H */
    public static C11862s m16041H(InterfaceC5042c interfaceC5042c) {
        C11846c c11846c = AbstractC11847d.f50142d;
        AbstractC5444k.m9028h(c11846c, "from");
        C11852i c11852i = new C11852i();
        C11854k c11854k = c11846c.f50143a;
        c11852i.f50152a = c11854k.f50163a;
        c11852i.f50153b = c11854k.f50167e;
        c11852i.f50154c = c11854k.f50164b;
        c11852i.f50155d = c11854k.f50165c;
        c11852i.f50156e = c11854k.f50166d;
        String str = c11854k.f50168f;
        c11852i.f50157f = str;
        c11852i.f50158g = c11854k.f50169g;
        c11852i.f50159h = c11854k.f50170h;
        c11852i.f50160i = c11854k.f50172j;
        c11852i.f50161j = c11854k.f50171i;
        c11852i.f50162k = c11846c.f50144b;
        interfaceC5042c.mo350c(c11852i);
        if (c11852i.f50156e) {
            if (!AbstractC5444k.m9023c(str, "    ")) {
                for (int i8 = 0; i8 < str.length(); i8++) {
                    char charAt = str.charAt(i8);
                    if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!AbstractC5444k.m9023c(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        C11854k c11854k2 = new C11854k(c11852i.f50152a, c11852i.f50154c, c11852i.f50155d, c11852i.f50156e, c11852i.f50153b, c11852i.f50157f, c11852i.f50158g, c11852i.f50159h, c11852i.f50161j, c11852i.f50160i);
        C2792A c2792a = c11852i.f50162k;
        AbstractC5444k.m9028h(c2792a, "module");
        return new C11862s(c11854k2, c2792a);
    }

    /* renamed from: I */
    public static final long m16042I(float f8, float f9) {
        return (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
    }

    /* renamed from: J */
    public static final long m16043J(float f8, float f9) {
        return (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
    }

    /* renamed from: K */
    public static final InterfaceC7738q m16044K(InterfaceC7738q interfaceC7738q, float f8, long j8, InterfaceC10521b0 interfaceC10521b0) {
        return interfaceC7738q.mo483j(new BorderModifierNodeElement(f8, new C10525d0(j8), interfaceC10521b0));
    }

    /* renamed from: L */
    public static final void m16045L(long j8, EnumC11999d0 enumC11999d0) {
        if (enumC11999d0 == EnumC11999d0.f50656m) {
            if (C6446a.m11060g(j8) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else if (C6446a.m11061h(j8) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    /* renamed from: M */
    public static final boolean m16046M(C10263v c10263v, boolean z8) {
        int ordinal = c10263v.m16374z0().ordinal();
        EnumC10262u enumC10262u = EnumC10262u.f43731o;
        if (ordinal == 0) {
            c10263v.m16372D0(enumC10262u);
            m16073u0(c10263v);
            return true;
        }
        if (ordinal == 1) {
            C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
            if (!(m16125d0 != null ? m16046M(m16125d0, z8) : true)) {
                return false;
            }
            c10263v.m16372D0(enumC10262u);
            m16073u0(c10263v);
            return true;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return true;
            }
            throw new C0907f();
        }
        if (z8) {
            c10263v.m16372D0(enumC10262u);
            m16073u0(c10263v);
        }
        return z8;
    }

    /* renamed from: N */
    public static final InterfaceC7738q m16047N(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0) {
        return AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC10521b0, true, 124927);
    }

    /* renamed from: O */
    public static final InterfaceC7738q m16048O(InterfaceC7738q interfaceC7738q) {
        return AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 126975);
    }

    /* renamed from: P */
    public static Handler m16049P(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC5653f.m9446a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e8) {
            e = e8;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e9) {
            e = e9;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* renamed from: W */
    public static final float m16050W(AbstractC0954J abstractC0954J) {
        return abstractC0954J.m2051k().f3402e == EnumC11999d0.f50657n ? C10333c.m16533f(abstractC0954J.m2056p()) : C10333c.m16534g(abstractC0954J.m2056p());
    }

    /* renamed from: X */
    public static final void m16051X(InterfaceC10511T interfaceC10511T, double d8, double d9, double d10, double d11, double d12, double d13, double d14, boolean z8, boolean z9) {
        double d15;
        double d16;
        double d17 = d12;
        double d18 = (d14 / 180) * 3.141592653589793d;
        double cos = Math.cos(d18);
        double sin = Math.sin(d18);
        double d19 = ((d9 * sin) + (d8 * cos)) / d17;
        double d20 = ((d9 * cos) + ((-d8) * sin)) / d13;
        double d21 = ((d11 * sin) + (d10 * cos)) / d17;
        double d22 = ((d11 * cos) + ((-d10) * sin)) / d13;
        double d23 = d19 - d21;
        double d24 = d20 - d22;
        double d25 = 2;
        double d26 = (d19 + d21) / d25;
        double d27 = (d20 + d22) / d25;
        double d28 = (d24 * d24) + (d23 * d23);
        if (d28 == 0.0d) {
            return;
        }
        double d29 = (1.0d / d28) - 0.25d;
        if (d29 < 0.0d) {
            double sqrt = (float) (Math.sqrt(d28) / 1.99999d);
            m16051X(interfaceC10511T, d8, d9, d10, d11, d17 * sqrt, d13 * sqrt, d14, z8, z9);
            return;
        }
        double sqrt2 = Math.sqrt(d29);
        double d30 = d23 * sqrt2;
        double d31 = sqrt2 * d24;
        if (z8 == z9) {
            d15 = d26 - d31;
            d16 = d27 + d30;
        } else {
            d15 = d26 + d31;
            d16 = d27 - d30;
        }
        double atan2 = Math.atan2(d20 - d16, d19 - d15);
        double d32 = d25;
        double atan22 = Math.atan2(d22 - d16, d21 - d15) - atan2;
        if (z9 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d33 = d15 * d17;
        double d34 = d16 * d13;
        double d35 = (d33 * cos) - (d34 * sin);
        double d36 = (d34 * cos) + (d33 * sin);
        double d37 = 4;
        int ceil = (int) Math.ceil(Math.abs((atan22 * d37) / 3.141592653589793d));
        double cos2 = Math.cos(d18);
        double sin2 = Math.sin(d18);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d38 = -d17;
        double d39 = d38 * cos2;
        double d40 = d13 * sin2;
        double d41 = (d39 * sin3) - (d40 * cos3);
        double d42 = d38 * sin2;
        double d43 = d13 * cos2;
        double d44 = (cos3 * d43) + (sin3 * d42);
        double d45 = atan22 / ceil;
        double d46 = atan2;
        double d47 = d41;
        int i8 = 0;
        double d48 = d8;
        double d49 = d44;
        double d50 = d9;
        while (i8 < ceil) {
            double d51 = d46 + d45;
            double sin4 = Math.sin(d51);
            double cos4 = Math.cos(d51);
            double d52 = d45;
            double d53 = (((d17 * cos2) * cos4) + d35) - (d40 * sin4);
            int i9 = ceil;
            double d54 = (d43 * sin4) + (d17 * sin2 * cos4) + d36;
            double d55 = (d39 * sin4) - (d40 * cos4);
            double d56 = (cos4 * d43) + (sin4 * d42);
            double d57 = d51 - d46;
            double tan = Math.tan(d57 / d32);
            double sqrt3 = ((Math.sqrt(((3.0d * tan) * tan) + d37) - 1) * Math.sin(d57)) / 3;
            ((C10535k) interfaceC10511T).f44698a.cubicTo((float) ((d47 * sqrt3) + d48), (float) ((d49 * sqrt3) + d50), (float) (d53 - (sqrt3 * d55)), (float) (d54 - (sqrt3 * d56)), (float) d53, (float) d54);
            i8++;
            d32 = d32;
            sin2 = sin2;
            d42 = d42;
            d48 = d53;
            d50 = d54;
            d46 = d51;
            d49 = d56;
            d47 = d55;
            ceil = i9;
            d45 = d52;
            d17 = d12;
        }
    }

    /* renamed from: Z */
    public static final KSerializer m16052Z(AbstractC11584b abstractC11584b, Encoder encoder, Object obj) {
        AbstractC5444k.m9028h(abstractC11584b, "<this>");
        AbstractC5444k.m9028h(obj, "value");
        KSerializer mo17348a = abstractC11584b.mo17348a(encoder, obj);
        if (mo17348a != null) {
            return mo17348a;
        }
        AbstractC6689e.m11955X(AbstractC5458y.m9035a(obj.getClass()), abstractC11584b.mo17350c());
        throw null;
    }

    /* renamed from: a0 */
    public static final KSerializer m16053a0(AbstractC11584b abstractC11584b, InterfaceC11321a interfaceC11321a, String str) {
        AbstractC5444k.m9028h(abstractC11584b, "<this>");
        KSerializer mo17349b = abstractC11584b.mo17349b(interfaceC11321a, str);
        if (mo17349b != null) {
            return mo17349b;
        }
        AbstractC6689e.m11956Y(str, abstractC11584b.mo17350c());
        throw null;
    }

    /* renamed from: b0 */
    public static final long m16054b0(long j8) {
        if (j8 != 9205357640488583168L) {
            return m16042I(Float.intBitsToFloat((int) (j8 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j8 & 4294967295L)) / 2.0f);
        }
        AbstractC6463r.m11175I();
        throw null;
    }

    /* renamed from: c0 */
    public static String m16055c0(Context context, int i8) {
        String valueOf;
        AbstractC5444k.m9028h(context, "context");
        if (i8 <= 16777215) {
            return String.valueOf(i8);
        }
        try {
            valueOf = context.getResources().getResourceName(i8);
        } catch (Resources.NotFoundException unused) {
            valueOf = String.valueOf(i8);
        }
        AbstractC5444k.m9027g(valueOf, "try {\n                  …tring()\n                }");
        return valueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0075, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC10262u m16056d0(InterfaceC10244c interfaceC10244c) {
        EnumC10262u m16374z0;
        AbstractC7737p abstractC7737p = (AbstractC7737p) interfaceC10244c;
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31625m;
        C5707d c5707d = null;
        while (true) {
            int i8 = 0;
            if (abstractC7737p2 == null) {
                AbstractC7737p abstractC7737p3 = abstractC7737p.f31625m;
                if (!abstractC7737p3.f31637y) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C5707d c5707d2 = new C5707d(new AbstractC7737p[16]);
                AbstractC7737p abstractC7737p4 = abstractC7737p3.f31630r;
                if (abstractC7737p4 == null) {
                    AbstractC1382g.m3000a(c5707d2, abstractC7737p3);
                } else {
                    c5707d2.m9502b(abstractC7737p4);
                }
                while (c5707d2.m9512l()) {
                    AbstractC7737p abstractC7737p5 = (AbstractC7737p) c5707d2.m9514n(c5707d2.f22632o - 1);
                    if ((abstractC7737p5.f31628p & 1024) == 0) {
                        AbstractC1382g.m3000a(c5707d2, abstractC7737p5);
                    } else {
                        while (true) {
                            if (abstractC7737p5 == null) {
                                break;
                            }
                            if ((abstractC7737p5.f31627o & 1024) != 0) {
                                C5707d c5707d3 = null;
                                while (abstractC7737p5 != null) {
                                    if (abstractC7737p5 instanceof C10263v) {
                                        EnumC10262u m16374z02 = ((C10263v) abstractC7737p5).m16374z0();
                                        int ordinal = m16374z02.ordinal();
                                        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                            return m16374z02;
                                        }
                                    } else if ((abstractC7737p5.f31627o & 1024) != 0 && (abstractC7737p5 instanceof AbstractC1398o)) {
                                        int i9 = 0;
                                        for (AbstractC7737p abstractC7737p6 = ((AbstractC1398o) abstractC7737p5).f4900A; abstractC7737p6 != null; abstractC7737p6 = abstractC7737p6.f31630r) {
                                            if ((abstractC7737p6.f31627o & 1024) != 0) {
                                                i9++;
                                                if (i9 == 1) {
                                                    abstractC7737p5 = abstractC7737p6;
                                                } else {
                                                    if (c5707d3 == null) {
                                                        c5707d3 = new C5707d(new AbstractC7737p[16]);
                                                    }
                                                    if (abstractC7737p5 != null) {
                                                        c5707d3.m9502b(abstractC7737p5);
                                                        abstractC7737p5 = null;
                                                    }
                                                    c5707d3.m9502b(abstractC7737p6);
                                                }
                                            }
                                        }
                                        if (i9 == 1) {
                                        }
                                    }
                                    abstractC7737p5 = AbstractC1382g.m3003d(c5707d3);
                                }
                            } else {
                                abstractC7737p5 = abstractC7737p5.f31630r;
                            }
                        }
                    }
                }
                return EnumC10262u.f43731o;
            }
            if (abstractC7737p2 instanceof C10263v) {
                m16374z0 = ((C10263v) abstractC7737p2).m16374z0();
                int ordinal2 = m16374z0.ordinal();
                if (ordinal2 == 0 || ordinal2 == 1 || ordinal2 == 2) {
                    break;
                }
            } else if ((abstractC7737p2.f31627o & 1024) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                for (AbstractC7737p abstractC7737p7 = ((AbstractC1398o) abstractC7737p2).f4900A; abstractC7737p7 != null; abstractC7737p7 = abstractC7737p7.f31630r) {
                    if ((abstractC7737p7.f31627o & 1024) != 0) {
                        i8++;
                        if (i8 == 1) {
                            abstractC7737p2 = abstractC7737p7;
                        } else {
                            if (c5707d == null) {
                                c5707d = new C5707d(new AbstractC7737p[16]);
                            }
                            if (abstractC7737p2 != null) {
                                c5707d.m9502b(abstractC7737p2);
                                abstractC7737p2 = null;
                            }
                            c5707d.m9502b(abstractC7737p7);
                        }
                    }
                }
                if (i8 == 1) {
                }
            }
            abstractC7737p2 = AbstractC1382g.m3003d(c5707d);
        }
        return m16374z0;
    }

    /* renamed from: e0 */
    public static InterfaceC6902m m16057e0(AbstractC12403y abstractC12403y) {
        AbstractC5444k.m9028h(abstractC12403y, "<this>");
        return AbstractC6904o.m12207t0(abstractC12403y, C12380b.f52269q);
    }

    /* renamed from: f0 */
    public static C12470D m16058f0() {
        C12470D c12470d = f43270b;
        if (c12470d != null) {
            return c12470d;
        }
        AbstractC5444k.m9032l("httpClient");
        throw null;
    }

    /* renamed from: g0 */
    public static C2254S9 m16059g0() {
        C2254S9 c2254s9 = f43271c;
        if (c2254s9 != null) {
            return c2254s9;
        }
        AbstractC5444k.m9032l("openSubtitles");
        throw null;
    }

    /* renamed from: h0 */
    public static final void m16060h0(C10263v c10263v) {
        AbstractC1382g.m3013n(c10263v, new C10264w(c10263v, 0));
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal == 1 || ordinal == 3) {
            c10263v.m16372D0(EnumC10262u.f43729m);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:21|22|23|24|(1:26)|27|(2:28|29)|30|(1:32)(1:50)|33|34|35|36|37|(1:39)|40|41) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0259, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x025d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x025e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0262, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m16061i0(MiruroApp miruroApp) {
        Object m7903z;
        Object obj;
        BufferedReader bufferedReader;
        int i8 = 0;
        if (f43269a != null) {
            return;
        }
        f43275g = AbstractC5779a.m9564E(miruroApp);
        Object systemService = miruroApp.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        f43276h = activityManager != null && activityManager.isLowRamDevice();
        f43277i = activityManager != null ? activityManager.getMemoryClass() : 0;
        C12201f c12201f = C12201f.f51503a;
        if (!C12201f.f51506d) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                InputStream open = miruroApp.getAssets().open("dub-index.json");
                AbstractC5444k.m9027g(open, "open(...)");
                bufferedReader = new BufferedReader(new InputStreamReader(open, AbstractC7034a.f28352a), 8192);
            } catch (Throwable th) {
            }
            try {
                Object obj2 = AbstractC10108l.m16136o0(AbstractC3487a.m6318Y(bufferedReader));
                bufferedReader.close();
                Throwable m1988a = C0914m.m1988a(obj2);
                Object obj3 = C1120B.f3914m;
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("DubIndex failed to read dub-index.json", m1988a);
                    obj2 = obj3;
                }
                Set set = (Set) obj2;
                StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    byte[] readFully = new AtomicFile(new File(miruroApp.getFilesDir(), "dub-index-overlay.json")).readFully();
                    AbstractC5444k.m9027g(readFully, "readFully(...)");
                    m7903z = AbstractC10108l.m16136o0(new String(readFully, AbstractC7034a.f28352a));
                } finally {
                    if (m7903z instanceof C0913l) {
                    }
                    Set set2 = (Set) obj3;
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    C12201f.f51504b.setValue(AbstractC1130L.m2242U(set, set2));
                    allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    byte[] readFully2 = new AtomicFile(new File(miruroApp.getFilesDir(), "dub-episodes-overlay.json")).readFully();
                    AbstractC5444k.m9027g(readFully2, "readFully(...)");
                    obj = AbstractC10108l.m16135n0(new String(readFully2, AbstractC7034a.f28352a));
                    Object obj4 = C1119A.f3913m;
                    if (obj instanceof C0913l) {
                    }
                    Map map = (Map) obj;
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    C12201f.f51505c.setValue(map);
                    C12201f.f51506d = true;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    int size = C12201f.m19382b().size();
                    int size2 = set.size();
                    int size3 = set2.size();
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    StringBuilder m517r = AbstractC0203L.m517r(size, size2, "DubIndex loaded titles=", " asset=", " overlay=");
                    m517r.append(size3);
                    m517r.append(" in ");
                    m517r.append(currentTimeMillis2);
                    AbstractC10303E.m16442F(m517r, "ms", c3057n0);
                }
                if (m7903z instanceof C0913l) {
                    obj3 = m7903z;
                }
                Set set22 = (Set) obj3;
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                C12201f.f51504b.setValue(AbstractC1130L.m2242U(set, set22));
                allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                byte[] readFully22 = new AtomicFile(new File(miruroApp.getFilesDir(), "dub-episodes-overlay.json")).readFully();
                AbstractC5444k.m9027g(readFully22, "readFully(...)");
                obj = AbstractC10108l.m16135n0(new String(readFully22, AbstractC7034a.f28352a));
                Object obj42 = C1119A.f3913m;
                if (obj instanceof C0913l) {
                    obj = obj42;
                }
                Map map2 = (Map) obj;
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                C12201f.f51505c.setValue(map2);
                C12201f.f51506d = true;
                C3057n0 c3057n02 = C3057n0.f11008a;
                int size4 = C12201f.m19382b().size();
                int size22 = set.size();
                int size32 = set22.size();
                long currentTimeMillis22 = System.currentTimeMillis() - currentTimeMillis;
                StringBuilder m517r2 = AbstractC0203L.m517r(size4, size22, "DubIndex loaded titles=", " asset=", " overlay=");
                m517r2.append(size32);
                m517r2.append(" in ");
                m517r2.append(currentTimeMillis22);
                AbstractC10303E.m16442F(m517r2, "ms", c3057n02);
            } finally {
            }
        }
        C11862s m16041H = m16041H(new C11553f(15));
        C2466i4 c2466i4 = C2466i4.f8928b;
        C2466i4.f8930d = new File(miruroApp.getApplicationContext().getCacheDir(), "doh");
        C2466i4.f8934h = miruroApp.getApplicationContext().getSharedPreferences("dns_auto", 0);
        C0916o c0916o = AbstractC2554o8.f9208a;
        C12469C c12469c = new C12469C();
        c12469c.f52517c.add(new C2485j9(i8));
        C12469C m4783b = AbstractC2554o8.m4783b(c12469c);
        m4783b.m19707c(c2466i4);
        m4783b.f52517c.add(C2438g4.f8837a);
        m4783b.f52519e = C3026W.f10909m;
        m4783b.f52525k = new C12486g(new File(miruroApp.getApplicationContext().getCacheDir(), "http"), 52428800L);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m4783b.m19706b(20L, timeUnit);
        m4783b.m19708d(30L, timeUnit);
        m4783b.m19705a(45L, timeUnit);
        m4783b.f52520f = true;
        f43270b = new C12470D(m4783b);
        f43271c = new C2254S9(m16058f0(), m16041H);
        C2379c1 c2379c1 = new C2379c1(m16058f0(), m16041H);
        f43272d = c2379c1;
        C0358t c0358t = new C0358t(miruroApp, m16041H);
        f43273e = c0358t;
        C2211P7 c2211p7 = new C2211P7(miruroApp, m16058f0(), m16041H, c0358t);
        f43274f = c2211p7;
        AbstractC7635F.m13243x(C12201f.f51507e, null, null, new C12192c(miruroApp.getApplicationContext(), c2211p7, null), 3);
        C1777o c1777o = C1777o.f6339a;
        C1777o.m3848c(miruroApp, m16058f0(), c2211p7);
        f43269a = new C12221l1(c2379c1, new C2074Fa(m16041H, new C2695y9(m16058f0(), m16041H)), new C2382c4(miruroApp, m16058f0(), m16041H, c2379c1, c0358t, c2211p7), new C6494c(m16058f0(), m16041H), new C2435g1(m16058f0(), m16041H), new C6507p(m16058f0(), m16041H), c2211p7, new C2075Fb(m16058f0(), m16041H, c0358t), c0358t, new C12234q(miruroApp, m16041H), new C2519m1(m16058f0(), m16041H, c0358t));
    }

    /* renamed from: j0 */
    public static final boolean m16062j0(long j8) {
        long j9 = (j8 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j9) & (j9 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    /* renamed from: k0 */
    public static final boolean m16063k0(AbstractC0954J abstractC0954J) {
        boolean z8 = abstractC0954J.m2051k().f3405h;
        return (((m16050W(abstractC0954J) > 0.0f ? 1 : (m16050W(abstractC0954J) == 0.0f ? 0 : -1)) > 0) && z8) || (m16050W(abstractC0954J) <= 0.0f && !z8);
    }

    /* renamed from: l0 */
    public static final boolean m16064l0(long j8) {
        return (j8 & 9223372034707292159L) != 9205357640488583168L;
    }

    /* renamed from: m0 */
    public static final boolean m16065m0(long j8) {
        return (j8 & 9223372034707292159L) == 9205357640488583168L;
    }

    /* renamed from: n0 */
    public static final long m16066n0(long j8, long j9, float f8) {
        float m6458f0 = AbstractC3489c.m6458f0(Float.intBitsToFloat((int) (j8 >> 32)), Float.intBitsToFloat((int) (j9 >> 32)), f8);
        float m6458f02 = AbstractC3489c.m6458f0(Float.intBitsToFloat((int) (j8 & 4294967295L)), Float.intBitsToFloat((int) (j9 & 4294967295L)), f8);
        return (Float.floatToRawIntBits(m6458f0) << 32) | (Float.floatToRawIntBits(m6458f02) & 4294967295L);
    }

    /* renamed from: o0 */
    public static final C12383e m16067o0(InterfaceC5042c interfaceC5042c, String str) {
        AbstractC12375P c12372m;
        C12386h c12386h = new C12386h();
        interfaceC5042c.mo350c(c12386h);
        C12384f c12384f = c12386h.f52282a;
        AbstractC12375P abstractC12375P = (AbstractC12375P) c12384f.f52276c;
        if (abstractC12375P == null) {
            Object obj = c12384f.f52277d;
            if (obj instanceof Integer) {
                abstractC12375P = AbstractC12375P.f52252b;
            } else if (obj instanceof int[]) {
                abstractC12375P = AbstractC12375P.f52253c;
            } else if (obj instanceof Long) {
                abstractC12375P = AbstractC12375P.f52254d;
            } else if (obj instanceof long[]) {
                abstractC12375P = AbstractC12375P.f52255e;
            } else if (obj instanceof Float) {
                abstractC12375P = AbstractC12375P.f52256f;
            } else if (obj instanceof float[]) {
                abstractC12375P = AbstractC12375P.f52257g;
            } else if (obj instanceof Boolean) {
                abstractC12375P = AbstractC12375P.f52258h;
            } else if (obj instanceof boolean[]) {
                abstractC12375P = AbstractC12375P.f52259i;
            } else if ((obj instanceof String) || obj == null) {
                abstractC12375P = AbstractC12375P.f52260j;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                abstractC12375P = AbstractC12375P.f52261k;
            } else {
                if (obj.getClass().isArray()) {
                    Class<?> componentType = obj.getClass().getComponentType();
                    AbstractC5444k.m9025e(componentType);
                    if (Parcelable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType2 = obj.getClass().getComponentType();
                        AbstractC5444k.m9026f(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        c12372m = new C12371L(componentType2);
                        abstractC12375P = c12372m;
                    }
                }
                if (obj.getClass().isArray()) {
                    Class<?> componentType3 = obj.getClass().getComponentType();
                    AbstractC5444k.m9025e(componentType3);
                    if (Serializable.class.isAssignableFrom(componentType3)) {
                        Class<?> componentType4 = obj.getClass().getComponentType();
                        AbstractC5444k.m9026f(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        c12372m = new C12373N(componentType4);
                        abstractC12375P = c12372m;
                    }
                }
                c12372m = obj instanceof Parcelable ? new C12372M(obj.getClass()) : obj instanceof Enum ? new C12370K(obj.getClass()) : new C12374O(obj.getClass());
                abstractC12375P = c12372m;
            }
        }
        return new C12383e(str, new C12385g(abstractC12375P, c12384f.f52274a, c12384f.f52277d, c12384f.f52275b));
    }

    /* renamed from: p0 */
    public static final int m16068p0(C10263v c10263v, int i8) {
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
                if (m16125d0 == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                int m16068p0 = m16068p0(m16125d0, i8);
                if (m16068p0 == 1) {
                    m16068p0 = 0;
                }
                if (m16068p0 != 0) {
                    return m16068p0;
                }
                if (!c10263v.f43736z) {
                    c10263v.f43736z = true;
                    try {
                        C10257p c10257p = (C10257p) c10263v.m16373y0().f43714k.mo350c(new C10243b(i8));
                        if (c10257p == C10257p.f43720b) {
                            return 1;
                        }
                        if (c10257p == C10257p.f43721c) {
                            return 2;
                        }
                        return c10257p.m16365a(C10256o.f43717o) ? 3 : 4;
                    } finally {
                        c10263v.f43736z = false;
                    }
                }
            } else {
                if (ordinal == 2) {
                    return 2;
                }
                if (ordinal != 3) {
                    throw new C0907f();
                }
            }
        }
        return 1;
    }

    /* renamed from: q0 */
    public static final int m16069q0(C10263v c10263v, int i8) {
        if (!c10263v.f43733A) {
            c10263v.f43733A = true;
            try {
                C10257p c10257p = (C10257p) c10263v.m16373y0().f43713j.mo350c(new C10243b(i8));
                if (c10257p != C10257p.f43720b) {
                    if (c10257p != C10257p.f43721c) {
                        return c10257p.m16365a(C10256o.f43717o) ? 3 : 4;
                    }
                    c10263v.f43733A = false;
                    return 2;
                }
            } finally {
                c10263v.f43733A = false;
            }
        }
        return 1;
    }

    /* renamed from: r0 */
    public static final int m16070r0(C10263v c10263v, int i8) {
        AbstractC7737p abstractC7737p;
        C1373b0 c1373b0;
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
                if (m16125d0 != null) {
                    return m16068p0(m16125d0, i8);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new C0907f();
                }
                AbstractC7737p abstractC7737p2 = c10263v.f31625m;
                if (!abstractC7737p2.f31637y) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC7737p abstractC7737p3 = abstractC7737p2.f31629q;
                C1351G m3016q = AbstractC1382g.m3016q(c10263v);
                loop0: while (true) {
                    abstractC7737p = null;
                    if (m3016q == null) {
                        break;
                    }
                    if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 1024) != 0) {
                        while (abstractC7737p3 != null) {
                            if ((abstractC7737p3.f31627o & 1024) != 0) {
                                AbstractC7737p abstractC7737p4 = abstractC7737p3;
                                C5707d c5707d = null;
                                while (abstractC7737p4 != null) {
                                    if (abstractC7737p4 instanceof C10263v) {
                                        abstractC7737p = abstractC7737p4;
                                        break loop0;
                                    }
                                    if ((abstractC7737p4.f31627o & 1024) != 0 && (abstractC7737p4 instanceof AbstractC1398o)) {
                                        int i9 = 0;
                                        for (AbstractC7737p abstractC7737p5 = ((AbstractC1398o) abstractC7737p4).f4900A; abstractC7737p5 != null; abstractC7737p5 = abstractC7737p5.f31630r) {
                                            if ((abstractC7737p5.f31627o & 1024) != 0) {
                                                i9++;
                                                if (i9 == 1) {
                                                    abstractC7737p4 = abstractC7737p5;
                                                } else {
                                                    if (c5707d == null) {
                                                        c5707d = new C5707d(new AbstractC7737p[16]);
                                                    }
                                                    if (abstractC7737p4 != null) {
                                                        c5707d.m9502b(abstractC7737p4);
                                                        abstractC7737p4 = null;
                                                    }
                                                    c5707d.m9502b(abstractC7737p5);
                                                }
                                            }
                                        }
                                        if (i9 == 1) {
                                        }
                                    }
                                    abstractC7737p4 = AbstractC1382g.m3003d(c5707d);
                                }
                            }
                            abstractC7737p3 = abstractC7737p3.f31629q;
                        }
                    }
                    m3016q = m3016q.m2879s();
                    abstractC7737p3 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
                }
                C10263v c10263v2 = (C10263v) abstractC7737p;
                if (c10263v2 != null) {
                    int ordinal2 = c10263v2.m16374z0().ordinal();
                    if (ordinal2 == 0) {
                        return m16069q0(c10263v2, i8);
                    }
                    if (ordinal2 == 1) {
                        return m16070r0(c10263v2, i8);
                    }
                    if (ordinal2 == 2) {
                        return 2;
                    }
                    if (ordinal2 != 3) {
                        throw new C0907f();
                    }
                    int m16070r0 = m16070r0(c10263v2, i8);
                    int i10 = m16070r0 != 1 ? m16070r0 : 0;
                    return i10 == 0 ? m16069q0(c10263v2, i8) : i10;
                }
            }
        }
        return 1;
    }

    /* renamed from: s0 */
    public static final boolean m16071s0(C10263v c10263v) {
        AbstractC7737p abstractC7737p;
        C1373b0 c1373b0;
        int ordinal = c10263v.m16374z0().ordinal();
        boolean z8 = true;
        if (ordinal != 0) {
            if (ordinal == 1) {
                C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
                if (m16125d0 != null ? m16046M(m16125d0, false) : true) {
                    m16060h0(c10263v);
                }
                z8 = false;
            } else if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new C0907f();
                }
                AbstractC7737p abstractC7737p2 = c10263v.f31625m;
                if (!abstractC7737p2.f31637y) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC7737p abstractC7737p3 = abstractC7737p2.f31629q;
                C1351G m3016q = AbstractC1382g.m3016q(c10263v);
                loop0: while (true) {
                    if (m3016q == null) {
                        abstractC7737p = null;
                        break;
                    }
                    if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 1024) != 0) {
                        while (abstractC7737p3 != null) {
                            if ((abstractC7737p3.f31627o & 1024) != 0) {
                                abstractC7737p = abstractC7737p3;
                                C5707d c5707d = null;
                                while (abstractC7737p != null) {
                                    if (abstractC7737p instanceof C10263v) {
                                        break loop0;
                                    }
                                    if ((abstractC7737p.f31627o & 1024) != 0 && (abstractC7737p instanceof AbstractC1398o)) {
                                        int i8 = 0;
                                        for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                            if ((abstractC7737p4.f31627o & 1024) != 0) {
                                                i8++;
                                                if (i8 == 1) {
                                                    abstractC7737p = abstractC7737p4;
                                                } else {
                                                    if (c5707d == null) {
                                                        c5707d = new C5707d(new AbstractC7737p[16]);
                                                    }
                                                    if (abstractC7737p != null) {
                                                        c5707d.m9502b(abstractC7737p);
                                                        abstractC7737p = null;
                                                    }
                                                    c5707d.m9502b(abstractC7737p4);
                                                }
                                            }
                                        }
                                        if (i8 == 1) {
                                        }
                                    }
                                    abstractC7737p = AbstractC1382g.m3003d(c5707d);
                                }
                            }
                            abstractC7737p3 = abstractC7737p3.f31629q;
                        }
                    }
                    m3016q = m3016q.m2879s();
                    abstractC7737p3 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
                }
                C10263v c10263v2 = (C10263v) abstractC7737p;
                if (c10263v2 != null) {
                    EnumC10262u m16374z0 = c10263v2.m16374z0();
                    z8 = m16076x0(c10263v2, c10263v);
                    if (z8 && m16374z0 != c10263v2.m16374z0()) {
                        m16073u0(c10263v2);
                    }
                } else {
                    if (((Boolean) ((C6094b) ((C1660z) AbstractC1382g.m3017r(c10263v)).getFocusOwner()).f24513a.mo3i(null, null)).booleanValue()) {
                        m16060h0(c10263v);
                    }
                    z8 = false;
                }
            }
        }
        if (z8) {
            m16073u0(c10263v);
        }
        return z8;
    }

    /* renamed from: t0 */
    public static double m16072t0(double d8, double d9) {
        double max = Math.max(d8, d9);
        if (max != d9) {
            d8 = d9;
        }
        return (max + 5.0d) / (d8 + 5.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [Y.d] */
    /* renamed from: u0 */
    public static final void m16073u0(C10263v c10263v) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C1351G m3016q = AbstractC1382g.m3016q(c10263v);
        AbstractC7737p abstractC7737p2 = abstractC7737p;
        while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 5120) != 0) {
                while (abstractC7737p2 != null) {
                    int i8 = abstractC7737p2.f31627o;
                    if ((i8 & 5120) != 0) {
                        if (abstractC7737p2 != abstractC7737p && (i8 & 1024) != 0) {
                            return;
                        }
                        if ((i8 & 4096) != 0) {
                            AbstractC1398o abstractC1398o = abstractC7737p2;
                            ?? r42 = 0;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof InterfaceC10244c) {
                                    InterfaceC10244c interfaceC10244c = (InterfaceC10244c) abstractC1398o;
                                    interfaceC10244c.mo2992A(m16056d0(interfaceC10244c));
                                } else if ((abstractC1398o.f31627o & 4096) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                    int i9 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r42 = r42;
                                    while (abstractC7737p3 != null) {
                                        if ((abstractC7737p3.f31627o & 4096) != 0) {
                                            i9++;
                                            r42 = r42;
                                            if (i9 == 1) {
                                                abstractC1398o = abstractC7737p3;
                                            } else {
                                                if (r42 == 0) {
                                                    r42 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r42.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r42.m9502b(abstractC7737p3);
                                            }
                                        }
                                        abstractC7737p3 = abstractC7737p3.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r42 = r42;
                                    }
                                    if (i9 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r42);
                            }
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
    }

    /* renamed from: v0 */
    public static final boolean m16074v0(C10263v c10263v) {
        Boolean m16075w0 = m16075w0(c10263v, 7);
        if (m16075w0 != null) {
            return m16075w0.booleanValue();
        }
        return false;
    }

    /* renamed from: w0 */
    public static final Boolean m16075w0(C10263v c10263v, int i8) {
        Boolean valueOf;
        C0287d m15010K = AbstractC8970b.m15010K(c10263v);
        C10264w c10264w = new C10264w(c10263v, 1);
        try {
            if (m15010K.f934a) {
                C0287d.m640a(m15010K);
            }
            m15010K.f934a = true;
            ((C5707d) m15010K.f936c).m9502b(c10264w);
            int m18602c = AbstractC11375i.m18602c(m16070r0(c10263v, i8));
            if (m18602c != 0) {
                if (m18602c != 1) {
                    if (m18602c == 2) {
                        valueOf = Boolean.TRUE;
                    } else if (m18602c != 3) {
                        throw new C0907f();
                    }
                }
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(m16071s0(c10263v));
            }
            return valueOf;
        } finally {
            C0287d.m641b(m15010K);
        }
    }

    /* renamed from: x0 */
    public static final boolean m16076x0(C10263v c10263v, C10263v c10263v2) {
        AbstractC7737p abstractC7737p;
        AbstractC7737p abstractC7737p2;
        C1373b0 c1373b0;
        C1373b0 c1373b02;
        AbstractC7737p abstractC7737p3 = c10263v2.f31625m;
        if (!abstractC7737p3.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p4 = abstractC7737p3.f31629q;
        C1351G m3016q = AbstractC1382g.m3016q(c10263v2);
        loop0: while (true) {
            if (m3016q == null) {
                abstractC7737p = null;
                break;
            }
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 1024) != 0) {
                while (abstractC7737p4 != null) {
                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                        abstractC7737p = abstractC7737p4;
                        C5707d c5707d = null;
                        while (abstractC7737p != null) {
                            if (abstractC7737p instanceof C10263v) {
                                break loop0;
                            }
                            if ((abstractC7737p.f31627o & 1024) != 0 && (abstractC7737p instanceof AbstractC1398o)) {
                                int i8 = 0;
                                for (AbstractC7737p abstractC7737p5 = ((AbstractC1398o) abstractC7737p).f4900A; abstractC7737p5 != null; abstractC7737p5 = abstractC7737p5.f31630r) {
                                    if ((abstractC7737p5.f31627o & 1024) != 0) {
                                        i8++;
                                        if (i8 == 1) {
                                            abstractC7737p = abstractC7737p5;
                                        } else {
                                            if (c5707d == null) {
                                                c5707d = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p != null) {
                                                c5707d.m9502b(abstractC7737p);
                                                abstractC7737p = null;
                                            }
                                            c5707d.m9502b(abstractC7737p5);
                                        }
                                    }
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC7737p = AbstractC1382g.m3003d(c5707d);
                        }
                    }
                    abstractC7737p4 = abstractC7737p4.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p4 = (m3016q == null || (c1373b02 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b02.f4810e;
        }
        if (!AbstractC5444k.m9023c(abstractC7737p, c10263v)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int ordinal = c10263v.m16374z0().ordinal();
        EnumC10262u enumC10262u = EnumC10262u.f43730n;
        if (ordinal == 0) {
            m16060h0(c10263v2);
            c10263v.m16372D0(enumC10262u);
            return true;
        }
        if (ordinal == 1) {
            if (AbstractC10108l.m16125d0(c10263v) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
            if (m16125d0 != null ? m16046M(m16125d0, false) : true) {
                m16060h0(c10263v2);
                return true;
            }
        } else if (ordinal != 2) {
            if (ordinal != 3) {
                throw new C0907f();
            }
            AbstractC7737p abstractC7737p6 = c10263v.f31625m;
            if (!abstractC7737p6.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC7737p abstractC7737p7 = abstractC7737p6.f31629q;
            C1351G m3016q2 = AbstractC1382g.m3016q(c10263v);
            loop4: while (true) {
                if (m3016q2 == null) {
                    abstractC7737p2 = null;
                    break;
                }
                if ((((AbstractC7737p) m3016q2.f4651J.f4811f).f31628p & 1024) != 0) {
                    while (abstractC7737p7 != null) {
                        if ((abstractC7737p7.f31627o & 1024) != 0) {
                            abstractC7737p2 = abstractC7737p7;
                            C5707d c5707d2 = null;
                            while (abstractC7737p2 != null) {
                                if (abstractC7737p2 instanceof C10263v) {
                                    break loop4;
                                }
                                if ((abstractC7737p2.f31627o & 1024) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                                    int i9 = 0;
                                    for (AbstractC7737p abstractC7737p8 = ((AbstractC1398o) abstractC7737p2).f4900A; abstractC7737p8 != null; abstractC7737p8 = abstractC7737p8.f31630r) {
                                        if ((abstractC7737p8.f31627o & 1024) != 0) {
                                            i9++;
                                            if (i9 == 1) {
                                                abstractC7737p2 = abstractC7737p8;
                                            } else {
                                                if (c5707d2 == null) {
                                                    c5707d2 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC7737p2 != null) {
                                                    c5707d2.m9502b(abstractC7737p2);
                                                    abstractC7737p2 = null;
                                                }
                                                c5707d2.m9502b(abstractC7737p8);
                                            }
                                        }
                                    }
                                    if (i9 == 1) {
                                    }
                                }
                                abstractC7737p2 = AbstractC1382g.m3003d(c5707d2);
                            }
                        }
                        abstractC7737p7 = abstractC7737p7.f31629q;
                    }
                }
                m3016q2 = m3016q2.m2879s();
                abstractC7737p7 = (m3016q2 == null || (c1373b0 = m3016q2.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
            }
            C10263v c10263v3 = (C10263v) abstractC7737p2;
            if (c10263v3 == null && ((Boolean) ((C6094b) ((C1660z) AbstractC1382g.m3017r(c10263v)).getFocusOwner()).f24513a.mo3i(null, null)).booleanValue()) {
                m16060h0(c10263v2);
                c10263v.m16372D0(enumC10262u);
                return true;
            }
            if (c10263v3 != null && m16076x0(c10263v3, c10263v)) {
                boolean m16076x0 = m16076x0(c10263v, c10263v2);
                if (c10263v.m16374z0() != enumC10262u) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (m16076x0) {
                    m16073u0(c10263v3);
                }
                return m16076x0;
            }
        }
        return false;
    }

    /* renamed from: y0 */
    public static final InterfaceC7738q m16077y0(InterfaceC7738q interfaceC7738q, InterfaceC11945D0 interfaceC11945D0, EnumC11999d0 enumC11999d0, boolean z8, boolean z9, InterfaceC11990a0 interfaceC11990a0, C0013n c0013n, C0976o c0976o, C5155q c5155q, int i8) {
        InterfaceC11693s0 interfaceC11693s0;
        InterfaceC11945D0 interfaceC11945D02;
        EnumC11999d0 enumC11999d02;
        C0976o c0976o2 = (i8 & 64) != 0 ? null : c0976o;
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        C11689q0 c11689q0 = (C11689q0) c5155q.m8530l(AbstractC11691r0.f49505a);
        if (c11689q0 != null) {
            c5155q.m8506Y(1586021609);
            boolean m8520g = c5155q.m8520g(context) | c5155q.m8520g(c11689q0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C11684o(context, c11689q0);
                c5155q.m8525i0(m8497O);
            }
            interfaceC11693s0 = (C11684o) m8497O;
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(1586120933);
            c5155q.m8536q(false);
            interfaceC11693s0 = C11687p0.f49490n;
        }
        InterfaceC11693s0 interfaceC11693s02 = interfaceC11693s0;
        EnumC11999d0 enumC11999d03 = EnumC11999d0.f50656m;
        InterfaceC7738q mo483j = interfaceC7738q.mo483j(enumC11999d0 == enumC11999d03 ? AbstractC11626A.f49288c : AbstractC11626A.f49287b).mo483j(interfaceC11693s02.mo18900d());
        boolean z10 = !z9;
        if (((EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l)) != EnumC6458m.f26000n || enumC11999d0 == enumC11999d03) {
            interfaceC11945D02 = interfaceC11945D0;
            enumC11999d02 = enumC11999d0;
        } else {
            interfaceC11945D02 = interfaceC11945D0;
            enumC11999d02 = enumC11999d0;
            z10 = z9;
        }
        return AbstractC6072a.m10188b(mo483j, interfaceC11945D02, enumC11999d02, interfaceC11693s02, z8, z10, interfaceC11990a0, c0013n, c0976o2);
    }

    /* renamed from: z0 */
    public static void m16078z0(Window window, boolean z8) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 35) {
            AbstractC10944h.m17858c(window, z8);
        } else if (i8 >= 30) {
            AbstractC10266a.m16377c(window, z8);
        } else {
            AbstractC6453h.m11074C(window, z8);
        }
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: A */
    public char mo16079A(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return mo15794k();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: B */
    public abstract short mo15785B();

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: C */
    public String mo15786C() {
        m16085V();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: D */
    public float mo15787D() {
        m16085V();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: E */
    public double mo15788E() {
        m16085V();
        throw null;
    }

    /* renamed from: Q */
    public abstract Typeface mo16080Q(Context context, C9557e c9557e, Resources resources, int i8);

    /* renamed from: R */
    public abstract Typeface mo16081R(Context context, C10684i[] c10684iArr, int i8);

    /* renamed from: S */
    public Typeface mo16082S(Context context, List list, int i8) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* renamed from: T */
    public Typeface mo16083T(Context context, InputStream inputStream) {
        File m16129h0 = AbstractC10108l.m16129h0(context);
        if (m16129h0 == null) {
            return null;
        }
        try {
            if (AbstractC10108l.m16118U(m16129h0, inputStream)) {
                return Typeface.createFromFile(m16129h0.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m16129h0.delete();
        }
    }

    /* renamed from: U */
    public Typeface mo16084U(Context context, Resources resources, int i8, String str, int i9) {
        File m16129h0 = AbstractC10108l.m16129h0(context);
        if (m16129h0 == null) {
            return null;
        }
        try {
            if (AbstractC10108l.m16117T(m16129h0, resources, i8)) {
                return Typeface.createFromFile(m16129h0.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m16129h0.delete();
        }
    }

    /* renamed from: V */
    public void m16085V() {
        throw new C10808d(AbstractC5458y.m9035a(getClass()) + " can't retrieve untyped values");
    }

    /* renamed from: Y */
    public C10684i mo16086Y(C10684i[] c10684iArr, int i8) {
        C5429g c5429g = new C5429g(26);
        int i9 = (i8 & 1) == 0 ? 400 : 700;
        boolean z8 = (i8 & 2) != 0;
        C10684i c10684i = null;
        int i10 = Integer.MAX_VALUE;
        for (C10684i c10684i2 : c10684iArr) {
            int abs = (Math.abs(c5429g.m8985g0(c10684i2) - i9) * 2) + (c5429g.m8986h0(c10684i2) == z8 ? 0 : 1);
            if (c10684i == null || i10 > abs) {
                c10684i = c10684i2;
                i10 = abs;
            }
        }
        return c10684i;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: a */
    public InterfaceC11321a mo15789a(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return this;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: b */
    public void mo16087b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: e */
    public abstract long mo15790e();

    @Override // p406u7.InterfaceC11321a
    /* renamed from: f */
    public boolean mo16088f(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15792h();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: g */
    public Object mo15791g(KSerializer kSerializer) {
        return AbstractC6569A.m11632J(this, kSerializer);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: h */
    public boolean mo15792h() {
        m16085V();
        throw null;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: i */
    public String mo16089i(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15786C();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: j */
    public boolean mo15793j() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: k */
    public char mo15794k() {
        m16085V();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: l */
    public int mo15795l(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "enumDescriptor");
        m16085V();
        throw null;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: m */
    public byte mo16090m(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return mo15798y();
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: o */
    public long mo16091o(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15790e();
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: p */
    public Decoder mo16092p(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return mo15796r(c11576u.mo15783k(i8));
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: q */
    public Object mo16093q(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        if (kSerializer.getDescriptor().mo15781i() || mo15793j()) {
            return mo15791g(kSerializer);
        }
        return null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: r */
    public Decoder mo15796r(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return this;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: s */
    public double mo16094s(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15788E();
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: u */
    public Object mo16095u(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        return mo15791g(kSerializer);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: v */
    public abstract int mo15797v();

    @Override // p406u7.InterfaceC11321a
    /* renamed from: w */
    public int mo16096w(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15797v();
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: x */
    public float mo16097x(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return mo15787D();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: y */
    public abstract byte mo15798y();

    @Override // p406u7.InterfaceC11321a
    /* renamed from: z */
    public short mo16098z(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return mo15785B();
    }
}
