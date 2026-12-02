package p070I0;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.InterfaceC0906e;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC1041r;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p062H0.InterfaceC1396n;
import p121O0.AbstractC3222j;
import p121O0.C3213a;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3229q;
import p121O0.C3231s;
import p121O0.C3235w;
import p137Q0.C3613I;
import p186V6.InterfaceC5042c;
import p188W.C5112U;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p269f1.AbstractC7080g;
import p277g0.InterfaceC7363p;
import p295i0.AbstractC7737p;
import p349o.AbstractC10303E;
import p350o0.C10332b;
import p350o0.C10334d;
import p350o0.C10336f;
import p384s.AbstractC10830j;
import p384s.C10838r;

/* renamed from: I0.W */
/* loaded from: classes.dex */
public abstract class AbstractC1577W implements InterfaceC1611i1 {

    /* renamed from: m */
    public static final Class[] f5538m = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* renamed from: n */
    public static final C10334d f5539n = new C10334d(0.0f, 0.0f, 10.0f, 10.0f);

    /* renamed from: A */
    public static final String m3481A(int i8) {
        if (i8 == 0) {
            return "android.widget.Button";
        }
        if (i8 == 1) {
            return "android.widget.CheckBox";
        }
        if (i8 == 3) {
            return "android.widget.RadioButton";
        }
        if (i8 == 5) {
            return "android.widget.ImageView";
        }
        if (i8 == 6) {
            return "android.widget.Spinner";
        }
        return null;
    }

    /* renamed from: B */
    public static void m3482B(View view) {
        try {
            if (!C1623m1.f5666E) {
                C1623m1.f5666E = true;
                if (Build.VERSION.SDK_INT < 28) {
                    C1623m1.f5664C = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    C1623m1.f5665D = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    C1623m1.f5664C = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    C1623m1.f5665D = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = C1623m1.f5664C;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = C1623m1.f5665D;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = C1623m1.f5665D;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = C1623m1.f5664C;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            C1623m1.f5667F = true;
        }
    }

    /* renamed from: i */
    public static final boolean m3483i(C3228p c3228p) {
        C3223k m5622i = c3228p.m5622i();
        return !m5622i.f11622m.containsKey(C3231s.f11664i);
    }

    /* renamed from: o */
    public static final boolean m3484o(C3228p c3228p) {
        return c3228p.f11630c.f4647F == EnumC6458m.f26000n;
    }

    /* renamed from: p */
    public static final boolean m3485p(Object obj) {
        if (obj instanceof InterfaceC7363p) {
            InterfaceC7363p interfaceC7363p = (InterfaceC7363p) obj;
            if (interfaceC7363p.mo8385c() == C5112U.f20648o || interfaceC7363p.mo8385c() == C5112U.f20651r || interfaceC7363p.mo8385c() == C5112U.f20649p) {
                Object value = interfaceC7363p.getValue();
                if (value == null) {
                    return true;
                }
                return m3485p(value);
            }
        } else {
            if ((obj instanceof InterfaceC0906e) && (obj instanceof Serializable)) {
                return false;
            }
            Class[] clsArr = f5538m;
            for (int i8 = 0; i8 < 7; i8++) {
                if (clsArr[i8].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    public static final float m3486q(int i8, int i9, float[] fArr, float[] fArr2) {
        int i10 = i8 * 4;
        return (fArr[i10 + 3] * fArr2[12 + i9]) + (fArr[i10 + 2] * fArr2[8 + i9]) + (fArr[i10 + 1] * fArr2[4 + i9]) + (fArr[i10] * fArr2[i9]);
    }

    /* renamed from: r */
    public static final C1590b1 m3487r(int i8, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (((C1590b1) arrayList.get(i9)).m3524a() == i8) {
                return (C1590b1) arrayList.get(i9);
            }
        }
        return null;
    }

    /* renamed from: s */
    public static final C10838r m3488s(C3229q c3229q) {
        C3228p m5629a = c3229q.m5629a();
        C10838r c10838r = AbstractC10830j.f46053a;
        C10838r c10838r2 = new C10838r();
        C1351G c1351g = m5629a.f11630c;
        if (c1351g.m2846F() && c1351g.m2845E()) {
            C10334d m5619e = m5629a.m5619e();
            m3489t(new Region(Math.round(m5619e.f44135a), Math.round(m5619e.f44136b), Math.round(m5619e.f44137c), Math.round(m5619e.f44138d)), m5629a, c10838r2, m5629a, new Region());
        }
        return c10838r2;
    }

    /* renamed from: t */
    public static final void m3489t(Region region, C3228p c3228p, C10838r c10838r, C3228p c3228p2, Region region2) {
        C1351G c1351g;
        InterfaceC1396n m9605y;
        boolean m2846F = c3228p2.f11630c.m2846F();
        C1351G c1351g2 = c3228p2.f11630c;
        boolean z8 = (m2846F && c1351g2.m2845E()) ? false : true;
        boolean isEmpty = region.isEmpty();
        int i8 = c3228p.f11634g;
        int i9 = c3228p2.f11634g;
        if (!isEmpty || i9 == i8) {
            if (!z8 || c3228p2.f11632e) {
                C3223k c3223k = c3228p2.f11631d;
                boolean z9 = c3223k.f11623n;
                InterfaceC1396n interfaceC1396n = c3228p2.f11628a;
                if (z9 && (m9605y = AbstractC5779a.m9605y(c1351g2)) != null) {
                    interfaceC1396n = m9605y;
                }
                AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1396n).f31625m;
                Object obj = c3223k.f11622m.get(AbstractC3222j.f11597b);
                if (obj == null) {
                    obj = null;
                }
                boolean z10 = obj != null;
                boolean z11 = abstractC7737p.f31625m.f31637y;
                C10334d c10334d = C10334d.f44134e;
                if (z11) {
                    if (z10) {
                        AbstractC1383g0 m3014o = AbstractC1382g.m3014o(abstractC7737p, 8);
                        if (m3014o.mo2825K0().f31637y) {
                            InterfaceC1041r m2128f = AbstractC1022e0.m2128f(m3014o);
                            C10332b c10332b = m3014o.f4867K;
                            if (c10332b == null) {
                                c10332b = new C10332b();
                                c10332b.f44129a = 0.0f;
                                c10332b.f44130b = 0.0f;
                                c10332b.f44131c = 0.0f;
                                c10332b.f44132d = 0.0f;
                                m3014o.f4867K = c10332b;
                            }
                            long m3022A0 = m3014o.m3022A0(m3014o.m3029J0());
                            c10332b.f44129a = -C10336f.m16555e(m3022A0);
                            c10332b.f44130b = -C10336f.m16552b(m3022A0);
                            c10332b.f44131c = C10336f.m16555e(m3022A0) + m3014o.mo2117a0();
                            c10332b.f44132d = C10336f.m16552b(m3022A0) + m3014o.mo2116Z();
                            while (true) {
                                if (m3014o == m2128f) {
                                    c10334d = new C10334d(c10332b.f44129a, c10332b.f44130b, c10332b.f44131c, c10332b.f44132d);
                                    break;
                                }
                                m3014o.m3042Y0(c10332b, false, true);
                                if (c10332b.m16527b()) {
                                    break;
                                }
                                m3014o = m3014o.f4876z;
                                AbstractC5444k.m9025e(m3014o);
                            }
                        }
                    } else {
                        AbstractC1383g0 m3014o2 = AbstractC1382g.m3014o(abstractC7737p, 8);
                        c10334d = AbstractC1022e0.m2128f(m3014o2).mo2082A(m3014o2, true);
                    }
                }
                int round = Math.round(c10334d.f44135a);
                int round2 = Math.round(c10334d.f44136b);
                int round3 = Math.round(c10334d.f44137c);
                int round4 = Math.round(c10334d.f44138d);
                region2.set(round, round2, round3, round4);
                if (i9 == i8) {
                    i9 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c3228p2.f11632e) {
                        C3228p m5623j = c3228p2.m5623j();
                        C10334d m5619e = (m5623j == null || (c1351g = m5623j.f11630c) == null || !c1351g.m2846F()) ? f5539n : m5623j.m5619e();
                        c10838r.m17427i(i9, new C1596d1(c3228p2, new Rect(Math.round(m5619e.f44135a), Math.round(m5619e.f44136b), Math.round(m5619e.f44137c), Math.round(m5619e.f44138d))));
                        return;
                    } else {
                        if (i9 == -1) {
                            c10838r.m17427i(i9, new C1596d1(c3228p2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c10838r.m17427i(i9, new C1596d1(c3228p2, region2.getBounds()));
                List m5614h = C3228p.m5614h(c3228p2, 4);
                for (int size = m5614h.size() - 1; -1 < size; size--) {
                    m3489t(region, c3228p, c10838r, (C3228p) m5614h.get(size), region2);
                }
                if (m3492w(c3228p2)) {
                    region.op(round, round2, round3, round4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* renamed from: u */
    public static final C3613I m3490u(C3223k c3223k) {
        InterfaceC5042c interfaceC5042c;
        ArrayList arrayList = new ArrayList();
        Object obj = c3223k.f11622m.get(AbstractC3222j.f11596a);
        if (obj == null) {
            obj = null;
        }
        C3213a c3213a = (C3213a) obj;
        if (c3213a == null || (interfaceC5042c = (InterfaceC5042c) c3213a.f11579b) == null || !((Boolean) interfaceC5042c.mo350c(arrayList)).booleanValue()) {
            return null;
        }
        return (C3613I) arrayList.get(0);
    }

    /* renamed from: v */
    public static final boolean m3491v(float[] fArr, float[] fArr2) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[2];
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[7];
        float f16 = fArr[8];
        float f17 = fArr[9];
        float f18 = fArr[10];
        float f19 = fArr[11];
        float f20 = fArr[12];
        float f21 = fArr[13];
        float f22 = fArr[14];
        float f23 = fArr[15];
        float f24 = (f8 * f13) - (f9 * f12);
        float f25 = (f8 * f14) - (f10 * f12);
        float f26 = (f8 * f15) - (f11 * f12);
        float f27 = (f9 * f14) - (f10 * f13);
        float f28 = (f9 * f15) - (f11 * f13);
        float f29 = (f10 * f15) - (f11 * f14);
        float f30 = (f16 * f21) - (f17 * f20);
        float f31 = (f16 * f22) - (f18 * f20);
        float f32 = (f16 * f23) - (f19 * f20);
        float f33 = (f17 * f22) - (f18 * f21);
        float f34 = (f17 * f23) - (f19 * f21);
        float f35 = (f18 * f23) - (f19 * f22);
        float f36 = (f29 * f30) + (((f27 * f32) + ((f26 * f33) + ((f24 * f35) - (f25 * f34)))) - (f28 * f31));
        if (f36 == 0.0f) {
            return false;
        }
        float f37 = 1.0f / f36;
        fArr2[0] = AbstractC10303E.m16461o(f15, f33, (f13 * f35) - (f14 * f34), f37);
        fArr2[1] = (((f10 * f34) + ((-f9) * f35)) - (f11 * f33)) * f37;
        fArr2[2] = AbstractC10303E.m16461o(f23, f27, (f21 * f29) - (f22 * f28), f37);
        fArr2[3] = (((f18 * f28) + ((-f17) * f29)) - (f19 * f27)) * f37;
        float f38 = -f12;
        fArr2[4] = (((f14 * f32) + (f38 * f35)) - (f15 * f31)) * f37;
        fArr2[5] = AbstractC10303E.m16461o(f11, f31, (f35 * f8) - (f10 * f32), f37);
        float f39 = -f20;
        fArr2[6] = (((f22 * f26) + (f39 * f29)) - (f23 * f25)) * f37;
        fArr2[7] = AbstractC10303E.m16461o(f19, f25, (f16 * f29) - (f18 * f26), f37);
        fArr2[8] = AbstractC10303E.m16461o(f15, f30, (f12 * f34) - (f13 * f32), f37);
        fArr2[9] = (((f32 * f9) + ((-f8) * f34)) - (f11 * f30)) * f37;
        fArr2[10] = AbstractC10303E.m16461o(f23, f24, (f20 * f28) - (f21 * f26), f37);
        fArr2[11] = (((f17 * f26) + ((-f16) * f28)) - (f19 * f24)) * f37;
        fArr2[12] = (((f13 * f31) + (f38 * f33)) - (f14 * f30)) * f37;
        fArr2[13] = AbstractC10303E.m16461o(f10, f30, (f8 * f33) - (f9 * f31), f37);
        fArr2[14] = (((f21 * f25) + (f39 * f27)) - (f22 * f24)) * f37;
        fArr2[15] = AbstractC10303E.m16461o(f18, f24, (f16 * f27) - (f17 * f25), f37);
        return true;
    }

    /* renamed from: w */
    public static final boolean m3492w(C3228p c3228p) {
        if (!m3493x(c3228p)) {
            return false;
        }
        C3223k c3223k = c3228p.f11631d;
        if (c3223k.f11623n) {
            return true;
        }
        Set keySet = c3223k.f11622m.keySet();
        if ((keySet instanceof Collection) && keySet.isEmpty()) {
            return false;
        }
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            if (((C3235w) it.next()).f11687c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public static final boolean m3493x(C3228p c3228p) {
        AbstractC1383g0 m5617c = c3228p.m5617c();
        if (!(m5617c != null ? m5617c.m3036R0() : false)) {
            if (!c3228p.f11631d.f11622m.containsKey(C3231s.f11668m)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y */
    public static final void m3494y(float[] fArr, float[] fArr2) {
        float m3486q = m3486q(0, 0, fArr2, fArr);
        float m3486q2 = m3486q(0, 1, fArr2, fArr);
        float m3486q3 = m3486q(0, 2, fArr2, fArr);
        float m3486q4 = m3486q(0, 3, fArr2, fArr);
        float m3486q5 = m3486q(1, 0, fArr2, fArr);
        float m3486q6 = m3486q(1, 1, fArr2, fArr);
        float m3486q7 = m3486q(1, 2, fArr2, fArr);
        float m3486q8 = m3486q(1, 3, fArr2, fArr);
        float m3486q9 = m3486q(2, 0, fArr2, fArr);
        float m3486q10 = m3486q(2, 1, fArr2, fArr);
        float m3486q11 = m3486q(2, 2, fArr2, fArr);
        float m3486q12 = m3486q(2, 3, fArr2, fArr);
        float m3486q13 = m3486q(3, 0, fArr2, fArr);
        float m3486q14 = m3486q(3, 1, fArr2, fArr);
        float m3486q15 = m3486q(3, 2, fArr2, fArr);
        float m3486q16 = m3486q(3, 3, fArr2, fArr);
        fArr[0] = m3486q;
        fArr[1] = m3486q2;
        fArr[2] = m3486q3;
        fArr[3] = m3486q4;
        fArr[4] = m3486q5;
        fArr[5] = m3486q6;
        fArr[6] = m3486q7;
        fArr[7] = m3486q8;
        fArr[8] = m3486q9;
        fArr[9] = m3486q10;
        fArr[10] = m3486q11;
        fArr[11] = m3486q12;
        fArr[12] = m3486q13;
        fArr[13] = m3486q14;
        fArr[14] = m3486q15;
        fArr[15] = m3486q16;
    }

    /* renamed from: z */
    public static final AbstractC7080g m3495z(C1625n0 c1625n0, int i8) {
        Object obj;
        Iterator<T> it = c1625n0.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C1351G) ((Map.Entry) obj).getKey()).f4665n == i8) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (AbstractC7080g) entry.getValue();
        }
        return null;
    }
}
