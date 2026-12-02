package p029D2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.anilili.data.model.StreamItem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import p003A2.C0031B0;
import p041E6.C0900B;
import p041E6.C0914m;
import p100L4.EnumC2935s;
import p109M4.C3057n0;
import p125O4.AbstractC3265D2;
import p125O4.C3389h0;
import p125O4.C3467y0;
import p129P.AbstractC3489c;
import p164T1.C4476f;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5614D;
import p199X1.C5642y;
import p208Y1.C5738s;
import p208Y1.InterfaceC5739t;
import p266e7.AbstractC7034a;
import p279g2.C7402D;
import p279g2.C7452o;
import p279g2.C7464u;
import p279g2.InterfaceC7467v0;
import p294i.AbstractC7721a;
import p300i5.C8213r2;
import p335m2.C10127h;
import p358p.AbstractC10464l0;
import p358p.C10479t;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p395t2.AbstractServiceC10996s;
import p395t2.C10982e;
import p395t2.C10983f;
import p395t2.C10994q;
import p423w7.C11862s;

/* renamed from: D2.z */
/* loaded from: classes3.dex */
public final class C0585z {

    /* renamed from: a */
    public int f2095a;

    /* renamed from: b */
    public final Object f2096b;

    /* renamed from: c */
    public final Object f2097c;

    /* renamed from: d */
    public Object f2098d;

    /* renamed from: e */
    public Object f2099e;

    /* renamed from: f */
    public Object f2100f;

    public C0585z(View view) {
        this.f2095a = -1;
        this.f2096b = view;
        this.f2097c = C10479t.m16790a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r8 < r0.f22747n) goto L32;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1434a(long j8, C5642y c5642y) {
        int i8 = this.f2095a;
        if (i8 != 0) {
            PriorityQueue priorityQueue = (PriorityQueue) this.f2099e;
            if (i8 != -1 && priorityQueue.size() >= this.f2095a) {
                C5738s c5738s = (C5738s) priorityQueue.peek();
                String str = AbstractC5617G.f22445a;
            }
            ArrayDeque arrayDeque = (ArrayDeque) this.f2097c;
            C5642y c5642y2 = arrayDeque.isEmpty() ? new C5642y() : (C5642y) arrayDeque.pop();
            c5642y2.m9405K(c5642y.m9410a());
            System.arraycopy(c5642y.f22535a, c5642y.f22536b, c5642y2.f22535a, 0, c5642y2.m9410a());
            C5738s c5738s2 = (C5738s) this.f2100f;
            if (c5738s2 != null && j8 == c5738s2.f22747n) {
                c5738s2.f22746m.add(c5642y2);
                return;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.f2098d;
            C5738s c5738s3 = arrayDeque2.isEmpty() ? new C5738s() : (C5738s) arrayDeque2.pop();
            c5738s3.getClass();
            AbstractC3489c.m6489z(j8 != -9223372036854775807L);
            ArrayList arrayList = c5738s3.f22746m;
            AbstractC3489c.m6426F(arrayList.isEmpty());
            c5738s3.f22747n = j8;
            arrayList.add(c5642y2);
            priorityQueue.add(c5738s3);
            this.f2100f = c5738s3;
            int i9 = this.f2095a;
            if (i9 != -1) {
                m1436c(i9);
                return;
            }
            return;
        }
        ((InterfaceC5739t) this.f2096b).mo256f(j8, c5642y);
    }

    /* renamed from: b */
    public void m1435b() {
        View view = (View) this.f2096b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C8213r2) this.f2098d) != null) {
                if (((C8213r2) this.f2100f) == null) {
                    this.f2100f = new C8213r2(1);
                }
                C8213r2 c8213r2 = (C8213r2) this.f2100f;
                c8213r2.f35179d = null;
                c8213r2.f35178c = false;
                c8213r2.f35180e = null;
                c8213r2.f35177b = false;
                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                ColorStateList m17739c = AbstractC10906B.m17739c(view);
                if (m17739c != null) {
                    c8213r2.f35178c = true;
                    c8213r2.f35179d = m17739c;
                }
                PorterDuff.Mode m17740d = AbstractC10906B.m17740d(view);
                if (m17740d != null) {
                    c8213r2.f35177b = true;
                    c8213r2.f35180e = m17740d;
                }
                if (c8213r2.f35178c || c8213r2.f35177b) {
                    C10479t.m16792d(background, c8213r2, view.getDrawableState());
                    return;
                }
            }
            C8213r2 c8213r22 = (C8213r2) this.f2099e;
            if (c8213r22 != null) {
                C10479t.m16792d(background, c8213r22, view.getDrawableState());
                return;
            }
            C8213r2 c8213r23 = (C8213r2) this.f2098d;
            if (c8213r23 != null) {
                C10479t.m16792d(background, c8213r23, view.getDrawableState());
            }
        }
    }

    /* renamed from: c */
    public void m1436c(int i8) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue priorityQueue = (PriorityQueue) this.f2099e;
            if (priorityQueue.size() <= i8) {
                return;
            }
            C5738s c5738s = (C5738s) priorityQueue.poll();
            String str = AbstractC5617G.f22445a;
            int i9 = 0;
            while (true) {
                int size = c5738s.f22746m.size();
                arrayList = c5738s.f22746m;
                if (i9 >= size) {
                    break;
                }
                ((InterfaceC5739t) this.f2096b).mo256f(c5738s.f22747n, (C5642y) arrayList.get(i9));
                ((ArrayDeque) this.f2097c).push((C5642y) arrayList.get(i9));
                i9++;
            }
            arrayList.clear();
            C5738s c5738s2 = (C5738s) this.f2100f;
            if (c5738s2 != null && c5738s2.f22747n == c5738s.f22747n) {
                this.f2100f = null;
            }
            ((ArrayDeque) this.f2098d).push(c5738s);
        }
    }

    /* renamed from: d */
    public ColorStateList m1437d() {
        C8213r2 c8213r2 = (C8213r2) this.f2099e;
        if (c8213r2 != null) {
            return (ColorStateList) c8213r2.f35179d;
        }
        return null;
    }

    /* renamed from: e */
    public PorterDuff.Mode m1438e() {
        C8213r2 c8213r2 = (C8213r2) this.f2099e;
        if (c8213r2 != null) {
            return (PorterDuff.Mode) c8213r2.f35180e;
        }
        return null;
    }

    /* renamed from: f */
    public void m1439f(AttributeSet attributeSet, int i8) {
        ColorStateList m16685i;
        View view = (View) this.f2096b;
        Context context = view.getContext();
        int[] iArr = AbstractC7721a.f31591y;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr, i8);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        View view2 = (View) this.f2096b;
        AbstractC10914J.m17773g(view2, view2.getContext(), iArr, attributeSet, (TypedArray) m16219C.f43375o, i8);
        try {
            if (typedArray.hasValue(0)) {
                this.f2095a = typedArray.getResourceId(0, -1);
                C10479t c10479t = (C10479t) this.f2097c;
                Context context2 = view.getContext();
                int i9 = this.f2095a;
                synchronized (c10479t) {
                    m16685i = c10479t.f44559a.m16685i(context2, i9);
                }
                if (m16685i != null) {
                    m1444k(m16685i);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC10906B.m17742f(view, m16219C.m16243v(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC10906B.m17743g(view, AbstractC10464l0.m16777b(typedArray.getInt(2, -1), null));
            }
            m16219C.m16223D();
        } catch (Throwable th) {
            m16219C.m16223D();
            throw th;
        }
    }

    /* renamed from: g */
    public void m1440g(C10983f c10983f) {
        Object m7903z;
        C3389h0 c3389h0;
        int m5804e;
        C10994q m17945d;
        Uri uri;
        Context context;
        AbstractC5444k.m9028h(c10983f, "helper");
        InterfaceC7467v0 interfaceC7467v0 = c10983f.f46661e;
        String str = (String) this.f2096b;
        EnumC2935s enumC2935s = (EnumC2935s) this.f2099e;
        try {
            C4716u0 c4716u0 = new C4716u0();
            c4716u0.f18593C = true;
            Integer num = enumC2935s.f10607o;
            if (num != null) {
                int intValue = num.intValue();
                c4716u0.f18596a = Integer.MAX_VALUE;
                c4716u0.f18597b = intValue;
            }
            C4718v0 c4718v0 = new C4718v0(c4716u0);
            int m17946e = c10983f.m17946e();
            int i8 = 0;
            while (true) {
                c3389h0 = (C3389h0) this.f2098d;
                if (i8 >= m17946e) {
                    break;
                }
                C4718v0 m5812i = AbstractC3265D2.m5812i(c4718v0, c10983f.m17947f(i8), c3389h0.f12239h);
                try {
                    c10983f.m17944c();
                    c10983f.m17944c();
                    for (int i9 = 0; i9 < interfaceC7467v0.size(); i9++) {
                        c10983f.f46670n[i8][i9].clear();
                    }
                    c10983f.m17943b(i8, m5812i);
                    i8++;
                } catch (C7452o e3) {
                    throw new IllegalStateException(e3);
                }
            }
            C3467y0 c3467y0 = C3467y0.f12539a;
            Integer m6255b = C3467y0.m6255b(c10983f);
            C3389h0 m6073a = m6255b != null ? C3389h0.m6073a(c3389h0, null, null, m6255b.intValue() + "p", null, null, 2064383) : c3389h0;
            m5804e = AbstractC3265D2.m5804e(c10983f, c4718v0);
            C3467y0.f12545g.put(str, m6073a);
            C11862s c11862s = C3467y0.f12540b;
            c11862s.getClass();
            byte[] bytes = c11862s.m19039c(C3389h0.Companion.serializer(), m6073a).getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            m17945d = c10983f.m17945d(str, bytes);
            uri = m17945d.f46721n;
            C3467y0.f12548j.put(uri.toString(), m17945d);
            context = C3467y0.f12558t;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractServiceC10996s.m17977c(context, m17945d);
        C3057n0 c3057n0 = C3057n0.f11008a;
        String str2 = c3389h0.f12238g;
        String host = uri.getHost();
        if (host == null) {
            host = "unknown";
        }
        c3057n0.m5415e("Episode download queued id=" + str + " provider=" + str2 + " host=" + host + " tracks=" + m17945d.f46723p.size() + " subtitles=" + c3389h0.f12246o.size() + " textTracks=" + m5804e + " quality=" + enumC2935s.f10606n);
        C3467y0.m6262j(str, c3389h0);
        m7903z = C0900B.f3255a;
        C10982e c10982e = c10983f.f46667k;
        if (c10982e != null && !c10982e.f46655w) {
            c10982e.f46655w = true;
            c10982e.f46651s.sendEmptyMessage(4);
        }
        c10983f.f46660d.mo1378f();
        interfaceC7467v0.mo8656a();
        C3467y0 c3467y02 = C3467y0.f12539a;
        C3467y0.m6263n(str);
        ((InterfaceC5042c) this.f2097c).mo350c(new C0914m(m7903z));
    }

    /* renamed from: h */
    public void m1441h() {
        this.f2095a = -1;
        m1444k(null);
        m1435b();
    }

    /* renamed from: i */
    public void m1442i(int i8) {
        ColorStateList colorStateList;
        this.f2095a = i8;
        C10479t c10479t = (C10479t) this.f2097c;
        if (c10479t != null) {
            Context context = ((View) this.f2096b).getContext();
            synchronized (c10479t) {
                colorStateList = c10479t.f44559a.m16685i(context, i8);
            }
        } else {
            colorStateList = null;
        }
        m1444k(colorStateList);
        m1435b();
    }

    /* renamed from: j */
    public void m1443j(Runnable runnable) {
        C5614D c5614d = (C5614D) this.f2096b;
        if (c5614d.f22438a.getLooper().getThread().isAlive()) {
            c5614d.m9245f(runnable);
        }
    }

    /* renamed from: k */
    public void m1444k(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C8213r2) this.f2098d) == null) {
                this.f2098d = new C8213r2(1);
            }
            C8213r2 c8213r2 = (C8213r2) this.f2098d;
            c8213r2.f35179d = colorStateList;
            c8213r2.f35178c = true;
        } else {
            this.f2098d = null;
        }
        m1435b();
    }

    /* renamed from: l */
    public void m1445l(int i8) {
        AbstractC3489c.m6426F(i8 >= 0);
        this.f2095a = i8;
        m1436c(i8);
    }

    /* renamed from: m */
    public void m1446m(ColorStateList colorStateList) {
        if (((C8213r2) this.f2099e) == null) {
            this.f2099e = new C8213r2(1);
        }
        C8213r2 c8213r2 = (C8213r2) this.f2099e;
        c8213r2.f35179d = colorStateList;
        c8213r2.f35178c = true;
        m1435b();
    }

    /* renamed from: n */
    public void m1447n(PorterDuff.Mode mode) {
        if (((C8213r2) this.f2099e) == null) {
            this.f2099e = new C8213r2(1);
        }
        C8213r2 c8213r2 = (C8213r2) this.f2099e;
        c8213r2.f35180e = mode;
        c8213r2.f35177b = true;
        m1435b();
    }

    /* renamed from: o */
    public void m1448o(Object obj) {
        Object obj2 = this.f2099e;
        this.f2099e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        C7464u c7464u = (C7464u) this.f2098d;
        c7464u.getClass();
        ((Integer) obj2).getClass();
        Integer num = (Integer) obj;
        int intValue = num.intValue();
        C7402D c7402d = c7464u.f30760n;
        c7402d.m12788F1();
        c7402d.m12808u1(1, num, 10);
        c7402d.m12808u1(2, num, 10);
        c7402d.f30393z.m9387f(21, new C4476f(intValue, 2));
    }

    public C0585z(InterfaceC5739t interfaceC5739t) {
        this.f2096b = interfaceC5739t;
        this.f2097c = new ArrayDeque();
        this.f2098d = new ArrayDeque();
        this.f2099e = new PriorityQueue();
        this.f2095a = -1;
    }

    public C0585z(Object obj, Looper looper, Looper looper2, C5612B c5612b, C7464u c7464u) {
        this.f2096b = c5612b.m9237a(looper, null);
        this.f2097c = c5612b.m9237a(looper2, null);
        this.f2099e = obj;
        this.f2100f = obj;
        this.f2098d = c7464u;
    }

    public C0585z(int[] iArr, C0031B0[] c0031b0Arr, int[] iArr2, int[][][] iArr3, C0031B0 c0031b0) {
        this.f2096b = iArr;
        this.f2098d = c0031b0Arr;
        this.f2099e = iArr3;
        this.f2097c = iArr2;
        this.f2100f = c0031b0;
        this.f2095a = iArr.length;
    }

    public C0585z(int i8, EnumC2935s enumC2935s, C3389h0 c3389h0, InterfaceC5042c interfaceC5042c, StreamItem streamItem, String str) {
        this.f2096b = str;
        this.f2097c = interfaceC5042c;
        this.f2098d = c3389h0;
        this.f2099e = enumC2935s;
        this.f2095a = i8;
        this.f2100f = streamItem;
    }
}
