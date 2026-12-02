package p316k1;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Size;
import android.util.SizeF;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.C6074i;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.p231ui.focus.C6094b;
import androidx.lifecycle.C6208c0;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.chromium.net.UrlRequest;
import p006A6.AbstractC0176a;
import p008B.AbstractC0203L;
import p008B.C0247o0;
import p008B.C0263w0;
import p009B0.C0287d;
import p009B0.C0292i;
import p017C.C0414n;
import p035E.C0699p;
import p035E.C0703r;
import p035E.C0705s;
import p035E.InterfaceC0707t;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.AbstractC1023f;
import p053G0.C1183h;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p069I.AbstractC1517a;
import p070I0.C1660z;
import p071I1.C1678P;
import p102L6.EnumC2975a;
import p106M1.C2996a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p195W6.C5457x;
import p206Y.C5707d;
import p241b7.AbstractC6437i;
import p247c4.C6491A;
import p247c4.C6505n;
import p266e7.AbstractC7056w;
import p295i0.AbstractC7737p;
import p295i0.AbstractC7739r;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p307j1.AbstractC8889a;
import p307j1.AbstractC8902n;
import p307j1.C8908t;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.C10246e;
import p342n0.C10263v;
import p342n0.EnumC10262u;
import p350o0.AbstractC10331a;
import p350o0.C10334d;
import p350o0.C10335e;
import p359p0.AbstractC10503K;
import p394t1.AbstractC10914J;
import p394t1.C10913I;
import p394t1.InterfaceC10948j;
import p415w.C11633D0;
import p415w.C11661c0;
import p422w6.AbstractC11834a;
import p422w6.C11835b;
import p423w7.InterfaceC11855l;
import p423w7.InterfaceC11861r;
import p430x6.C11899a;
import p430x6.C11900b;
import p443z1.C12335g;
import p443z1.C12337h;
import p443z1.C12344l;
import p445z3.C12378T;
import p445z3.C12397s;
import p445z3.InterfaceC12376Q;
import p449z7.C12503x;

/* renamed from: k1.b */
/* loaded from: classes.dex */
public abstract class AbstractC8970b {

    /* renamed from: b */
    public static boolean f37550b = false;

    /* renamed from: c */
    public static Method f37551c = null;

    /* renamed from: d */
    public static boolean f37552d = false;

    /* renamed from: e */
    public static Field f37553e;

    /* renamed from: a */
    public final /* synthetic */ int f37554a;

    public /* synthetic */ AbstractC8970b(int i8) {
        this.f37554a = i8;
    }

    /* renamed from: A */
    public static Object m15001A(Context context, Class cls) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            return AbstractC8889a.m14762b(context, cls);
        }
        String m14763c = i8 >= 23 ? AbstractC8889a.m14763c(context, cls) : (String) AbstractC8969a.f37549a.get(cls);
        if (m14763c != null) {
            return context.getSystemService(m14763c);
        }
        return null;
    }

    /* renamed from: C */
    public static InterfaceC7738q m15002C(InterfaceC7738q interfaceC7738q, C11633D0 c11633d0) {
        return AbstractC7739r.m13358a(interfaceC7738q, new C6074i(c11633d0, false));
    }

    /* renamed from: D */
    public static final void m15003D(C10263v c10263v) {
        C10246e c10246e = ((C6094b) ((C1660z) AbstractC1382g.m3017r(c10263v)).getFocusOwner()).f24519g;
        c10246e.m16364b(c10246e.f43692c, c10263v);
    }

    /* renamed from: E */
    public static final boolean m15004E(int i8, C10334d c10334d, C10334d c10334d2) {
        float f8 = c10334d.f44135a;
        float f9 = c10334d.f44137c;
        if (i8 == 3) {
            float f10 = c10334d2.f44137c;
            float f11 = c10334d2.f44135a;
            return (f10 > f9 || f11 >= f9) && f11 > f8;
        }
        if (i8 == 4) {
            float f12 = c10334d2.f44135a;
            float f13 = c10334d2.f44137c;
            return (f12 < f8 || f13 <= f8) && f13 < f9;
        }
        float f14 = c10334d.f44136b;
        float f15 = c10334d.f44138d;
        if (i8 == 5) {
            float f16 = c10334d2.f44138d;
            float f17 = c10334d2.f44136b;
            return (f16 > f15 || f17 >= f15) && f17 > f14;
        }
        if (i8 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f18 = c10334d2.f44136b;
        float f19 = c10334d2.f44138d;
        return (f18 < f14 || f19 <= f14) && f19 < f15;
    }

    /* renamed from: F */
    public static final long m15005F(int i8, C10334d c10334d, C10334d c10334d2) {
        float f8;
        float f9;
        float f10;
        float m16542c;
        float m16542c2;
        float f11 = c10334d2.f44136b;
        float f12 = c10334d2.f44135a;
        if (i8 != 3) {
            if (i8 == 4) {
                f8 = f12 - c10334d.f44137c;
            } else if (i8 == 5) {
                f9 = c10334d.f44136b;
                f10 = c10334d2.f44138d;
            } else {
                if (i8 != 6) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f8 = f11 - c10334d.f44138d;
            }
            long abs = (long) Math.abs(Math.max(0.0f, f8));
            if (i8 == 3 || i8 == 4) {
                float f13 = 2;
                m16542c = (c10334d.m16542c() / f13) + c10334d.f44136b;
                m16542c2 = (c10334d2.m16542c() / f13) + f11;
            } else {
                if (i8 != 5 && i8 != 6) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f14 = 2;
                m16542c = (c10334d.m16543d() / f14) + c10334d.f44135a;
                m16542c2 = (c10334d2.m16543d() / f14) + f12;
            }
            long abs2 = (long) Math.abs(m16542c - m16542c2);
            return (abs2 * abs2) + (13 * abs * abs);
        }
        f9 = c10334d.f44135a;
        f10 = c10334d2.f44137c;
        f8 = f9 - f10;
        long abs3 = (long) Math.abs(Math.max(0.0f, f8));
        if (i8 == 3) {
            if (i8 != 5) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f142 = 2;
            m16542c = (c10334d.m16543d() / f142) + c10334d.f44135a;
            m16542c2 = (c10334d2.m16543d() / f142) + f12;
            long abs22 = (long) Math.abs(m16542c - m16542c2);
            return (abs22 * abs22) + (13 * abs3 * abs3);
        }
        float f132 = 2;
        m16542c = (c10334d.m16542c() / f132) + c10334d.f44136b;
        m16542c2 = (c10334d2.m16542c() / f132) + f11;
        long abs222 = (long) Math.abs(m16542c - m16542c2);
        return (abs222 * abs222) + (13 * abs3 * abs3);
    }

    /* renamed from: G */
    public static boolean m15006G(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* renamed from: H */
    public static final boolean m15007H(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        config2 = Bitmap.Config.HARDWARE;
        return config == config2;
    }

    /* renamed from: I */
    public static final boolean m15008I(C10335e c10335e) {
        float m16523b = AbstractC10331a.m16523b(c10335e.f44143e);
        long j8 = c10335e.f44143e;
        if (m16523b != AbstractC10331a.m16524c(j8)) {
            return false;
        }
        float m16523b2 = AbstractC10331a.m16523b(j8);
        long j9 = c10335e.f44144f;
        if (m16523b2 != AbstractC10331a.m16523b(j9) || AbstractC10331a.m16523b(j8) != AbstractC10331a.m16524c(j9)) {
            return false;
        }
        float m16523b3 = AbstractC10331a.m16523b(j8);
        long j10 = c10335e.f44145g;
        if (m16523b3 != AbstractC10331a.m16523b(j10) || AbstractC10331a.m16523b(j8) != AbstractC10331a.m16524c(j10)) {
            return false;
        }
        float m16523b4 = AbstractC10331a.m16523b(j8);
        long j11 = c10335e.f44146h;
        return m16523b4 == AbstractC10331a.m16523b(j11) && AbstractC10331a.m16523b(j8) == AbstractC10331a.m16524c(j11);
    }

    /* renamed from: J */
    public static final C11633D0 m15009J(C5155q c5155q) {
        int i8 = 0;
        Object[] objArr = new Object[0];
        C6505n c6505n = C11633D0.f49300i;
        boolean m8516e = c5155q.m8516e(0);
        Object m8497O = c5155q.m8497O();
        if (m8516e || m8497O == C5145l.f20694a) {
            m8497O = new C11661c0(i8, 2);
            c5155q.m8525i0(m8497O);
        }
        return (C11633D0) AbstractC3489c.m6472m0(objArr, c6505n, (InterfaceC5040a) m8497O, c5155q, 0, 4);
    }

    /* renamed from: K */
    public static final C0287d m15010K(C10263v c10263v) {
        return ((C6094b) ((C1660z) AbstractC1382g.m3017r(c10263v)).getFocusOwner()).f24520h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0095, code lost:
    
        if (p195W6.AbstractC5444k.m9023c((p035E.C0705s) p008B.AbstractC0203L.m500a(r4, r0), (p035E.C0705s) p008B.AbstractC0203L.m500a(r9, r0)) != false) goto L92;
     */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15011L(C10263v c10263v, int i8, InterfaceC5042c interfaceC5042c) {
        int i9;
        Object obj;
        AbstractC7737p abstractC7737p;
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p2 = c10263v.f31625m;
        if (!abstractC7737p2.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p3 = abstractC7737p2.f31629q;
        C1351G m3016q = AbstractC1382g.m3016q(c10263v);
        loop0: while (true) {
            i9 = 1;
            obj = null;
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
                                int i10 = 0;
                                for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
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
                                if (i10 == 1) {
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
            C1183h c1183h = AbstractC1023f.f3669a;
        }
        C0705s c0705s = (C0705s) AbstractC0203L.m500a(c10263v, AbstractC1023f.f3669a);
        if (c0705s != null) {
            if (i8 == 5) {
                i9 = 5;
            } else if (i8 == 6) {
                i9 = 6;
            } else if (i8 == 3) {
                i9 = 3;
            } else if (i8 == 4) {
                i9 = 4;
            } else if (i8 == 1) {
                i9 = 2;
            } else if (i8 != 2) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            InterfaceC0707t interfaceC0707t = c0705s.f2485m;
            if (interfaceC0707t.mo981a() <= 0 || !interfaceC0707t.mo983c()) {
                return interfaceC5042c.mo350c(C0705s.f2484r);
            }
            int mo982b = c0705s.m1577o(i9) ? interfaceC0707t.mo982b() : interfaceC0707t.mo985e();
            C5457x c5457x = new C5457x();
            C0292i c0292i = c0705s.f2486n;
            c0292i.getClass();
            C0699p c0699p = new C0699p(mo982b, mo982b);
            C5707d c5707d2 = c0292i.f952a;
            c5707d2.m9502b(c0699p);
            c5457x.f22113m = c0699p;
            while (obj == null && c0705s.m1576i((C0699p) c5457x.f22113m, i9)) {
                C0699p c0699p2 = (C0699p) c5457x.f22113m;
                int i11 = c0699p2.f2460a;
                boolean m1577o = c0705s.m1577o(i9);
                int i12 = c0699p2.f2461b;
                if (m1577o) {
                    i12++;
                } else {
                    i11--;
                }
                C0699p c0699p3 = new C0699p(i11, i12);
                c5707d2.m9502b(c0699p3);
                c5707d2.m9513m((C0699p) c5457x.f22113m);
                c5457x.f22113m = c0699p3;
                interfaceC0707t.mo984d();
                obj = interfaceC5042c.mo350c(new C0703r(c0705s, c5457x, i9));
            }
            c5707d2.m9513m((C0699p) c5457x.f22113m);
            interfaceC0707t.mo984d();
            return obj;
        }
        return null;
    }

    /* renamed from: M */
    public static final boolean m15012M(int i8, C0247o0 c0247o0, C10263v c10263v, C10334d c10334d) {
        C10263v m15031p;
        C5707d c5707d = new C5707d(new C10263v[16]);
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C5707d c5707d2 = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        if (abstractC7737p2 == null) {
            AbstractC1382g.m3000a(c5707d2, abstractC7737p);
        } else {
            c5707d2.m9502b(abstractC7737p2);
        }
        while (c5707d2.m9512l()) {
            AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d2.m9514n(c5707d2.f22632o - 1);
            if ((abstractC7737p3.f31628p & 1024) == 0) {
                AbstractC1382g.m3000a(c5707d2, abstractC7737p3);
            } else {
                while (true) {
                    if (abstractC7737p3 == null) {
                        break;
                    }
                    if ((abstractC7737p3.f31627o & 1024) != 0) {
                        C5707d c5707d3 = null;
                        while (abstractC7737p3 != null) {
                            if (abstractC7737p3 instanceof C10263v) {
                                C10263v c10263v2 = (C10263v) abstractC7737p3;
                                if (c10263v2.f31637y) {
                                    c5707d.m9502b(c10263v2);
                                }
                            } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                int i9 = 0;
                                for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        i9++;
                                        if (i9 == 1) {
                                            abstractC7737p3 = abstractC7737p4;
                                        } else {
                                            if (c5707d3 == null) {
                                                c5707d3 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p3 != null) {
                                                c5707d3.m9502b(abstractC7737p3);
                                                abstractC7737p3 = null;
                                            }
                                            c5707d3.m9502b(abstractC7737p4);
                                        }
                                    }
                                }
                                if (i9 == 1) {
                                }
                            }
                            abstractC7737p3 = AbstractC1382g.m3003d(c5707d3);
                        }
                    } else {
                        abstractC7737p3 = abstractC7737p3.f31630r;
                    }
                }
            }
        }
        while (c5707d.m9512l() && (m15031p = m15031p(c5707d, c10334d, i8)) != null) {
            if (m15031p.m16373y0().f43704a) {
                return ((Boolean) c0247o0.mo350c(m15031p)).booleanValue();
            }
            if (m15035t(i8, c0247o0, m15031p, c10334d)) {
                return true;
            }
            c5707d.m9513m(m15031p);
        }
        return false;
    }

    /* renamed from: Q */
    public static InterfaceC7738q m15013Q(InterfaceC7738q interfaceC7738q, float f8, AbstractC1517a abstractC1517a) {
        boolean z8 = Float.compare(f8, (float) 0) > 0;
        long j8 = AbstractC10503K.f44614a;
        return (Float.compare(f8, (float) 0) > 0 || z8) ? interfaceC7738q.mo483j(new ShadowGraphicsLayerElement(f8, abstractC1517a, z8, j8, j8)) : interfaceC7738q;
    }

    /* renamed from: S */
    public static final Boolean m15014S(int i8, C0247o0 c0247o0, C10263v c10263v, C10334d c10334d) {
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
                if (m16125d0 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int ordinal2 = m16125d0.m16374z0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean m15014S = m15014S(i8, c0247o0, m16125d0, c10334d);
                        if (!AbstractC5444k.m9023c(m15014S, Boolean.FALSE)) {
                            return m15014S;
                        }
                        if (c10334d == null) {
                            if (m16125d0.m16374z0() != EnumC10262u.f43730n) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            C10263v m16123b0 = AbstractC10108l.m16123b0(m16125d0);
                            if (m16123b0 == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            c10334d = AbstractC10108l.m16124c0(m16123b0);
                        }
                        return Boolean.valueOf(m15035t(i8, c0247o0, c10263v, c10334d));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            throw new C0907f();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (c10334d == null) {
                    c10334d = AbstractC10108l.m16124c0(m16125d0);
                }
                return Boolean.valueOf(m15035t(i8, c0247o0, c10263v, c10334d));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return c10263v.m16373y0().f43704a ? (Boolean) c0247o0.mo350c(c10263v) : c10334d == null ? Boolean.valueOf(m15032q(c10263v, i8, c0247o0)) : Boolean.valueOf(m15012M(i8, c0247o0, c10263v, c10334d));
                }
                throw new C0907f();
            }
        }
        return Boolean.valueOf(m15032q(c10263v, i8, c0247o0));
    }

    /* renamed from: T */
    public static InterfaceC7738q m15015T(InterfaceC7738q interfaceC7738q, C11633D0 c11633d0) {
        return AbstractC7739r.m13358a(interfaceC7738q, new C6074i(c11633d0, true));
    }

    /* renamed from: a */
    public static final void m15016a(int i8, InterfaceC5042c interfaceC5042c, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i9;
        c5155q.m8509a0(-932836462);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4759u.m7893n(c5155q, AbstractC6092a.m10252a(interfaceC7738q, interfaceC5042c));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(interfaceC7738q, interfaceC5042c, i8, 9);
        }
    }

    /* renamed from: b */
    public static final long m15017b(float f8, float f9) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
        int i8 = AbstractC10331a.f44128b;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0084 -> B:13:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0087 -> B:13:0x0067). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15018c(List list, C12344l c12344l, AbstractC3097c abstractC3097c) {
        C12335g c12335g;
        int i8;
        List list2;
        C5457x c5457x;
        Iterator it;
        Throwable th;
        if (abstractC3097c instanceof C12335g) {
            c12335g = (C12335g) abstractC3097c;
            int i9 = c12335g.f52102s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12335g.f52102s = i9 - Integer.MIN_VALUE;
                Object obj = c12335g.f52101r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12335g.f52102s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList = new ArrayList();
                    C12337h c12337h = new C12337h(list, arrayList, null);
                    c12335g.f52099p = arrayList;
                    c12335g.f52102s = 1;
                    if (c12344l.m19571a(c12337h, c12335g) == obj2) {
                        return obj2;
                    }
                    list2 = arrayList;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = c12335g.f52100q;
                        c5457x = (C5457x) c12335g.f52099p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (Throwable th2) {
                            Object obj3 = c5457x.f22113m;
                            if (obj3 == null) {
                                c5457x.f22113m = th2;
                            } else {
                                AbstractC7972S3.m13597l((Throwable) obj3, th2);
                            }
                        }
                        while (it.hasNext()) {
                            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) it.next();
                            c12335g.f52099p = c5457x;
                            c12335g.f52100q = it;
                            c12335g.f52102s = 2;
                            if (interfaceC5042c.mo350c(c12335g) == obj2) {
                                return obj2;
                            }
                        }
                        th = (Throwable) c5457x.f22113m;
                        if (th == null) {
                            return C0900B.f3255a;
                        }
                        throw th;
                    }
                    list2 = (List) c12335g.f52099p;
                    AbstractC4759u.m7881Y(obj);
                }
                c5457x = new C5457x();
                it = list2.iterator();
                while (it.hasNext()) {
                }
                th = (Throwable) c5457x.f22113m;
                if (th == null) {
                }
            }
        }
        c12335g = new C12335g(abstractC3097c);
        Object obj4 = c12335g.f52101r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12335g.f52102s;
        if (i8 != 0) {
        }
        c5457x = new C5457x();
        it = list2.iterator();
        while (it.hasNext()) {
        }
        th = (Throwable) c5457x.f22113m;
        if (th == null) {
        }
    }

    /* renamed from: d */
    public static final InterfaceC11855l m15019d(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "<this>");
        InterfaceC11855l interfaceC11855l = decoder instanceof InterfaceC11855l ? (InterfaceC11855l) decoder : null;
        if (interfaceC11855l != null) {
            return interfaceC11855l;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + AbstractC5458y.m9035a(decoder.getClass()));
    }

    /* renamed from: e */
    public static final InterfaceC11861r m15020e(Encoder encoder) {
        AbstractC5444k.m9028h(encoder, "<this>");
        InterfaceC11861r interfaceC11861r = encoder instanceof InterfaceC11861r ? (InterfaceC11861r) encoder : null;
        if (interfaceC11861r != null) {
            return interfaceC11861r;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + AbstractC5458y.m9035a(encoder.getClass()));
    }

    /* renamed from: f */
    public static final boolean m15021f(C10334d c10334d, C10334d c10334d2, C10334d c10334d3, int i8) {
        float f8;
        float f9;
        if (m15022g(i8, c10334d3, c10334d) || !m15022g(i8, c10334d2, c10334d)) {
            return false;
        }
        float f10 = c10334d3.f44136b;
        float f11 = c10334d3.f44138d;
        float f12 = c10334d3.f44135a;
        float f13 = c10334d3.f44137c;
        float f14 = c10334d.f44138d;
        float f15 = c10334d.f44136b;
        float f16 = c10334d.f44137c;
        float f17 = c10334d.f44135a;
        if (i8 == 3) {
            if (f17 < f13) {
                return true;
            }
        } else if (i8 == 4) {
            if (f16 > f12) {
                return true;
            }
        } else if (i8 == 5) {
            if (f15 < f11) {
                return true;
            }
        } else {
            if (i8 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f14 > f10) {
                return true;
            }
        }
        if (i8 == 3 || i8 == 4) {
            return true;
        }
        if (i8 == 3) {
            f8 = f17 - c10334d2.f44137c;
        } else if (i8 == 4) {
            f8 = c10334d2.f44135a - f16;
        } else if (i8 == 5) {
            f8 = f15 - c10334d2.f44138d;
        } else {
            if (i8 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f8 = c10334d2.f44136b - f14;
        }
        float max = Math.max(0.0f, f8);
        if (i8 == 3) {
            f9 = f17 - f12;
        } else if (i8 == 4) {
            f9 = f13 - f16;
        } else if (i8 == 5) {
            f9 = f15 - f10;
        } else {
            if (i8 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f9 = f11 - f14;
        }
        return max < Math.max(1.0f, f9);
    }

    /* renamed from: g */
    public static final boolean m15022g(int i8, C10334d c10334d, C10334d c10334d2) {
        if (i8 == 3 || i8 == 4) {
            return c10334d.f44138d > c10334d2.f44136b && c10334d.f44136b < c10334d2.f44138d;
        }
        if (i8 == 5 || i8 == 6) {
            return c10334d.f44137c > c10334d2.f44135a && c10334d.f44135a < c10334d2.f44137c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: h */
    public static final Bundle m15023h(C0911j... c0911jArr) {
        Bundle bundle = new Bundle(c0911jArr.length);
        for (C0911j c0911j : c0911jArr) {
            String str = (String) c0911j.f3268m;
            Object obj = c0911j.f3269n;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                AbstractC5444k.m9025e(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                AbstractC6581D.m11796u(bundle, str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                AbstractC6581D.m11797v(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    /* renamed from: i */
    public static void m15024i(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: j */
    public static int m15025j(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : C8908t.m14854b(context).m14855a() ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    /* renamed from: k */
    public static final void m15026k(C10263v c10263v, C5707d c5707d) {
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C5707d c5707d2 = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        if (abstractC7737p2 == null) {
            AbstractC1382g.m3000a(c5707d2, abstractC7737p);
        } else {
            c5707d2.m9502b(abstractC7737p2);
        }
        while (c5707d2.m9512l()) {
            AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d2.m9514n(c5707d2.f22632o - 1);
            if ((abstractC7737p3.f31628p & 1024) == 0) {
                AbstractC1382g.m3000a(c5707d2, abstractC7737p3);
            } else {
                while (true) {
                    if (abstractC7737p3 == null) {
                        break;
                    }
                    if ((abstractC7737p3.f31627o & 1024) != 0) {
                        C5707d c5707d3 = null;
                        while (abstractC7737p3 != null) {
                            if (abstractC7737p3 instanceof C10263v) {
                                C10263v c10263v2 = (C10263v) abstractC7737p3;
                                if (c10263v2.f31637y && !AbstractC1382g.m3016q(c10263v2).f4661T) {
                                    if (c10263v2.m16373y0().f43704a) {
                                        c5707d.m9502b(c10263v2);
                                    } else {
                                        m15026k(c10263v2, c5707d);
                                    }
                                }
                            } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                int i8 = 0;
                                for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        i8++;
                                        if (i8 == 1) {
                                            abstractC7737p3 = abstractC7737p4;
                                        } else {
                                            if (c5707d3 == null) {
                                                c5707d3 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p3 != null) {
                                                c5707d3.m9502b(abstractC7737p3);
                                                abstractC7737p3 = null;
                                            }
                                            c5707d3.m9502b(abstractC7737p4);
                                        }
                                    }
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC7737p3 = AbstractC1382g.m3003d(c5707d3);
                        }
                    } else {
                        abstractC7737p3 = abstractC7737p3.f31630r;
                    }
                }
            }
        }
    }

    /* renamed from: l */
    public static C12503x m15027l(C12503x c12503x, C12503x c12503x2) {
        C5144k0 c5144k0 = new C5144k0(4);
        int size = c12503x.size();
        for (int i8 = 0; i8 < size; i8++) {
            String m19769h = c12503x.m19769h(i8);
            String m19772l = c12503x.m19772l(i8);
            if ((!"Warning".equalsIgnoreCase(m19769h) || !AbstractC7056w.m12391I0(m19772l, "1", false)) && ("Content-Length".equalsIgnoreCase(m19769h) || "Content-Encoding".equalsIgnoreCase(m19769h) || "Content-Type".equalsIgnoreCase(m19769h) || !m15006G(m19769h) || c12503x2.m19768a(m19769h) == null)) {
                c5144k0.m8401e(m19769h, m19772l);
            }
        }
        int size2 = c12503x2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            String m19769h2 = c12503x2.m19769h(i9);
            if (!"Content-Length".equalsIgnoreCase(m19769h2) && !"Content-Encoding".equalsIgnoreCase(m19769h2) && !"Content-Type".equalsIgnoreCase(m19769h2) && m15006G(m19769h2)) {
                c5144k0.m8401e(m19769h2, c12503x2.m19772l(i9));
            }
        }
        return c5144k0.m8404h();
    }

    /* renamed from: m */
    public static boolean m15028m(View view, KeyEvent keyEvent) {
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C10913I.m17763a(view).m17766d(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0100, code lost:
    
        if ((r2 >= 28 ? false : p394t1.C10913I.m17763a(r9).m17764b(r9, r11)) == false) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m15029n(InterfaceC10948j interfaceC10948j, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        Window window;
        Object invoke;
        boolean booleanValue;
        if (interfaceC10948j != null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 28) {
                return interfaceC10948j.mo14740c(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window2 = activity.getWindow();
                if (window2.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f37550b) {
                            try {
                                f37551c = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f37550b = true;
                        }
                        Method method = f37551c;
                        if (method != null) {
                            try {
                                invoke = method.invoke(actionBar, keyEvent);
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                            if (invoke != null) {
                                booleanValue = ((Boolean) invoke).booleanValue();
                                if (booleanValue) {
                                    return true;
                                }
                            }
                        }
                        booleanValue = false;
                        if (booleanValue) {
                        }
                    }
                }
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window2.getDecorView();
                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                if (Build.VERSION.SDK_INT < 28 ? C10913I.m17763a(decorView).m17764b(decorView, keyEvent) : false) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!f37552d) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f37553e = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    f37552d = true;
                }
                Field field = f37553e;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                    }
                    if (onKeyListener == null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                        return true;
                    }
                    window = dialog.getWindow();
                    if (!window.superDispatchKeyEvent(keyEvent)) {
                        return true;
                    }
                    View decorView2 = window.getDecorView();
                    WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                    if (Build.VERSION.SDK_INT < 28 ? C10913I.m17763a(decorView2).m17764b(decorView2, keyEvent) : false) {
                        return true;
                    }
                    return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
                }
                onKeyListener = null;
                if (onKeyListener == null) {
                }
                window = dialog.getWindow();
                if (!window.superDispatchKeyEvent(keyEvent)) {
                }
            } else {
                if (view != null) {
                    WeakHashMap weakHashMap3 = AbstractC10914J.f46500a;
                }
                if (interfaceC10948j.mo14740c(keyEvent)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public static void m15030o(Encoder encoder, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(kSerializer, "serializer");
        if (kSerializer.getDescriptor().mo15781i()) {
            encoder.mo15811s(kSerializer, obj);
        } else if (obj == null) {
            encoder.mo15802e();
        } else {
            encoder.mo15811s(kSerializer, obj);
        }
    }

    /* renamed from: p */
    public static final C10263v m15031p(C5707d c5707d, C10334d c10334d, int i8) {
        C10334d m16547h;
        if (i8 == 3) {
            m16547h = c10334d.m16547h(c10334d.m16543d() + 1, 0.0f);
        } else if (i8 == 4) {
            m16547h = c10334d.m16547h(-(c10334d.m16543d() + 1), 0.0f);
        } else if (i8 == 5) {
            m16547h = c10334d.m16547h(0.0f, c10334d.m16542c() + 1);
        } else {
            if (i8 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            m16547h = c10334d.m16547h(0.0f, -(c10334d.m16542c() + 1));
        }
        int i9 = c5707d.f22632o;
        C10263v c10263v = null;
        if (i9 > 0) {
            Object[] objArr = c5707d.f22630m;
            int i10 = 0;
            do {
                C10263v c10263v2 = (C10263v) objArr[i10];
                if (AbstractC10108l.m16131j0(c10263v2)) {
                    C10334d m16124c0 = AbstractC10108l.m16124c0(c10263v2);
                    if (m15004E(i8, m16124c0, c10334d) && (!m15004E(i8, m16547h, c10334d) || m15021f(c10334d, m16124c0, m16547h, i8) || (!m15021f(c10334d, m16547h, m16124c0, i8) && m15005F(i8, c10334d, m16124c0) < m15005F(i8, c10334d, m16547h)))) {
                        c10263v = c10263v2;
                        m16547h = m16124c0;
                    }
                }
                i10++;
            } while (i10 < i9);
        }
        return c10263v;
    }

    /* renamed from: q */
    public static final boolean m15032q(C10263v c10263v, int i8, InterfaceC5042c interfaceC5042c) {
        C10334d c10334d;
        C5707d c5707d = new C5707d(new C10263v[16]);
        m15026k(c10263v, c5707d);
        if (c5707d.f22632o <= 1) {
            C10263v c10263v2 = (C10263v) (c5707d.m9511k() ? null : c5707d.f22630m[0]);
            if (c10263v2 != null) {
                return ((Boolean) interfaceC5042c.mo350c(c10263v2)).booleanValue();
            }
        } else {
            if (i8 == 7) {
                i8 = 4;
            }
            if (i8 == 4 || i8 == 6) {
                C10334d m16124c0 = AbstractC10108l.m16124c0(c10263v);
                float f8 = m16124c0.f44136b;
                float f9 = m16124c0.f44135a;
                c10334d = new C10334d(f9, f8, f9, f8);
            } else {
                if (i8 != 3 && i8 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C10334d m16124c02 = AbstractC10108l.m16124c0(c10263v);
                float f10 = m16124c02.f44138d;
                float f11 = m16124c02.f44137c;
                c10334d = new C10334d(f11, f10, f11, f10);
            }
            C10263v m15031p = m15031p(c5707d, c10334d, i8);
            if (m15031p != null) {
                return ((Boolean) interfaceC5042c.mo350c(m15031p)).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        if (r0 <= 100.0d) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r2 <= 100.0d) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6 A[RETURN] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double m15033r(double d8, double d9) {
        double d10;
        double d11;
        double d12;
        if (d8 < 0.0d || d8 > 100.0d) {
            d10 = 0.4d;
        } else {
            double m425e = AbstractC0176a.m425e(d8);
            d10 = 0.4d;
            double d13 = ((m425e + 5.0d) * d9) - 5.0d;
            if (d13 >= 0.0d && d13 <= 100.0d) {
                double m16072t0 = AbstractC10102f.m16072t0(d13, m425e);
                double abs = Math.abs(m16072t0 - d9);
                if (m16072t0 >= d9 || abs <= 0.04d) {
                    d11 = ((AbstractC0176a.m422b(d13 / 100.0d) * 116.0d) - 16.0d) + 0.4d;
                    if (d11 >= 0.0d) {
                    }
                }
            }
        }
        d11 = -1.0d;
        if (d11 < 0.0d) {
            d11 = 100.0d;
        }
        if (d8 >= 0.0d && d8 <= 100.0d) {
            double m425e2 = AbstractC0176a.m425e(d8);
            double d14 = ((m425e2 + 5.0d) / d9) - 5.0d;
            if (d14 >= 0.0d && d14 <= 100.0d) {
                double m16072t02 = AbstractC10102f.m16072t0(m425e2, d14);
                double abs2 = Math.abs(m16072t02 - d9);
                if (m16072t02 >= d9 || abs2 <= 0.04d) {
                    d12 = ((AbstractC0176a.m422b(d14 / 100.0d) * 116.0d) - 16.0d) - d10;
                    if (d12 >= 0.0d) {
                    }
                }
            }
        }
        d12 = -1.0d;
        double max = Math.max(0.0d, d12);
        double m16072t03 = AbstractC10102f.m16072t0(AbstractC0176a.m425e(d11), AbstractC0176a.m425e(d8));
        double m16072t04 = AbstractC10102f.m16072t0(AbstractC0176a.m425e(max), AbstractC0176a.m425e(d8));
        if (Math.rint(d8) < 60.0d) {
            return (m16072t03 >= d9 || m16072t03 >= m16072t04 || ((Math.abs(m16072t03 - m16072t04) > 0.1d ? 1 : (Math.abs(m16072t03 - m16072t04) == 0.1d ? 0 : -1)) < 0 && (m16072t03 > d9 ? 1 : (m16072t03 == d9 ? 0 : -1)) < 0 && (m16072t04 > d9 ? 1 : (m16072t04 == d9 ? 0 : -1)) < 0)) ? d11 : max;
        }
        if (m16072t04 >= d9 || m16072t04 >= m16072t03) {
        }
    }

    /* renamed from: s */
    public static C11900b m15034s(double d8, double d9) {
        C11835b c11835b;
        C11899a c11899a = new C11899a(d8, d9);
        int i8 = 100;
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                c11835b = new C11835b(AbstractC11834a.m19031f(c11899a.f50301a, c11899a.f50302b, i9));
                break;
            }
            int i10 = (i9 + i8) / 2;
            int i11 = i10 + 1;
            boolean z8 = c11899a.m19071a(i10) < c11899a.m19071a(i11);
            if (c11899a.m19071a(i10) >= c11899a.f50302b - 0.01d) {
                if (Math.abs(i9 - 50) < Math.abs(i8 - 50)) {
                    i8 = i10;
                } else {
                    if (i9 == i10) {
                        c11835b = new C11835b(AbstractC11834a.m19031f(c11899a.f50301a, c11899a.f50302b, i9));
                        break;
                    }
                    i9 = i10;
                }
            } else if (z8) {
                i9 = i11;
            } else {
                i8 = i10;
            }
        }
        return new C11900b(d8, d9, c11835b);
    }

    /* renamed from: t */
    public static final boolean m15035t(int i8, C0247o0 c0247o0, C10263v c10263v, C10334d c10334d) {
        if (m15012M(i8, c0247o0, c10263v, c10334d)) {
            return true;
        }
        Boolean bool = (Boolean) m15011L(c10263v, i8, new C0263w0(c10263v, c10334d, i8, c0247o0, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: u */
    public static final int m15036u(Bitmap bitmap) {
        int i8;
        Bitmap.Config config;
        if (bitmap.isRecycled()) {
            throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (Exception unused) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            Bitmap.Config config2 = bitmap.getConfig();
            if (config2 == Bitmap.Config.ALPHA_8) {
                i8 = 1;
            } else if (config2 == Bitmap.Config.RGB_565 || config2 == Bitmap.Config.ARGB_4444) {
                i8 = 2;
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    config = Bitmap.Config.RGBA_F16;
                    if (config2 == config) {
                        i8 = 8;
                    }
                }
                i8 = 4;
            }
            return height * i8;
        }
    }

    /* renamed from: v */
    public static int m15037v(Context context, int i8) {
        return Build.VERSION.SDK_INT >= 23 ? AbstractC8889a.m14761a(context, i8) : context.getResources().getColor(i8);
    }

    /* renamed from: w */
    public static C12397s m15038w(C6208c0 c6208c0) {
        C1678P c1678p = C12397s.f52327c;
        C2996a c2996a = C2996a.f10825b;
        AbstractC5444k.m9028h(c2996a, "defaultCreationExtras");
        C6491A c6491a = new C6491A(c6208c0, c1678p, c2996a);
        C5438e m9035a = AbstractC5458y.m9035a(C12397s.class);
        String m9016b = m9035a.m9016b();
        if (m9016b != null) {
            return (C12397s) c6491a.m11272D(m9035a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(m9016b));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* renamed from: x */
    public static Executor m15039x(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? AbstractC8902n.m14835b(context) : AbstractC6437i.m11011A(new Handler(context.getMainLooper()));
    }

    /* renamed from: y */
    public static String m15040y(Class cls) {
        LinkedHashMap linkedHashMap = C12378T.f52265b;
        String str = (String) linkedHashMap.get(cls);
        if (str == null) {
            InterfaceC12376Q interfaceC12376Q = (InterfaceC12376Q) cls.getAnnotation(InterfaceC12376Q.class);
            str = interfaceC12376Q != null ? interfaceC12376Q.value() : null;
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, str);
        }
        AbstractC5444k.m9025e(str);
        return str;
    }

    /* renamed from: z */
    public static double m15041z(C11835b c11835b, double[] dArr, double[] dArr2) {
        int length = dArr2.length;
        int i8 = 0;
        double d8 = c11835b.f50116b;
        if (length == 1) {
            double d9 = (d8 + dArr2[0]) % 360.0d;
            return d9 < 0.0d ? d9 + 360.0d : d9;
        }
        int length2 = dArr.length - 2;
        if (length2 >= 0) {
            while (true) {
                double d10 = dArr[i8];
                int i9 = i8 + 1;
                double d11 = dArr[i9];
                if (d10 < d8 && d8 < d11) {
                    double d12 = (d8 + dArr2[i8]) % 360.0d;
                    return d12 < 0.0d ? d12 + 360.0d : d12;
                }
                if (i8 == length2) {
                    break;
                }
                i8 = i9;
            }
        }
        return d8;
    }

    /* renamed from: B */
    public abstract void mo15042B(int i8);

    /* renamed from: P */
    public abstract void mo15045P();

    /* renamed from: R */
    public abstract void mo15046R(int i8);

    public int hashCode() {
        switch (this.f37554a) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f37554a) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String m9017c = AbstractC5458y.m9035a(getClass()).m9017c();
                AbstractC5444k.m9025e(m9017c);
                return m9017c;
            default:
                return super.toString();
        }
    }

    /* renamed from: N */
    public void mo15043N(boolean z8) {
    }

    /* renamed from: O */
    public void mo15044O(boolean z8) {
    }
}
