package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import p037E2.RunnableC0732n;
import p038E3.AbstractC0747H;
import p038E3.C0746G;
import p038E3.C0748I;
import p038E3.C0753N;
import p038E3.C0758T;
import p038E3.C0766a0;
import p038E3.C0768b0;
import p038E3.C0770c0;
import p038E3.C0772d0;
import p038E3.C0774e0;
import p038E3.C0785n;
import p038E3.C0789r;
import p038E3.C0794w;
import p169T7.AbstractC4587d;
import p188W.AbstractC5147m;
import p394t1.AbstractC10914J;
import p403u3.C11272S;

/* loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends AbstractC0747H {

    /* renamed from: A */
    public final C11272S f25359A;

    /* renamed from: B */
    public final int f25360B;

    /* renamed from: C */
    public boolean f25361C;

    /* renamed from: D */
    public boolean f25362D;

    /* renamed from: E */
    public C0772d0 f25363E;

    /* renamed from: F */
    public final Rect f25364F;

    /* renamed from: G */
    public final C0766a0 f25365G;

    /* renamed from: H */
    public final boolean f25366H;

    /* renamed from: I */
    public int[] f25367I;

    /* renamed from: J */
    public final RunnableC0732n f25368J;

    /* renamed from: o */
    public final int f25369o;

    /* renamed from: p */
    public final C0774e0[] f25370p;

    /* renamed from: q */
    public final C0794w f25371q;

    /* renamed from: r */
    public final C0794w f25372r;

    /* renamed from: s */
    public final int f25373s;

    /* renamed from: t */
    public int f25374t;

    /* renamed from: u */
    public final C0789r f25375u;

    /* renamed from: v */
    public boolean f25376v;

    /* renamed from: x */
    public final BitSet f25378x;

    /* renamed from: w */
    public boolean f25377w = false;

    /* renamed from: y */
    public int f25379y = -1;

    /* renamed from: z */
    public int f25380z = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f25369o = -1;
        this.f25376v = false;
        C11272S c11272s = new C11272S(2, false);
        this.f25359A = c11272s;
        this.f25360B = 2;
        this.f25364F = new Rect();
        this.f25365G = new C0766a0(this);
        this.f25366H = true;
        this.f25368J = new RunnableC0732n(3, this);
        C0746G m1620D = AbstractC0747H.m1620D(context, attributeSet, i8, i9);
        int i10 = m1620D.f2599a;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo1650b(null);
        if (i10 != this.f25373s) {
            this.f25373s = i10;
            C0794w c0794w = this.f25371q;
            this.f25371q = this.f25372r;
            this.f25372r = c0794w;
            m1662h0();
        }
        int i11 = m1620D.f2600b;
        mo1650b(null);
        if (i11 != this.f25369o) {
            c11272s.m18497B();
            m1662h0();
            this.f25369o = i11;
            this.f25378x = new BitSet(this.f25369o);
            this.f25370p = new C0774e0[this.f25369o];
            for (int i12 = 0; i12 < this.f25369o; i12++) {
                this.f25370p[i12] = new C0774e0(this, i12);
            }
            m1662h0();
        }
        boolean z8 = m1620D.f2601c;
        mo1650b(null);
        C0772d0 c0772d0 = this.f25363E;
        if (c0772d0 != null && c0772d0.f2715t != z8) {
            c0772d0.f2715t = z8;
        }
        this.f25376v = z8;
        m1662h0();
        C0789r c0789r = new C0789r();
        c0789r.f2819a = true;
        c0789r.f2824f = 0;
        c0789r.f2825g = 0;
        this.f25375u = c0789r;
        this.f25371q = C0794w.m1805a(this, this.f25373s);
        this.f25372r = C0794w.m1805a(this, 1 - this.f25373s);
    }

    /* renamed from: V0 */
    public static int m10777V0(int i8, int i9, int i10) {
        int mode;
        return (!(i9 == 0 && i10 == 0) && ((mode = View.MeasureSpec.getMode(i8)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i8) - i9) - i10), mode) : i8;
    }

    /* renamed from: A0 */
    public final void m10778A0(C0753N c0753n, C0758T c0758t, boolean z8) {
        int m1811g;
        int m10782E0 = m10782E0(Integer.MIN_VALUE);
        if (m10782E0 != Integer.MIN_VALUE && (m1811g = this.f25371q.m1811g() - m10782E0) > 0) {
            int i8 = m1811g - (-m10795R0(-m1811g, c0753n, c0758t));
            if (!z8 || i8 <= 0) {
                return;
            }
            this.f25371q.m1818n(i8);
        }
    }

    /* renamed from: B0 */
    public final void m10779B0(C0753N c0753n, C0758T c0758t, boolean z8) {
        int m1814j;
        int m10783F0 = m10783F0(Integer.MAX_VALUE);
        if (m10783F0 != Integer.MAX_VALUE && (m1814j = m10783F0 - this.f25371q.m1814j()) > 0) {
            int m10795R0 = m1814j - m10795R0(m1814j, c0753n, c0758t);
            if (!z8 || m10795R0 <= 0) {
                return;
            }
            this.f25371q.m1818n(-m10795R0);
        }
    }

    /* renamed from: C0 */
    public final int m10780C0() {
        if (m1686u() == 0) {
            return 0;
        }
        return AbstractC0747H.m1619C(m1685t(0));
    }

    /* renamed from: D0 */
    public final int m10781D0() {
        int m1686u = m1686u();
        if (m1686u == 0) {
            return 0;
        }
        return AbstractC0747H.m1619C(m1685t(m1686u - 1));
    }

    /* renamed from: E0 */
    public final int m10782E0(int i8) {
        int m1773f = this.f25370p[0].m1773f(i8);
        for (int i9 = 1; i9 < this.f25369o; i9++) {
            int m1773f2 = this.f25370p[i9].m1773f(i8);
            if (m1773f2 > m1773f) {
                m1773f = m1773f2;
            }
        }
        return m1773f;
    }

    /* renamed from: F0 */
    public final int m10783F0(int i8) {
        int m1775h = this.f25370p[0].m1775h(i8);
        for (int i9 = 1; i9 < this.f25369o; i9++) {
            int m1775h2 = this.f25370p[i9].m1775h(i8);
            if (m1775h2 < m1775h) {
                m1775h = m1775h2;
            }
        }
        return m1775h;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: G */
    public final boolean mo1630G() {
        return this.f25360B != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6  */
    /* renamed from: G0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10784G0(int i8, int i9, int i10) {
        int i11;
        int i12;
        C11272S c11272s;
        int[] iArr;
        ArrayList arrayList;
        C0770c0 c0770c0;
        int i13;
        int m10781D0 = this.f25377w ? m10781D0() : m10780C0();
        if (i10 != 8) {
            i11 = i8 + i9;
        } else {
            if (i8 >= i9) {
                i11 = i8 + 1;
                i12 = i9;
                c11272s = this.f25359A;
                iArr = (int[]) c11272s.f47926n;
                if (iArr != null && i12 < iArr.length) {
                    arrayList = (ArrayList) c11272s.f47927o;
                    if (arrayList != null) {
                        if (arrayList != null) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                c0770c0 = (C0770c0) ((ArrayList) c11272s.f47927o).get(size);
                                if (c0770c0.f2699m == i12) {
                                    break;
                                }
                            }
                        }
                        c0770c0 = null;
                        if (c0770c0 != null) {
                            ((ArrayList) c11272s.f47927o).remove(c0770c0);
                        }
                        int size2 = ((ArrayList) c11272s.f47927o).size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size2) {
                                i14 = -1;
                                break;
                            } else if (((C0770c0) ((ArrayList) c11272s.f47927o).get(i14)).f2699m >= i12) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        if (i14 != -1) {
                            C0770c0 c0770c02 = (C0770c0) ((ArrayList) c11272s.f47927o).get(i14);
                            ((ArrayList) c11272s.f47927o).remove(i14);
                            i13 = c0770c02.f2699m;
                            if (i13 == -1) {
                                int[] iArr2 = (int[]) c11272s.f47926n;
                                Arrays.fill(iArr2, i12, iArr2.length, -1);
                                int length = ((int[]) c11272s.f47926n).length;
                            } else {
                                Arrays.fill((int[]) c11272s.f47926n, i12, Math.min(i13 + 1, ((int[]) c11272s.f47926n).length), -1);
                            }
                        }
                    }
                    i13 = -1;
                    if (i13 == -1) {
                    }
                }
                if (i10 != 1) {
                    c11272s.m18504K(i8, i9);
                } else if (i10 == 2) {
                    c11272s.m18505L(i8, i9);
                } else if (i10 == 8) {
                    c11272s.m18505L(i8, 1);
                    c11272s.m18504K(i9, 1);
                }
                if (i11 > m10781D0) {
                    return;
                }
                if (i12 <= (this.f25377w ? m10780C0() : m10781D0())) {
                    m1662h0();
                    return;
                }
                return;
            }
            i11 = i9 + 1;
        }
        i12 = i8;
        c11272s = this.f25359A;
        iArr = (int[]) c11272s.f47926n;
        if (iArr != null) {
            arrayList = (ArrayList) c11272s.f47927o;
            if (arrayList != null) {
            }
            i13 = -1;
            if (i13 == -1) {
            }
        }
        if (i10 != 1) {
        }
        if (i11 > m10781D0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m10785H0() {
        int m1686u = m1686u();
        int i8 = m1686u - 1;
        BitSet bitSet = new BitSet(this.f25369o);
        bitSet.set(0, this.f25369o, true);
        char c6 = (this.f25373s == 1 && m10786I0()) ? (char) 1 : (char) 65535;
        if (this.f25377w) {
            m1686u = -1;
        } else {
            i8 = 0;
        }
        int i9 = i8 < m1686u ? 1 : -1;
        while (i8 != m1686u) {
            View m1685t = m1685t(i8);
            C0768b0 c0768b0 = (C0768b0) m1685t.getLayoutParams();
            if (bitSet.get(c0768b0.f2695e.f2728e)) {
                C0774e0 c0774e0 = c0768b0.f2695e;
                if (this.f25377w) {
                    int i10 = c0774e0.f2726c;
                    if (i10 == Integer.MIN_VALUE) {
                        c0774e0.m1768a();
                        i10 = c0774e0.f2726c;
                    }
                    if (i10 < this.f25371q.m1811g()) {
                        ((C0768b0) ((View) AbstractC5147m.m8441l(1, c0774e0.f2724a)).getLayoutParams()).getClass();
                        return m1685t;
                    }
                } else {
                    int i11 = c0774e0.f2725b;
                    if (i11 == Integer.MIN_VALUE) {
                        View view = (View) c0774e0.f2724a.get(0);
                        C0768b0 c0768b02 = (C0768b0) view.getLayoutParams();
                        c0774e0.f2725b = c0774e0.f2729f.f25371q.m1809e(view);
                        c0768b02.getClass();
                        i11 = c0774e0.f2725b;
                    }
                    if (i11 > this.f25371q.m1814j()) {
                        ((C0768b0) ((View) c0774e0.f2724a.get(0)).getLayoutParams()).getClass();
                        return m1685t;
                    }
                }
                bitSet.clear(c0768b0.f2695e.f2728e);
            }
            i8 += i9;
            if (i8 != m1686u) {
                View m1685t2 = m1685t(i8);
                if (this.f25377w) {
                    int m1806b = this.f25371q.m1806b(m1685t);
                    int m1806b2 = this.f25371q.m1806b(m1685t2);
                    if (m1806b < m1806b2) {
                        return m1685t;
                    }
                    if (m1806b == m1806b2) {
                        if ((c0768b0.f2695e.f2728e - ((C0768b0) m1685t2.getLayoutParams()).f2695e.f2728e >= 0) == (c6 >= 0)) {
                            return m1685t;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int m1809e = this.f25371q.m1809e(m1685t);
                    int m1809e2 = this.f25371q.m1809e(m1685t2);
                    if (m1809e > m1809e2) {
                        return m1685t;
                    }
                    if (m1809e == m1809e2) {
                        if ((c0768b0.f2695e.f2728e - ((C0768b0) m1685t2.getLayoutParams()).f2695e.f2728e >= 0) == (c6 >= 0)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: I0 */
    public final boolean m10786I0() {
        RecyclerView recyclerView = this.f2604b;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        return recyclerView.getLayoutDirection() == 1;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: J */
    public final void mo1631J(int i8) {
        super.mo1631J(i8);
        for (int i9 = 0; i9 < this.f25369o; i9++) {
            C0774e0 c0774e0 = this.f25370p[i9];
            int i10 = c0774e0.f2725b;
            if (i10 != Integer.MIN_VALUE) {
                c0774e0.f2725b = i10 + i8;
            }
            int i11 = c0774e0.f2726c;
            if (i11 != Integer.MIN_VALUE) {
                c0774e0.f2726c = i11 + i8;
            }
        }
    }

    /* renamed from: J0 */
    public final void m10787J0(View view, int i8, int i9) {
        RecyclerView recyclerView = this.f2604b;
        Rect rect = this.f25364F;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.m10735G(view));
        }
        C0768b0 c0768b0 = (C0768b0) view.getLayoutParams();
        int m10777V0 = m10777V0(i8, ((ViewGroup.MarginLayoutParams) c0768b0).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c0768b0).rightMargin + rect.right);
        int m10777V02 = m10777V0(i9, ((ViewGroup.MarginLayoutParams) c0768b0).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c0768b0).bottomMargin + rect.bottom);
        if (m1678p0(view, m10777V0, m10777V02, c0768b0)) {
            view.measure(m10777V0, m10777V02);
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: K */
    public final void mo1632K(int i8) {
        super.mo1632K(i8);
        for (int i9 = 0; i9 < this.f25369o; i9++) {
            C0774e0 c0774e0 = this.f25370p[i9];
            int i10 = c0774e0.f2725b;
            if (i10 != Integer.MIN_VALUE) {
                c0774e0.f2725b = i10 + i8;
            }
            int i11 = c0774e0.f2726c;
            if (i11 != Integer.MIN_VALUE) {
                c0774e0.f2726c = i11 + i8;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a6, code lost:
    
        if ((r11 < m10780C0()) != r16.f25377w) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0419, code lost:
    
        if (m10799t0() != false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0198, code lost:
    
        if (r16.f25377w != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a8, code lost:
    
        r11 = false;
     */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10788K0(C0753N c0753n, C0758T c0758t, boolean z8) {
        C0772d0 c0772d0;
        int i8;
        int i9;
        boolean z9;
        C0772d0 c0772d02 = this.f25363E;
        C0766a0 c0766a0 = this.f25365G;
        if (!(c0772d02 == null && this.f25379y == -1) && c0758t.m1706b() == 0) {
            m1653c0(c0753n);
            c0766a0.m1732a();
            return;
        }
        boolean z10 = true;
        boolean z11 = (c0766a0.f2689e && this.f25379y == -1 && this.f25363E == null) ? false : true;
        C11272S c11272s = this.f25359A;
        StaggeredGridLayoutManager staggeredGridLayoutManager = c0766a0.f2691g;
        if (z11) {
            c0766a0.m1732a();
            C0772d0 c0772d03 = this.f25363E;
            if (c0772d03 != null) {
                int i10 = c0772d03.f2710o;
                if (i10 > 0) {
                    if (i10 == this.f25369o) {
                        for (int i11 = 0; i11 < this.f25369o; i11++) {
                            this.f25370p[i11].m1769b();
                            C0772d0 c0772d04 = this.f25363E;
                            int i12 = c0772d04.f2711p[i11];
                            if (i12 != Integer.MIN_VALUE) {
                                i12 += c0772d04.f2716u ? this.f25371q.m1811g() : this.f25371q.m1814j();
                            }
                            C0774e0 c0774e0 = this.f25370p[i11];
                            c0774e0.f2725b = i12;
                            c0774e0.f2726c = i12;
                        }
                    } else {
                        c0772d03.f2711p = null;
                        c0772d03.f2710o = 0;
                        c0772d03.f2712q = 0;
                        c0772d03.f2713r = null;
                        c0772d03.f2714s = null;
                        c0772d03.f2708m = c0772d03.f2709n;
                    }
                }
                C0772d0 c0772d05 = this.f25363E;
                this.f25362D = c0772d05.f2717v;
                boolean z12 = c0772d05.f2715t;
                mo1650b(null);
                C0772d0 c0772d06 = this.f25363E;
                if (c0772d06 != null && c0772d06.f2715t != z12) {
                    c0772d06.f2715t = z12;
                }
                this.f25376v = z12;
                m1662h0();
                m10794Q0();
                C0772d0 c0772d07 = this.f25363E;
                int i13 = c0772d07.f2708m;
                if (i13 != -1) {
                    this.f25379y = i13;
                    c0766a0.f2687c = c0772d07.f2716u;
                } else {
                    c0766a0.f2687c = this.f25377w;
                }
                if (c0772d07.f2712q > 1) {
                    c11272s.f47926n = c0772d07.f2713r;
                    c11272s.f47927o = c0772d07.f2714s;
                }
            } else {
                m10794Q0();
                c0766a0.f2687c = this.f25377w;
            }
            if (!c0758t.f2644f && (i9 = this.f25379y) != -1) {
                if (i9 < 0 || i9 >= c0758t.m1706b()) {
                    this.f25379y = -1;
                    this.f25380z = Integer.MIN_VALUE;
                } else {
                    C0772d0 c0772d08 = this.f25363E;
                    if (c0772d08 == null || c0772d08.f2708m == -1 || c0772d08.f2710o < 1) {
                        View mo1677p = mo1677p(this.f25379y);
                        if (mo1677p != null) {
                            c0766a0.f2685a = this.f25377w ? m10781D0() : m10780C0();
                            if (this.f25380z != Integer.MIN_VALUE) {
                                if (c0766a0.f2687c) {
                                    c0766a0.f2686b = (this.f25371q.m1811g() - this.f25380z) - this.f25371q.m1806b(mo1677p);
                                } else {
                                    c0766a0.f2686b = (this.f25371q.m1814j() + this.f25380z) - this.f25371q.m1809e(mo1677p);
                                }
                            } else if (this.f25371q.m1807c(mo1677p) > this.f25371q.m1815k()) {
                                c0766a0.f2686b = c0766a0.f2687c ? this.f25371q.m1811g() : this.f25371q.m1814j();
                            } else {
                                int m1809e = this.f25371q.m1809e(mo1677p) - this.f25371q.m1814j();
                                if (m1809e < 0) {
                                    c0766a0.f2686b = -m1809e;
                                } else {
                                    int m1811g = this.f25371q.m1811g() - this.f25371q.m1806b(mo1677p);
                                    if (m1811g < 0) {
                                        c0766a0.f2686b = m1811g;
                                    } else {
                                        c0766a0.f2686b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i14 = this.f25379y;
                            c0766a0.f2685a = i14;
                            int i15 = this.f25380z;
                            if (i15 == Integer.MIN_VALUE) {
                                if (m1686u() == 0) {
                                }
                                c0766a0.f2687c = z9;
                                c0766a0.f2686b = z9 ? staggeredGridLayoutManager.f25371q.m1811g() : staggeredGridLayoutManager.f25371q.m1814j();
                            } else if (c0766a0.f2687c) {
                                c0766a0.f2686b = staggeredGridLayoutManager.f25371q.m1811g() - i15;
                            } else {
                                c0766a0.f2686b = staggeredGridLayoutManager.f25371q.m1814j() + i15;
                            }
                            c0766a0.f2688d = true;
                        }
                    } else {
                        c0766a0.f2686b = Integer.MIN_VALUE;
                        c0766a0.f2685a = this.f25379y;
                    }
                    c0766a0.f2689e = true;
                }
            }
            if (this.f25361C) {
                int m1706b = c0758t.m1706b();
                for (int m1686u = m1686u() - 1; m1686u >= 0; m1686u--) {
                    i8 = AbstractC0747H.m1619C(m1685t(m1686u));
                    if (i8 >= 0 && i8 < m1706b) {
                        break;
                    }
                }
                i8 = 0;
                c0766a0.f2685a = i8;
                c0766a0.f2686b = Integer.MIN_VALUE;
                c0766a0.f2689e = true;
            } else {
                int m1706b2 = c0758t.m1706b();
                int m1686u2 = m1686u();
                for (int i16 = 0; i16 < m1686u2; i16++) {
                    int m1619C = AbstractC0747H.m1619C(m1685t(i16));
                    if (m1619C >= 0 && m1619C < m1706b2) {
                        i8 = m1619C;
                        break;
                    }
                }
                i8 = 0;
                c0766a0.f2685a = i8;
                c0766a0.f2686b = Integer.MIN_VALUE;
                c0766a0.f2689e = true;
            }
        }
        if (this.f25363E == null && this.f25379y == -1 && (c0766a0.f2687c != this.f25361C || m10786I0() != this.f25362D)) {
            c11272s.m18497B();
            c0766a0.f2688d = true;
        }
        if (m1686u() > 0 && ((c0772d0 = this.f25363E) == null || c0772d0.f2710o < 1)) {
            if (c0766a0.f2688d) {
                for (int i17 = 0; i17 < this.f25369o; i17++) {
                    this.f25370p[i17].m1769b();
                    int i18 = c0766a0.f2686b;
                    if (i18 != Integer.MIN_VALUE) {
                        C0774e0 c0774e02 = this.f25370p[i17];
                        c0774e02.f2725b = i18;
                        c0774e02.f2726c = i18;
                    }
                }
            } else if (z11 || c0766a0.f2690f == null) {
                for (int i19 = 0; i19 < this.f25369o; i19++) {
                    C0774e0 c0774e03 = this.f25370p[i19];
                    boolean z13 = this.f25377w;
                    int i20 = c0766a0.f2686b;
                    int m1773f = z13 ? c0774e03.m1773f(Integer.MIN_VALUE) : c0774e03.m1775h(Integer.MIN_VALUE);
                    c0774e03.m1769b();
                    if (m1773f != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = c0774e03.f2729f;
                        if ((!z13 || m1773f >= staggeredGridLayoutManager2.f25371q.m1811g()) && (z13 || m1773f <= staggeredGridLayoutManager2.f25371q.m1814j())) {
                            if (i20 != Integer.MIN_VALUE) {
                                m1773f += i20;
                            }
                            c0774e03.f2726c = m1773f;
                            c0774e03.f2725b = m1773f;
                        }
                    }
                }
                C0774e0[] c0774e0Arr = this.f25370p;
                int length = c0774e0Arr.length;
                int[] iArr = c0766a0.f2690f;
                if (iArr == null || iArr.length < length) {
                    c0766a0.f2690f = new int[staggeredGridLayoutManager.f25370p.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    c0766a0.f2690f[i21] = c0774e0Arr[i21].m1775h(Integer.MIN_VALUE);
                }
            } else {
                for (int i22 = 0; i22 < this.f25369o; i22++) {
                    C0774e0 c0774e04 = this.f25370p[i22];
                    c0774e04.m1769b();
                    int i23 = c0766a0.f2690f[i22];
                    c0774e04.f2725b = i23;
                    c0774e04.f2726c = i23;
                }
            }
        }
        m1675o(c0753n);
        C0789r c0789r = this.f25375u;
        c0789r.f2819a = false;
        int m1815k = this.f25372r.m1815k();
        this.f25374t = m1815k / this.f25369o;
        View.MeasureSpec.makeMeasureSpec(m1815k, this.f25372r.m1813i());
        m10797T0(c0766a0.f2685a);
        if (c0766a0.f2687c) {
            m10796S0(-1);
            m10803x0(c0753n, c0789r, c0758t);
            m10796S0(1);
            c0789r.f2821c = c0766a0.f2685a + c0789r.f2822d;
            m10803x0(c0753n, c0789r, c0758t);
        } else {
            m10796S0(1);
            m10803x0(c0753n, c0789r, c0758t);
            m10796S0(-1);
            c0789r.f2821c = c0766a0.f2685a + c0789r.f2822d;
            m10803x0(c0753n, c0789r, c0758t);
        }
        if (this.f25372r.m1813i() != 1073741824) {
            int m1686u3 = m1686u();
            float f8 = 0.0f;
            for (int i24 = 0; i24 < m1686u3; i24++) {
                View m1685t = m1685t(i24);
                float m1807c = this.f25372r.m1807c(m1685t);
                if (m1807c >= f8) {
                    ((C0768b0) m1685t.getLayoutParams()).getClass();
                    f8 = Math.max(f8, m1807c);
                }
            }
            int i25 = this.f25374t;
            int round = Math.round(f8 * this.f25369o);
            if (this.f25372r.m1813i() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f25372r.m1815k());
            }
            this.f25374t = round / this.f25369o;
            View.MeasureSpec.makeMeasureSpec(round, this.f25372r.m1813i());
            if (this.f25374t != i25) {
                for (int i26 = 0; i26 < m1686u3; i26++) {
                    View m1685t2 = m1685t(i26);
                    C0768b0 c0768b0 = (C0768b0) m1685t2.getLayoutParams();
                    c0768b0.getClass();
                    if (m10786I0() && this.f25373s == 1) {
                        int i27 = -((this.f25369o - 1) - c0768b0.f2695e.f2728e);
                        m1685t2.offsetLeftAndRight((this.f25374t * i27) - (i27 * i25));
                    } else {
                        int i28 = c0768b0.f2695e.f2728e;
                        int i29 = this.f25374t * i28;
                        int i30 = i28 * i25;
                        if (this.f25373s == 1) {
                            m1685t2.offsetLeftAndRight(i29 - i30);
                        } else {
                            m1685t2.offsetTopAndBottom(i29 - i30);
                        }
                    }
                }
            }
        }
        if (m1686u() > 0) {
            if (this.f25377w) {
                m10778A0(c0753n, c0758t, true);
                m10779B0(c0753n, c0758t, false);
            } else {
                m10779B0(c0753n, c0758t, true);
                m10778A0(c0753n, c0758t, false);
            }
        }
        if (z8 && !c0758t.f2644f && this.f25360B != 0 && m1686u() > 0 && m10785H0() != null) {
            RecyclerView recyclerView = this.f2604b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f25368J);
            }
        }
        z10 = false;
        if (c0758t.f2644f) {
            c0766a0.m1732a();
        }
        this.f25361C = c0766a0.f2687c;
        this.f25362D = m10786I0();
        if (z10) {
            c0766a0.m1732a();
            m10788K0(c0753n, c0758t, false);
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: L */
    public final void mo1633L() {
        this.f25359A.m18497B();
        for (int i8 = 0; i8 < this.f25369o; i8++) {
            this.f25370p[i8].m1769b();
        }
    }

    /* renamed from: L0 */
    public final boolean m10789L0(int i8) {
        if (this.f25373s == 0) {
            return (i8 == -1) != this.f25377w;
        }
        return ((i8 == -1) == this.f25377w) == m10786I0();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: M */
    public final void mo1634M(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2604b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f25368J);
        }
        for (int i8 = 0; i8 < this.f25369o; i8++) {
            this.f25370p[i8].m1769b();
        }
        recyclerView.requestLayout();
    }

    /* renamed from: M0 */
    public final void m10790M0(int i8) {
        int m10780C0;
        int i9;
        if (i8 > 0) {
            m10780C0 = m10781D0();
            i9 = 1;
        } else {
            m10780C0 = m10780C0();
            i9 = -1;
        }
        C0789r c0789r = this.f25375u;
        c0789r.f2819a = true;
        m10797T0(m10780C0);
        m10796S0(i9);
        c0789r.f2821c = m10780C0 + c0789r.f2822d;
        c0789r.f2820b = Math.abs(i8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0052, code lost:
    
        if (r8.f25373s == 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0058, code lost:
    
        if (r8.f25373s == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0064, code lost:
    
        if (m10786I0() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0070, code lost:
    
        if (m10786I0() == false) goto L37;
     */
    @Override // p038E3.AbstractC0747H
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo1635N(View view, int i8, C0753N c0753n, C0758T c0758t) {
        View view2;
        int i9;
        if (m1686u() != 0) {
            RecyclerView recyclerView = this.f2604b;
            if (recyclerView == null || (view2 = recyclerView.m10775y(view)) == null || ((ArrayList) this.f2603a.f24123p).contains(view2)) {
                view2 = null;
            }
            if (view2 != null) {
                m10794Q0();
                if (i8 == 1) {
                    if (this.f25373s != 1) {
                    }
                    i9 = -1;
                } else if (i8 == 2) {
                    if (this.f25373s != 1) {
                    }
                    i9 = 1;
                } else if (i8 != 17) {
                    if (i8 != 33) {
                        if (i8 == 66) {
                        }
                    }
                    i9 = Integer.MIN_VALUE;
                }
                if (i9 != Integer.MIN_VALUE) {
                    C0768b0 c0768b0 = (C0768b0) view2.getLayoutParams();
                    c0768b0.getClass();
                    C0774e0 c0774e0 = c0768b0.f2695e;
                    int m10781D0 = i9 == 1 ? m10781D0() : m10780C0();
                    m10797T0(m10781D0);
                    m10796S0(i9);
                    C0789r c0789r = this.f25375u;
                    c0789r.f2821c = c0789r.f2822d + m10781D0;
                    c0789r.f2820b = (int) (this.f25371q.m1815k() * 0.33333334f);
                    c0789r.f2826h = true;
                    c0789r.f2819a = false;
                    m10803x0(c0753n, c0789r, c0758t);
                    this.f25361C = this.f25377w;
                    View m1774g = c0774e0.m1774g(m10781D0, i9);
                    if (m1774g != null && m1774g != view2) {
                        return m1774g;
                    }
                    if (m10789L0(i9)) {
                        for (int i10 = this.f25369o - 1; i10 >= 0; i10--) {
                            View m1774g2 = this.f25370p[i10].m1774g(m10781D0, i9);
                            if (m1774g2 != null && m1774g2 != view2) {
                                return m1774g2;
                            }
                        }
                    } else {
                        for (int i11 = 0; i11 < this.f25369o; i11++) {
                            View m1774g3 = this.f25370p[i11].m1774g(m10781D0, i9);
                            if (m1774g3 != null && m1774g3 != view2) {
                                return m1774g3;
                            }
                        }
                    }
                    boolean z8 = (this.f25376v ^ true) == (i9 == -1);
                    View mo1677p = mo1677p(z8 ? c0774e0.m1770c() : c0774e0.m1771d());
                    if (mo1677p != null && mo1677p != view2) {
                        return mo1677p;
                    }
                    if (m10789L0(i9)) {
                        for (int i12 = this.f25369o - 1; i12 >= 0; i12--) {
                            if (i12 != c0774e0.f2728e) {
                                View mo1677p2 = mo1677p(z8 ? this.f25370p[i12].m1770c() : this.f25370p[i12].m1771d());
                                if (mo1677p2 != null && mo1677p2 != view2) {
                                    return mo1677p2;
                                }
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < this.f25369o; i13++) {
                            View mo1677p3 = mo1677p(z8 ? this.f25370p[i13].m1770c() : this.f25370p[i13].m1771d());
                            if (mo1677p3 != null && mo1677p3 != view2) {
                                return mo1677p3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: N0 */
    public final void m10791N0(C0753N c0753n, C0789r c0789r) {
        if (!c0789r.f2819a || c0789r.f2827i) {
            return;
        }
        if (c0789r.f2820b == 0) {
            if (c0789r.f2823e == -1) {
                m10792O0(c0753n, c0789r.f2825g);
                return;
            } else {
                m10793P0(c0753n, c0789r.f2824f);
                return;
            }
        }
        int i8 = 1;
        if (c0789r.f2823e == -1) {
            int i9 = c0789r.f2824f;
            int m1775h = this.f25370p[0].m1775h(i9);
            while (i8 < this.f25369o) {
                int m1775h2 = this.f25370p[i8].m1775h(i9);
                if (m1775h2 > m1775h) {
                    m1775h = m1775h2;
                }
                i8++;
            }
            int i10 = i9 - m1775h;
            m10792O0(c0753n, i10 < 0 ? c0789r.f2825g : c0789r.f2825g - Math.min(i10, c0789r.f2820b));
            return;
        }
        int i11 = c0789r.f2825g;
        int m1773f = this.f25370p[0].m1773f(i11);
        while (i8 < this.f25369o) {
            int m1773f2 = this.f25370p[i8].m1773f(i11);
            if (m1773f2 < m1773f) {
                m1773f = m1773f2;
            }
            i8++;
        }
        int i12 = m1773f - c0789r.f2825g;
        m10793P0(c0753n, i12 < 0 ? c0789r.f2824f : Math.min(i12, c0789r.f2820b) + c0789r.f2824f);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: O */
    public final void mo1636O(AccessibilityEvent accessibilityEvent) {
        super.mo1636O(accessibilityEvent);
        if (m1686u() > 0) {
            View m10805z0 = m10805z0(false);
            View m10804y0 = m10804y0(false);
            if (m10805z0 == null || m10804y0 == null) {
                return;
            }
            int m1619C = AbstractC0747H.m1619C(m10805z0);
            int m1619C2 = AbstractC0747H.m1619C(m10804y0);
            if (m1619C < m1619C2) {
                accessibilityEvent.setFromIndex(m1619C);
                accessibilityEvent.setToIndex(m1619C2);
            } else {
                accessibilityEvent.setFromIndex(m1619C2);
                accessibilityEvent.setToIndex(m1619C);
            }
        }
    }

    /* renamed from: O0 */
    public final void m10792O0(C0753N c0753n, int i8) {
        for (int m1686u = m1686u() - 1; m1686u >= 0; m1686u--) {
            View m1685t = m1685t(m1686u);
            if (this.f25371q.m1809e(m1685t) < i8 || this.f25371q.m1817m(m1685t) < i8) {
                return;
            }
            C0768b0 c0768b0 = (C0768b0) m1685t.getLayoutParams();
            c0768b0.getClass();
            if (c0768b0.f2695e.f2724a.size() == 1) {
                return;
            }
            C0774e0 c0774e0 = c0768b0.f2695e;
            ArrayList arrayList = c0774e0.f2724a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            C0768b0 c0768b02 = (C0768b0) view.getLayoutParams();
            c0768b02.f2695e = null;
            if (c0768b02.f2617a.m1714g() || c0768b02.f2617a.m1717j()) {
                c0774e0.f2727d -= c0774e0.f2729f.f25371q.m1807c(view);
            }
            if (size == 1) {
                c0774e0.f2725b = Integer.MIN_VALUE;
            }
            c0774e0.f2726c = Integer.MIN_VALUE;
            m1657e0(m1685t, c0753n);
        }
    }

    /* renamed from: P0 */
    public final void m10793P0(C0753N c0753n, int i8) {
        while (m1686u() > 0) {
            View m1685t = m1685t(0);
            if (this.f25371q.m1806b(m1685t) > i8 || this.f25371q.m1816l(m1685t) > i8) {
                return;
            }
            C0768b0 c0768b0 = (C0768b0) m1685t.getLayoutParams();
            c0768b0.getClass();
            if (c0768b0.f2695e.f2724a.size() == 1) {
                return;
            }
            C0774e0 c0774e0 = c0768b0.f2695e;
            ArrayList arrayList = c0774e0.f2724a;
            View view = (View) arrayList.remove(0);
            C0768b0 c0768b02 = (C0768b0) view.getLayoutParams();
            c0768b02.f2695e = null;
            if (arrayList.size() == 0) {
                c0774e0.f2726c = Integer.MIN_VALUE;
            }
            if (c0768b02.f2617a.m1714g() || c0768b02.f2617a.m1717j()) {
                c0774e0.f2727d -= c0774e0.f2729f.f25371q.m1807c(view);
            }
            c0774e0.f2725b = Integer.MIN_VALUE;
            m1657e0(m1685t, c0753n);
        }
    }

    /* renamed from: Q0 */
    public final void m10794Q0() {
        if (this.f25373s == 1 || !m10786I0()) {
            this.f25377w = this.f25376v;
        } else {
            this.f25377w = !this.f25376v;
        }
    }

    /* renamed from: R0 */
    public final int m10795R0(int i8, C0753N c0753n, C0758T c0758t) {
        if (m1686u() == 0 || i8 == 0) {
            return 0;
        }
        m10790M0(i8);
        C0789r c0789r = this.f25375u;
        int m10803x0 = m10803x0(c0753n, c0789r, c0758t);
        if (c0789r.f2820b >= m10803x0) {
            i8 = i8 < 0 ? -m10803x0 : m10803x0;
        }
        this.f25371q.m1818n(-i8);
        this.f25361C = this.f25377w;
        c0789r.f2820b = 0;
        m10791N0(c0753n, c0789r);
        return i8;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: S */
    public final void mo1640S(int i8, int i9) {
        m10784G0(i8, i9, 1);
    }

    /* renamed from: S0 */
    public final void m10796S0(int i8) {
        C0789r c0789r = this.f25375u;
        c0789r.f2823e = i8;
        c0789r.f2822d = this.f25377w != (i8 == -1) ? -1 : 1;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: T */
    public final void mo1641T() {
        this.f25359A.m18497B();
        m1662h0();
    }

    /* renamed from: T0 */
    public final void m10797T0(int i8) {
        C0789r c0789r = this.f25375u;
        boolean z8 = false;
        c0789r.f2820b = 0;
        c0789r.f2821c = i8;
        RecyclerView recyclerView = this.f2604b;
        if (recyclerView == null || !recyclerView.f25345t) {
            c0789r.f2825g = this.f25371q.m1810f();
            c0789r.f2824f = 0;
        } else {
            c0789r.f2824f = this.f25371q.m1814j();
            c0789r.f2825g = this.f25371q.m1811g();
        }
        c0789r.f2826h = false;
        c0789r.f2819a = true;
        if (this.f25371q.m1813i() == 0 && this.f25371q.m1810f() == 0) {
            z8 = true;
        }
        c0789r.f2827i = z8;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: U */
    public final void mo1642U(int i8, int i9) {
        m10784G0(i8, i9, 8);
    }

    /* renamed from: U0 */
    public final void m10798U0(C0774e0 c0774e0, int i8, int i9) {
        int i10 = c0774e0.f2727d;
        int i11 = c0774e0.f2728e;
        if (i8 != -1) {
            int i12 = c0774e0.f2726c;
            if (i12 == Integer.MIN_VALUE) {
                c0774e0.m1768a();
                i12 = c0774e0.f2726c;
            }
            if (i12 - i10 >= i9) {
                this.f25378x.set(i11, false);
                return;
            }
            return;
        }
        int i13 = c0774e0.f2725b;
        if (i13 == Integer.MIN_VALUE) {
            View view = (View) c0774e0.f2724a.get(0);
            C0768b0 c0768b0 = (C0768b0) view.getLayoutParams();
            c0774e0.f2725b = c0774e0.f2729f.f25371q.m1809e(view);
            c0768b0.getClass();
            i13 = c0774e0.f2725b;
        }
        if (i13 + i10 <= i9) {
            this.f25378x.set(i11, false);
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: V */
    public final void mo1643V(int i8, int i9) {
        m10784G0(i8, i9, 2);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: W */
    public final void mo1644W(int i8, int i9) {
        m10784G0(i8, i9, 4);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: X */
    public final void mo1645X(C0753N c0753n, C0758T c0758t) {
        m10788K0(c0753n, c0758t, true);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: Y */
    public final void mo1646Y(C0758T c0758t) {
        this.f25379y = -1;
        this.f25380z = Integer.MIN_VALUE;
        this.f25363E = null;
        this.f25365G.m1732a();
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: Z */
    public final void mo1647Z(Parcelable parcelable) {
        if (parcelable instanceof C0772d0) {
            C0772d0 c0772d0 = (C0772d0) parcelable;
            this.f25363E = c0772d0;
            if (this.f25379y != -1) {
                c0772d0.f2708m = -1;
                c0772d0.f2709n = -1;
                c0772d0.f2711p = null;
                c0772d0.f2710o = 0;
                c0772d0.f2712q = 0;
                c0772d0.f2713r = null;
                c0772d0.f2714s = null;
            }
            m1662h0();
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: a0 */
    public final Parcelable mo1649a0() {
        int m1775h;
        int m1814j;
        int[] iArr;
        C0772d0 c0772d0 = this.f25363E;
        if (c0772d0 != null) {
            C0772d0 c0772d02 = new C0772d0();
            c0772d02.f2710o = c0772d0.f2710o;
            c0772d02.f2708m = c0772d0.f2708m;
            c0772d02.f2709n = c0772d0.f2709n;
            c0772d02.f2711p = c0772d0.f2711p;
            c0772d02.f2712q = c0772d0.f2712q;
            c0772d02.f2713r = c0772d0.f2713r;
            c0772d02.f2715t = c0772d0.f2715t;
            c0772d02.f2716u = c0772d0.f2716u;
            c0772d02.f2717v = c0772d0.f2717v;
            c0772d02.f2714s = c0772d0.f2714s;
            return c0772d02;
        }
        C0772d0 c0772d03 = new C0772d0();
        c0772d03.f2715t = this.f25376v;
        c0772d03.f2716u = this.f25361C;
        c0772d03.f2717v = this.f25362D;
        C11272S c11272s = this.f25359A;
        if (c11272s == null || (iArr = (int[]) c11272s.f47926n) == null) {
            c0772d03.f2712q = 0;
        } else {
            c0772d03.f2713r = iArr;
            c0772d03.f2712q = iArr.length;
            c0772d03.f2714s = (ArrayList) c11272s.f47927o;
        }
        if (m1686u() <= 0) {
            c0772d03.f2708m = -1;
            c0772d03.f2709n = -1;
            c0772d03.f2710o = 0;
            return c0772d03;
        }
        c0772d03.f2708m = this.f25361C ? m10781D0() : m10780C0();
        View m10804y0 = this.f25377w ? m10804y0(true) : m10805z0(true);
        c0772d03.f2709n = m10804y0 != null ? AbstractC0747H.m1619C(m10804y0) : -1;
        int i8 = this.f25369o;
        c0772d03.f2710o = i8;
        c0772d03.f2711p = new int[i8];
        for (int i9 = 0; i9 < this.f25369o; i9++) {
            if (this.f25361C) {
                m1775h = this.f25370p[i9].m1773f(Integer.MIN_VALUE);
                if (m1775h != Integer.MIN_VALUE) {
                    m1814j = this.f25371q.m1811g();
                    m1775h -= m1814j;
                    c0772d03.f2711p[i9] = m1775h;
                } else {
                    c0772d03.f2711p[i9] = m1775h;
                }
            } else {
                m1775h = this.f25370p[i9].m1775h(Integer.MIN_VALUE);
                if (m1775h != Integer.MIN_VALUE) {
                    m1814j = this.f25371q.m1814j();
                    m1775h -= m1814j;
                    c0772d03.f2711p[i9] = m1775h;
                } else {
                    c0772d03.f2711p[i9] = m1775h;
                }
            }
        }
        return c0772d03;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: b */
    public final void mo1650b(String str) {
        RecyclerView recyclerView;
        if (this.f25363E != null || (recyclerView = this.f2604b) == null) {
            return;
        }
        recyclerView.m10758f(str);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: b0 */
    public final void mo1651b0(int i8) {
        if (i8 == 0) {
            m10799t0();
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: c */
    public final boolean mo1652c() {
        return this.f25373s == 0;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: d */
    public final boolean mo1654d() {
        return this.f25373s == 1;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: e */
    public final boolean mo1656e(C0748I c0748i) {
        return c0748i instanceof C0768b0;
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: g */
    public final void mo1659g(int i8, int i9, C0758T c0758t, C0785n c0785n) {
        C0789r c0789r;
        int m1773f;
        int i10;
        if (this.f25373s != 0) {
            i8 = i9;
        }
        if (m1686u() == 0 || i8 == 0) {
            return;
        }
        m10790M0(i8);
        int[] iArr = this.f25367I;
        if (iArr == null || iArr.length < this.f25369o) {
            this.f25367I = new int[this.f25369o];
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f25369o;
            c0789r = this.f25375u;
            if (i11 >= i13) {
                break;
            }
            if (c0789r.f2822d == -1) {
                m1773f = c0789r.f2824f;
                i10 = this.f25370p[i11].m1775h(m1773f);
            } else {
                m1773f = this.f25370p[i11].m1773f(c0789r.f2825g);
                i10 = c0789r.f2825g;
            }
            int i14 = m1773f - i10;
            if (i14 >= 0) {
                this.f25367I[i12] = i14;
                i12++;
            }
            i11++;
        }
        Arrays.sort(this.f25367I, 0, i12);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = c0789r.f2821c;
            if (i16 < 0 || i16 >= c0758t.m1706b()) {
                return;
            }
            c0785n.m1790b(c0789r.f2821c, this.f25367I[i15]);
            c0789r.f2821c += c0789r.f2822d;
        }
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: i */
    public final int mo1663i(C0758T c0758t) {
        return m10800u0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: i0 */
    public final int mo1664i0(int i8, C0753N c0753n, C0758T c0758t) {
        return m10795R0(i8, c0753n, c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: j */
    public final int mo1665j(C0758T c0758t) {
        return m10801v0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: j0 */
    public final int mo1666j0(int i8, C0753N c0753n, C0758T c0758t) {
        return m10795R0(i8, c0753n, c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: k */
    public final int mo1667k(C0758T c0758t) {
        return m10802w0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: l */
    public final int mo1669l(C0758T c0758t) {
        return m10800u0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: m */
    public final int mo1671m(C0758T c0758t) {
        return m10801v0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: m0 */
    public final void mo1672m0(Rect rect, int i8, int i9) {
        int m1623f;
        int m1623f2;
        int i10 = this.f25369o;
        int m1626A = m1626A() + m1689z();
        int m1688y = m1688y() + m1627B();
        if (this.f25373s == 1) {
            int height = rect.height() + m1688y;
            RecyclerView recyclerView = this.f2604b;
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            m1623f2 = AbstractC0747H.m1623f(i9, height, recyclerView.getMinimumHeight());
            m1623f = AbstractC0747H.m1623f(i8, (this.f25374t * i10) + m1626A, this.f2604b.getMinimumWidth());
        } else {
            int width = rect.width() + m1626A;
            RecyclerView recyclerView2 = this.f2604b;
            WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
            m1623f = AbstractC0747H.m1623f(i8, width, recyclerView2.getMinimumWidth());
            m1623f2 = AbstractC0747H.m1623f(i9, (this.f25374t * i10) + m1688y, this.f2604b.getMinimumHeight());
        }
        this.f2604b.setMeasuredDimension(m1623f, m1623f2);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: n */
    public final int mo1673n(C0758T c0758t) {
        return m10802w0(c0758t);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: q */
    public final C0748I mo1679q() {
        return this.f25373s == 0 ? new C0768b0(-2, -1) : new C0768b0(-1, -2);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: r */
    public final C0748I mo1681r(Context context, AttributeSet attributeSet) {
        return new C0768b0(context, attributeSet);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: s */
    public final C0748I mo1683s(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0768b0((ViewGroup.MarginLayoutParams) layoutParams) : new C0768b0(layoutParams);
    }

    @Override // p038E3.AbstractC0747H
    /* renamed from: s0 */
    public final boolean mo1684s0() {
        return this.f25363E == null;
    }

    /* renamed from: t0 */
    public final boolean m10799t0() {
        int m10780C0;
        if (m1686u() != 0 && this.f25360B != 0 && this.f2608f) {
            if (this.f25377w) {
                m10780C0 = m10781D0();
                m10780C0();
            } else {
                m10780C0 = m10780C0();
                m10781D0();
            }
            C11272S c11272s = this.f25359A;
            if (m10780C0 == 0 && m10785H0() != null) {
                c11272s.m18497B();
                this.f2607e = true;
                m1662h0();
                return true;
            }
        }
        return false;
    }

    /* renamed from: u0 */
    public final int m10800u0(C0758T c0758t) {
        if (m1686u() == 0) {
            return 0;
        }
        C0794w c0794w = this.f25371q;
        boolean z8 = !this.f25366H;
        return AbstractC4587d.m7642d(c0758t, c0794w, m10805z0(z8), m10804y0(z8), this, this.f25366H);
    }

    /* renamed from: v0 */
    public final int m10801v0(C0758T c0758t) {
        if (m1686u() == 0) {
            return 0;
        }
        C0794w c0794w = this.f25371q;
        boolean z8 = !this.f25366H;
        return AbstractC4587d.m7643e(c0758t, c0794w, m10805z0(z8), m10804y0(z8), this, this.f25366H, this.f25377w);
    }

    /* renamed from: w0 */
    public final int m10802w0(C0758T c0758t) {
        if (m1686u() == 0) {
            return 0;
        }
        C0794w c0794w = this.f25371q;
        boolean z8 = !this.f25366H;
        return AbstractC4587d.m7644f(c0758t, c0794w, m10805z0(z8), m10804y0(z8), this, this.f25366H);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* renamed from: x0 */
    public final int m10803x0(C0753N c0753n, C0789r c0789r, C0758T c0758t) {
        C0774e0 c0774e0;
        ?? r62;
        int i8;
        int m1775h;
        int m1807c;
        int m1814j;
        int m1807c2;
        int i9;
        int i10;
        int i11;
        int i12 = 1;
        this.f25378x.set(0, this.f25369o, true);
        C0789r c0789r2 = this.f25375u;
        int i13 = c0789r2.f2827i ? c0789r.f2823e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : c0789r.f2823e == 1 ? c0789r.f2825g + c0789r.f2820b : c0789r.f2824f - c0789r.f2820b;
        int i14 = c0789r.f2823e;
        for (int i15 = 0; i15 < this.f25369o; i15++) {
            if (!this.f25370p[i15].f2724a.isEmpty()) {
                m10798U0(this.f25370p[i15], i14, i13);
            }
        }
        int m1811g = this.f25377w ? this.f25371q.m1811g() : this.f25371q.m1814j();
        boolean z8 = false;
        while (true) {
            int i16 = c0789r.f2821c;
            if (!(i16 >= 0 && i16 < c0758t.m1706b()) || (!c0789r2.f2827i && this.f25378x.isEmpty())) {
                break;
            }
            View view = c0753n.m1702k(c0789r.f2821c, Long.MAX_VALUE).f2660a;
            c0789r.f2821c += c0789r.f2822d;
            C0768b0 c0768b0 = (C0768b0) view.getLayoutParams();
            int m1709b = c0768b0.f2617a.m1709b();
            C11272S c11272s = this.f25359A;
            int[] iArr = (int[]) c11272s.f47926n;
            int i17 = (iArr == null || m1709b >= iArr.length) ? -1 : iArr[m1709b];
            if (i17 == -1) {
                if (m10789L0(c0789r.f2823e)) {
                    i10 = this.f25369o - i12;
                    i9 = -1;
                    i11 = -1;
                } else {
                    i9 = this.f25369o;
                    i10 = 0;
                    i11 = 1;
                }
                C0774e0 c0774e02 = null;
                if (c0789r.f2823e == i12) {
                    int m1814j2 = this.f25371q.m1814j();
                    int i18 = Integer.MAX_VALUE;
                    while (i10 != i9) {
                        C0774e0 c0774e03 = this.f25370p[i10];
                        int m1773f = c0774e03.m1773f(m1814j2);
                        if (m1773f < i18) {
                            i18 = m1773f;
                            c0774e02 = c0774e03;
                        }
                        i10 += i11;
                    }
                } else {
                    int m1811g2 = this.f25371q.m1811g();
                    int i19 = Integer.MIN_VALUE;
                    while (i10 != i9) {
                        C0774e0 c0774e04 = this.f25370p[i10];
                        int m1775h2 = c0774e04.m1775h(m1811g2);
                        if (m1775h2 > i19) {
                            c0774e02 = c0774e04;
                            i19 = m1775h2;
                        }
                        i10 += i11;
                    }
                }
                c0774e0 = c0774e02;
                c11272s.m18501H(m1709b);
                ((int[]) c11272s.f47926n)[m1709b] = c0774e0.f2728e;
            } else {
                c0774e0 = this.f25370p[i17];
            }
            c0768b0.f2695e = c0774e0;
            if (c0789r.f2823e == 1) {
                r62 = 0;
                m1648a(view, -1, false);
            } else {
                r62 = 0;
                m1648a(view, 0, false);
            }
            if (this.f25373s == 1) {
                i8 = 1;
                m10787J0(view, AbstractC0747H.m1624v(this.f25374t, this.f2613k, r62, r62, ((ViewGroup.MarginLayoutParams) c0768b0).width), AbstractC0747H.m1624v(this.f2616n, this.f2614l, m1688y() + m1627B(), true, ((ViewGroup.MarginLayoutParams) c0768b0).height));
            } else {
                i8 = 1;
                m10787J0(view, AbstractC0747H.m1624v(this.f2615m, this.f2613k, m1626A() + m1689z(), true, ((ViewGroup.MarginLayoutParams) c0768b0).width), AbstractC0747H.m1624v(this.f25374t, this.f2614l, 0, false, ((ViewGroup.MarginLayoutParams) c0768b0).height));
            }
            if (c0789r.f2823e == i8) {
                m1807c = c0774e0.m1773f(m1811g);
                m1775h = this.f25371q.m1807c(view) + m1807c;
            } else {
                m1775h = c0774e0.m1775h(m1811g);
                m1807c = m1775h - this.f25371q.m1807c(view);
            }
            if (c0789r.f2823e == 1) {
                C0774e0 c0774e05 = c0768b0.f2695e;
                c0774e05.getClass();
                C0768b0 c0768b02 = (C0768b0) view.getLayoutParams();
                c0768b02.f2695e = c0774e05;
                ArrayList arrayList = c0774e05.f2724a;
                arrayList.add(view);
                c0774e05.f2726c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    c0774e05.f2725b = Integer.MIN_VALUE;
                }
                if (c0768b02.f2617a.m1714g() || c0768b02.f2617a.m1717j()) {
                    c0774e05.f2727d = c0774e05.f2729f.f25371q.m1807c(view) + c0774e05.f2727d;
                }
            } else {
                C0774e0 c0774e06 = c0768b0.f2695e;
                c0774e06.getClass();
                C0768b0 c0768b03 = (C0768b0) view.getLayoutParams();
                c0768b03.f2695e = c0774e06;
                ArrayList arrayList2 = c0774e06.f2724a;
                arrayList2.add(0, view);
                c0774e06.f2725b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    c0774e06.f2726c = Integer.MIN_VALUE;
                }
                if (c0768b03.f2617a.m1714g() || c0768b03.f2617a.m1717j()) {
                    c0774e06.f2727d = c0774e06.f2729f.f25371q.m1807c(view) + c0774e06.f2727d;
                }
            }
            if (m10786I0() && this.f25373s == 1) {
                m1807c2 = this.f25372r.m1811g() - (((this.f25369o - 1) - c0774e0.f2728e) * this.f25374t);
                m1814j = m1807c2 - this.f25372r.m1807c(view);
            } else {
                m1814j = this.f25372r.m1814j() + (c0774e0.f2728e * this.f25374t);
                m1807c2 = this.f25372r.m1807c(view) + m1814j;
            }
            if (this.f25373s == 1) {
                AbstractC0747H.m1622I(view, m1814j, m1807c, m1807c2, m1775h);
            } else {
                AbstractC0747H.m1622I(view, m1807c, m1814j, m1775h, m1807c2);
            }
            m10798U0(c0774e0, c0789r2.f2823e, i13);
            m10791N0(c0753n, c0789r2);
            if (c0789r2.f2826h && view.hasFocusable()) {
                this.f25378x.set(c0774e0.f2728e, false);
            }
            i12 = 1;
            z8 = true;
        }
        if (!z8) {
            m10791N0(c0753n, c0789r2);
        }
        int m1814j3 = c0789r2.f2823e == -1 ? this.f25371q.m1814j() - m10783F0(this.f25371q.m1814j()) : m10782E0(this.f25371q.m1811g()) - this.f25371q.m1811g();
        if (m1814j3 > 0) {
            return Math.min(c0789r.f2820b, m1814j3);
        }
        return 0;
    }

    /* renamed from: y0 */
    public final View m10804y0(boolean z8) {
        int m1814j = this.f25371q.m1814j();
        int m1811g = this.f25371q.m1811g();
        View view = null;
        for (int m1686u = m1686u() - 1; m1686u >= 0; m1686u--) {
            View m1685t = m1685t(m1686u);
            int m1809e = this.f25371q.m1809e(m1685t);
            int m1806b = this.f25371q.m1806b(m1685t);
            if (m1806b > m1814j && m1809e < m1811g) {
                if (m1806b <= m1811g || !z8) {
                    return m1685t;
                }
                if (view == null) {
                    view = m1685t;
                }
            }
        }
        return view;
    }

    /* renamed from: z0 */
    public final View m10805z0(boolean z8) {
        int m1814j = this.f25371q.m1814j();
        int m1811g = this.f25371q.m1811g();
        int m1686u = m1686u();
        View view = null;
        for (int i8 = 0; i8 < m1686u; i8++) {
            View m1685t = m1685t(i8);
            int m1809e = this.f25371q.m1809e(m1685t);
            if (this.f25371q.m1806b(m1685t) > m1814j && m1809e < m1811g) {
                if (m1809e >= m1814j || !z8) {
                    return m1685t;
                }
                if (view == null) {
                    view = m1685t;
                }
            }
        }
        return view;
    }
}
