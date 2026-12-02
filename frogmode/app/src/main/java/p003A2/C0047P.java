package p003A2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.widget.ImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.chromium.net.C10375b;
import org.xmlpull.v1.XmlPullParserException;
import p009B0.AbstractC0277H;
import p009B0.C0272C;
import p009B0.C0273D;
import p009B0.C0287d;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p011B2.C0320d;
import p044F0.InterfaceC1041r;
import p070I0.C1634q0;
import p070I0.InterfaceC1614j1;
import p072I2.AbstractC1730b;
import p072I2.C1737i;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1749u;
import p072I2.InterfaceC1738j;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p194W5.C5429g;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p206Y.C5707d;
import p225a2.InterfaceC5883g;
import p244c1.AbstractC6456k;
import p244c1.AbstractC6463r;
import p248c5.AbstractC6537b;
import p270f2.RunnableC7125f0;
import p292h6.C7617c;
import p292h6.C7621g;
import p294i.AbstractC7721a;
import p296i1.AbstractC7744a;
import p300i5.C8213r2;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p301i6.C8319S;
import p301i6.C8320T;
import p301i6.C8364s0;
import p325l1.AbstractC9554b;
import p325l1.AbstractC9555c;
import p335m2.C10127h;
import p339m6.InterfaceC10200y;
import p350o0.C10333c;
import p358p.AbstractC10464l0;
import p358p.C10479t;
import p394t1.AbstractC10914J;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11114t0;
import p396t3.RunnableC11087k0;
import p402u2.AbstractC11253y;
import p402u2.C11240l;
import p402u2.C11241m;
import p402u2.C11254z;

/* renamed from: A2.P */
/* loaded from: classes3.dex */
public class C0047P implements InterfaceC1738j, InterfaceC10200y {

    /* renamed from: m */
    public final /* synthetic */ int f104m;

    /* renamed from: n */
    public int f105n;

    /* renamed from: o */
    public Object f106o;

    /* renamed from: p */
    public Object f107p;

    public C0047P(int i8, int i9) {
        this.f104m = i9;
        switch (i9) {
            case 11:
                this.f106o = new Object[i8 * 2];
                this.f105n = 0;
                break;
            default:
                this.f105n = i8;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01df, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r4.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0047P m92e(Resources resources, int i8, Resources.Theme theme) {
        int next;
        float f8;
        float f9;
        Object radialGradient;
        int i9 = 13;
        XmlResourceParser xml = resources.getXml(i8);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList m15847b = AbstractC9555c.m15847b(resources, xml, asAttributeSet, theme);
                return new C0047P(obj, m15847b, m15847b.getDefaultColor(), i9);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray m15841g = AbstractC9554b.m15841g(resources, theme, asAttributeSet, AbstractC7744a.f31650d);
        float f10 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null) ? 0.0f : m15841g.getFloat(8, 0.0f);
        float f11 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? m15841g.getFloat(9, 0.0f) : 0.0f;
        float f12 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? m15841g.getFloat(10, 0.0f) : 0.0f;
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? m15841g.getFloat(11, 0.0f) : 0.0f;
        float f14 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null) ? 0.0f : m15841g.getFloat(3, 0.0f);
        float f15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? m15841g.getFloat(4, 0.0f) : 0.0f;
        int i10 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null) ? 0 : m15841g.getInt(2, 0);
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? m15841g.getColor(0, 0) : 0;
        boolean z8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? m15841g.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? m15841g.getColor(1, 0) : 0;
        int i11 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? m15841g.getInt(6, 0) : 0;
        float f16 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? m15841g.getFloat(5, 0.0f) : 0.0f;
        m15841g.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f17 = f16;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f8 = f10;
            if (next2 == 1) {
                f9 = f11;
                break;
            }
            int depth2 = xml.getDepth();
            f9 = f11;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray m15841g2 = AbstractC9554b.m15841g(resources, theme, asAttributeSet, AbstractC7744a.f31651e);
                boolean hasValue = m15841g2.hasValue(0);
                boolean hasValue2 = m15841g2.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color4 = m15841g2.getColor(0, 0);
                float f18 = m15841g2.getFloat(1, 0.0f);
                m15841g2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f18));
            }
            f10 = f8;
            f11 = f9;
        }
        C1634q0 c1634q0 = arrayList2.size() > 0 ? new C1634q0(arrayList2, arrayList) : null;
        if (c1634q0 == null) {
            c1634q0 = z8 ? new C1634q0(color, color2, color3) : new C1634q0(color, color3);
        }
        if (i10 != 1) {
            if (i10 != 2) {
                radialGradient = new LinearGradient(f8, f9, f12, f13, c1634q0.f5698a, c1634q0.f5699b, i11 != 1 ? i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
            } else {
                radialGradient = new SweepGradient(f14, f15, c1634q0.f5698a, c1634q0.f5699b);
            }
        } else {
            if (f17 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            radialGradient = new RadialGradient(f14, f15, f17, c1634q0.f5698a, c1634q0.f5699b, i11 != 1 ? i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        }
        return new C0047P(radialGradient, null, 0, 13);
    }

    /* renamed from: z */
    private final /* synthetic */ void m93z() {
    }

    /* renamed from: A */
    public Object m94A() {
        int i8 = this.f105n;
        if (i8 <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int i9 = i8 - 1;
        int i10 = ((int[]) this.f106o)[i9];
        C5707d c5707d = ((C5707d[]) this.f107p)[i9];
        AbstractC5444k.m9025e(c5707d);
        if (i10 > 0) {
            ((int[]) this.f106o)[i9] = r3[i9] - 1;
        } else if (i10 == 0) {
            ((C5707d[]) this.f107p)[i9] = null;
            this.f105n--;
        }
        return c5707d.f22630m[i10];
    }

    /* renamed from: B */
    public void m95B(C5707d c5707d) {
        if (c5707d.m9511k()) {
            return;
        }
        int i8 = this.f105n;
        int[] iArr = (int[]) this.f106o;
        if (i8 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f106o = copyOf;
            C5707d[] c5707dArr = (C5707d[]) this.f107p;
            Object[] copyOf2 = Arrays.copyOf(c5707dArr, c5707dArr.length * 2);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f107p = (C5707d[]) copyOf2;
        }
        ((int[]) this.f106o)[i8] = c5707d.f22632o - 1;
        ((C5707d[]) this.f107p)[i8] = c5707d;
        this.f105n++;
    }

    /* renamed from: C */
    public C0047P mo96C(Object obj, Object obj2) {
        int i8 = (this.f105n + 1) * 2;
        Object[] objArr = (Object[]) this.f106o;
        if (i8 > objArr.length) {
            this.f106o = Arrays.copyOf(objArr, AbstractC8312K.m13903g(objArr.length, i8));
        }
        AbstractC8367u.m13978f(obj, obj2);
        Object[] objArr2 = (Object[]) this.f106o;
        int i9 = this.f105n;
        int i10 = i9 * 2;
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        this.f105n = i9 + 1;
        return this;
    }

    /* renamed from: D */
    public C0047P mo97D(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.f105n) * 2;
            Object[] objArr = (Object[]) this.f106o;
            if (size > objArr.length) {
                this.f106o = Arrays.copyOf(objArr, AbstractC8312K.m13903g(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            mo96C(entry.getKey(), entry.getValue());
        }
        return this;
    }

    /* renamed from: E */
    public void m98E() {
        AbstractC3489c.m6427G((C11254z) this.f106o);
        C8319S c8319s = ((C11254z) this.f106o).f47875c.f47802a;
        HashMap hashMap = new HashMap();
        for (String str : c8319s.f35905p.keySet()) {
            if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                hashMap.put(str, (String) AbstractC8367u.m13987p(c8319s.m13930d(str)));
            }
        }
        C11254z c11254z = (C11254z) this.f106o;
        m99F(m113k(c11254z.f47874b, ((C11240l) this.f107p).f47798w, hashMap, c11254z.f47873a));
    }

    /* renamed from: F */
    public void m99F(C11254z c11254z) {
        String m18453b = c11254z.f47875c.m18453b("CSeq");
        m18453b.getClass();
        int parseInt = Integer.parseInt(m18453b);
        C11240l c11240l = (C11240l) this.f107p;
        AbstractC3489c.m6426F(c11240l.f47793r.get(parseInt) == null);
        c11240l.f47793r.append(parseInt, c11254z);
        c11240l.f47796u.m18464c(AbstractC11253y.m18470f(c11254z));
        this.f106o = c11254z;
    }

    /* renamed from: G */
    public void m100G(InterfaceC1041r interfaceC1041r) {
        this.f106o = interfaceC1041r;
    }

    /* renamed from: H */
    public List m101H(CharSequence charSequence) {
        charSequence.getClass();
        C5179E c5179e = (C5179E) this.f107p;
        c5179e.getClass();
        C7621g c7621g = new C7621g(c5179e, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (c7621g.hasNext()) {
            arrayList.add((String) c7621g.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: I */
    public void m102I(int i8, long j8, long j9) {
        C0034D c0034d = new C0034D(1, i8, null, 3, null, AbstractC5617G.m9307m0(j8), AbstractC5617G.m9307m0(j9));
        C0039H c0039h = (C0039H) this.f106o;
        c0039h.getClass();
        m108f(new C0044M(this, c0039h, c0034d, 0));
    }

    /* renamed from: J */
    public void m103J(Set set) {
        if (set instanceof Collection) {
            int size = set.size() + this.f105n;
            Object[] objArr = (Object[]) this.f106o;
            int length = objArr.length;
            int i8 = size + size;
            if (i8 > length) {
                this.f106o = Arrays.copyOf(objArr, AbstractC6456k.m11118G(length, i8));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i9 = this.f105n + 1;
            Object[] objArr2 = (Object[]) this.f106o;
            int length2 = objArr2.length;
            int i10 = i9 + i9;
            if (i10 > length2) {
                this.f106o = Arrays.copyOf(objArr2, AbstractC6456k.m11118G(length2, i10));
            }
            if (key == null) {
                throw new NullPointerException("null key in entry: null=".concat(String.valueOf(value)));
            }
            if (value == null) {
                throw new NullPointerException(AbstractC5147m.m8443n("null value in entry: ", key.toString(), "=null"));
            }
            Object[] objArr3 = (Object[]) this.f106o;
            int i11 = this.f105n;
            int i12 = i11 + i11;
            objArr3[i12] = key;
            objArr3[i12 + 1] = value;
            this.f105n = i11 + 1;
        }
    }

    /* renamed from: a */
    public void m104a() {
        C8213r2 c8213r2;
        ImageView imageView = (ImageView) this.f106o;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC10464l0.m16776a(drawable);
        }
        if (drawable == null || (c8213r2 = (C8213r2) this.f107p) == null) {
            return;
        }
        C10479t.m16792d(drawable, c8213r2, imageView.getDrawableState());
    }

    /* renamed from: b */
    public AbstractC8321U mo105b() {
        return mo106c();
    }

    /* renamed from: c */
    public AbstractC8321U mo106c() {
        C8320T c8320t = (C8320T) this.f107p;
        if (c8320t != null) {
            throw c8320t.m13931a();
        }
        C8364s0 m13965j = C8364s0.m13965j(this.f105n, (Object[]) this.f106o, this);
        C8320T c8320t2 = (C8320T) this.f107p;
        if (c8320t2 == null) {
            return m13965j;
        }
        throw c8320t2.m13931a();
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public void mo107d(Object obj) {
        List list = (List) obj;
        C11008B0 c11008b0 = ((C11028L0) this.f107p).f46873h;
        Handler handler = c11008b0.f46799l;
        C11114t0 c11114t0 = (C11114t0) this.f106o;
        AbstractC5617G.m9285b0(handler, new RunnableC7125f0(c11008b0, c11114t0, new RunnableC11087k0(this, this.f105n, list, c11114t0, 1)));
    }

    /* renamed from: f */
    public void m108f(InterfaceC5627j interfaceC5627j) {
        Iterator it = ((CopyOnWriteArrayList) this.f107p).iterator();
        while (it.hasNext()) {
            C0046O c0046o = (C0046O) it.next();
            AbstractC5617G.m9285b0(c0046o.f102a, new RunnableC0045N(interfaceC5627j, 0, c0046o.f103b));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: g */
    public void m109g(C0293j c0293j) {
        ?? r02 = c0293j.f953a;
        int size = r02.size();
        int i8 = 0;
        while (true) {
            C0272C c0272c = (C0272C) this.f107p;
            if (i8 >= size) {
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) this.f106o;
                if (interfaceC1041r == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                long mo2085L = interfaceC1041r.mo2085L(0L);
                MotionEvent m688a = c0293j.m688a();
                if (m688a == null) {
                    throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
                }
                int action = m688a.getAction();
                m688a.offsetLocation(-C10333c.m16533f(mo2085L), -C10333c.m16534g(mo2085L));
                if (m688a.getActionMasked() == 0) {
                    this.f105n = ((Boolean) ((C0273D) c0272c.m593i()).mo350c(m688a)).booleanValue() ? 2 : 3;
                } else {
                    ((C0273D) c0272c.m593i()).mo350c(m688a);
                }
                m688a.offsetLocation(C10333c.m16533f(mo2085L), C10333c.m16534g(mo2085L));
                m688a.setAction(action);
                if (this.f105n == 2) {
                    int size2 = r02.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        ((C0305v) r02.get(i9)).m695a();
                    }
                    C0287d c0287d = c0293j.f954b;
                    if (c0287d == null) {
                        return;
                    }
                    c0287d.f934a = !c0272c.f893o;
                    return;
                }
                return;
            }
            if (((C0305v) r02.get(i8)).m706m()) {
                if (this.f105n == 2) {
                    InterfaceC1041r interfaceC1041r2 = (InterfaceC1041r) this.f106o;
                    if (interfaceC1041r2 == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    long mo2085L2 = interfaceC1041r2.mo2085L(0L);
                    MotionEvent m688a2 = c0293j.m688a();
                    if (m688a2 == null) {
                        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
                    }
                    int action2 = m688a2.getAction();
                    m688a2.setAction(3);
                    m688a2.offsetLocation(-C10333c.m16533f(mo2085L2), -C10333c.m16534g(mo2085L2));
                    ((C0273D) c0272c.m593i()).mo350c(m688a2);
                    m688a2.offsetLocation(C10333c.m16533f(mo2085L2), C10333c.m16534g(mo2085L2));
                    m688a2.setAction(action2);
                }
                this.f105n = 3;
                return;
            }
            i8++;
        }
    }

    /* renamed from: h */
    public void m110h(int i8, C4711s c4711s, int i9, Object obj, long j8) {
        m108f(new C0087p(this, 1, new C0034D(1, i8, c4711s, i9, obj, AbstractC5617G.m9307m0(j8), -9223372036854775807L)));
    }

    /* renamed from: i */
    public long m111i(C1740l c1740l) {
        long j8;
        C1747s c1747s;
        C1749u c1749u;
        long j9;
        boolean m3794d;
        int m3821c;
        while (true) {
            long mo1737H = c1740l.mo1737H();
            j8 = c1740l.f6223o;
            long j10 = j8 - 6;
            c1747s = (C1747s) this.f107p;
            c1749u = (C1749u) this.f106o;
            if (mo1737H >= j10) {
                j9 = 6;
                break;
            }
            long mo1737H2 = c1740l.mo1737H();
            byte[] bArr = new byte[2];
            c1740l.mo1735F(bArr, 0, 2, false);
            int i8 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i9 = this.f105n;
            if (i8 != i9) {
                c1740l.f6226r = 0;
                c1740l.m3819a((int) (mo1737H2 - c1740l.f6224p), false);
                j9 = 6;
                m3794d = false;
            } else {
                j9 = 6;
                C5642y c5642y = new C5642y(16);
                System.arraycopy(bArr, 0, c5642y.f22535a, 0, 2);
                byte[] bArr2 = c5642y.f22535a;
                int i10 = 0;
                for (int i11 = 2; i10 < 14 && (m3821c = c1740l.m3821c(bArr2, i11 + i10, 14 - i10)) != -1; i11 = 2) {
                    i10 += m3821c;
                }
                c5642y.m9407M(i10);
                c1740l.f6226r = 0;
                c1740l.m3819a((int) (mo1737H2 - c1740l.f6224p), false);
                m3794d = AbstractC1730b.m3794d(c5642y, c1749u, i9, c1747s);
            }
            if (m3794d) {
                break;
            }
            c1740l.m3819a(1, false);
        }
        if (c1740l.mo1737H() < j8 - j9) {
            return c1747s.f6238a;
        }
        c1740l.m3819a((int) (j8 - c1740l.mo1737H()), false);
        return c1749u.f6251j;
    }

    /* renamed from: j */
    public Object m112j(int i8) {
        SparseArray sparseArray;
        if (this.f105n == -1) {
            this.f105n = 0;
        }
        while (true) {
            int i9 = this.f105n;
            sparseArray = (SparseArray) this.f106o;
            if (i9 <= 0 || i8 >= sparseArray.keyAt(i9)) {
                break;
            }
            this.f105n--;
        }
        while (this.f105n < sparseArray.size() - 1 && i8 >= sparseArray.keyAt(this.f105n + 1)) {
            this.f105n++;
        }
        return sparseArray.valueAt(this.f105n);
    }

    /* renamed from: k */
    public C11254z m113k(int i8, String str, Map map, Uri uri) {
        C11240l c11240l = (C11240l) this.f107p;
        String str2 = c11240l.f47790o;
        int i9 = this.f105n;
        this.f105n = i9 + 1;
        C10375b c10375b = new C10375b(str2, i9, str);
        if (c11240l.f47801z != null) {
            AbstractC3489c.m6427G(c11240l.f47797v);
            try {
                c10375b.m16612G("Authorization", c11240l.f47801z.m11238a(c11240l.f47797v, uri, i8));
            } catch (C4670V e3) {
                C11240l.m18447b(c11240l, new C0052V(e3));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            c10375b.m16612G((String) entry.getKey(), (String) entry.getValue());
        }
        return new C11254z(uri, i8, new C11241m(c10375b), "");
    }

    /* renamed from: l */
    public boolean m114l() {
        int i8 = this.f105n;
        return i8 > 0 && ((int[]) this.f106o)[i8 - 1] >= 0;
    }

    /* renamed from: m */
    public boolean m115m() {
        ColorStateList colorStateList;
        return ((Shader) this.f106o) == null && (colorStateList = (ColorStateList) this.f107p) != null && colorStateList.isStateful();
    }

    /* renamed from: n */
    public void m116n(C0105y c0105y, int i8, int i9, C4711s c4711s, int i10, Object obj, long j8, long j9) {
        m108f(new C0042K(this, c0105y, new C0034D(i8, i9, c4711s, i10, obj, AbstractC5617G.m9307m0(j8), AbstractC5617G.m9307m0(j9)), 1));
    }

    @Override // p072I2.InterfaceC1738j
    /* renamed from: p */
    public C1737i mo118p(C1740l c1740l, long j8) {
        long j9;
        switch (this.f104m) {
            case 6:
                long j10 = c1740l.f6224p;
                long m111i = m111i(c1740l);
                long mo1737H = c1740l.mo1737H();
                c1740l.m3819a(Math.max(6, ((C1749u) this.f106o).f6244c), false);
                long m111i2 = m111i(c1740l);
                return (m111i > j8 || m111i2 <= j8) ? m111i2 <= j8 ? new C1737i(-2, m111i2, c1740l.mo1737H()) : new C1737i(-1, m111i, j10) : new C1737i(0, -9223372036854775807L, mo1737H);
            default:
                long j11 = c1740l.f6224p;
                int min = (int) Math.min(112800, c1740l.f6223o - j11);
                C5642y c5642y = (C5642y) this.f107p;
                c5642y.m9405K(min);
                c1740l.mo1735F(c5642y.f22535a, 0, min, false);
                int i8 = c5642y.f22537c;
                long j12 = -1;
                long j13 = -1;
                long j14 = -9223372036854775807L;
                while (true) {
                    if (c5642y.m9410a() >= 188) {
                        byte[] bArr = c5642y.f22535a;
                        int i9 = c5642y.f22536b;
                        while (true) {
                            if (i9 < i8) {
                                j9 = -9223372036854775807L;
                                if (bArr[i9] != 71) {
                                    i9++;
                                }
                            } else {
                                j9 = -9223372036854775807L;
                            }
                        }
                        int i10 = i9 + 188;
                        if (i10 <= i8) {
                            long m11169C = AbstractC6463r.m11169C(c5642y, i9, this.f105n);
                            if (m11169C != j9) {
                                long m9249b = ((C5615E) this.f106o).m9249b(m11169C);
                                if (m9249b > j8) {
                                    return j14 == j9 ? new C1737i(-1, m9249b, j11) : new C1737i(0, -9223372036854775807L, j11 + j13);
                                }
                                j14 = m9249b;
                                if (100000 + j14 > j8) {
                                    return new C1737i(0, -9223372036854775807L, j11 + i9);
                                }
                                j13 = i9;
                            }
                            c5642y.m9408N(i10);
                            j12 = i10;
                        }
                    } else {
                        j9 = -9223372036854775807L;
                    }
                }
                return j14 != j9 ? new C1737i(-2, j14, j11 + j12) : C1737i.f6211d;
        }
    }

    /* renamed from: q */
    public void m119q(C0105y c0105y, int i8) {
        m120r(c0105y, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* renamed from: r */
    public void m120r(C0105y c0105y, int i8, int i9, C4711s c4711s, int i10, Object obj, long j8, long j9) {
        m108f(new C0042K(this, c0105y, new C0034D(i8, i9, c4711s, i10, obj, AbstractC5617G.m9307m0(j8), AbstractC5617G.m9307m0(j9)), 0));
    }

    /* renamed from: s */
    public void m121s(C0105y c0105y, int i8, int i9, C4711s c4711s, int i10, Object obj, long j8, long j9, IOException iOException, boolean z8) {
        m108f(new C0043L(this, c0105y, new C0034D(i8, i9, c4711s, i10, obj, AbstractC5617G.m9307m0(j8), AbstractC5617G.m9307m0(j9)), iOException, z8));
    }

    /* renamed from: t */
    public void m122t(C0105y c0105y, int i8, IOException iOException, boolean z8) {
        m121s(c0105y, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z8);
    }

    /* renamed from: u */
    public void m123u(AttributeSet attributeSet, int i8) {
        int resourceId;
        ImageView imageView = (ImageView) this.f106o;
        Context context = imageView.getContext();
        int[] iArr = AbstractC7721a.f31572f;
        C10127h m16219C = C10127h.m16219C(context, attributeSet, iArr, i8);
        AbstractC10914J.m17773g(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) m16219C.f43375o, i8);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) m16219C.f43375o;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC6537b.m11485D(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC10464l0.m16776a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(m16219C.m16243v(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC10464l0.m16777b(typedArray.getInt(3, -1), null));
            }
            m16219C.m16223D();
        } catch (Throwable th) {
            m16219C.m16223D();
            throw th;
        }
    }

    /* renamed from: v */
    public void m124v(C0105y c0105y, int i8, int i9, C4711s c4711s, int i10, Object obj, long j8, long j9, int i11) {
        m108f(new C0041J(this, c0105y, new C0034D(i8, i9, c4711s, i10, obj, AbstractC5617G.m9307m0(j8), AbstractC5617G.m9307m0(j9)), i11));
    }

    /* renamed from: w */
    public void m125w() {
        if (this.f105n == 2) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            obtain.setSource(0);
            C0272C c0272c = (C0272C) this.f107p;
            c0272c.m593i().mo350c(obtain);
            obtain.recycle();
            this.f105n = 1;
            c0272c.f893o = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m126x(C0293j c0293j, EnumC0294k enumC0294k) {
        boolean z8;
        int i8;
        EnumC0294k enumC0294k2;
        ?? r02 = c0293j.f953a;
        C0272C c0272c = (C0272C) this.f107p;
        if (!c0272c.f893o) {
            int size = r02.size();
            for (int i9 = 0; i9 < size; i9++) {
                C0305v c0305v = (C0305v) r02.get(i9);
                if (!AbstractC0277H.m597b(c0305v) && !AbstractC0277H.m599d(c0305v)) {
                }
            }
            z8 = false;
            i8 = this.f105n;
            enumC0294k2 = EnumC0294k.f959o;
            if (i8 != 3) {
                if (enumC0294k == EnumC0294k.f957m && z8) {
                    m109g(c0293j);
                }
                if (enumC0294k == enumC0294k2 && !z8) {
                    m109g(c0293j);
                }
            }
            if (enumC0294k != enumC0294k2) {
                int size2 = r02.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    if (!AbstractC0277H.m599d((C0305v) r02.get(i10))) {
                        return;
                    }
                }
                this.f105n = 1;
                c0272c.f893o = false;
                return;
            }
            return;
        }
        z8 = true;
        i8 = this.f105n;
        enumC0294k2 = EnumC0294k.f959o;
        if (i8 != 3) {
        }
        if (enumC0294k != enumC0294k2) {
        }
    }

    @Override // p072I2.InterfaceC1738j
    /* renamed from: y */
    public void mo127y() {
        switch (this.f104m) {
            case 6:
                break;
            default:
                byte[] bArr = AbstractC5617G.f22446b;
                C5642y c5642y = (C5642y) this.f107p;
                c5642y.getClass();
                c5642y.m9406L(bArr.length, bArr);
                break;
        }
    }

    public /* synthetic */ C0047P(Object obj, Object obj2, int i8, int i9) {
        this.f104m = i9;
        this.f106o = obj;
        this.f107p = obj2;
        this.f105n = i8;
    }

    public C0047P(int i8, byte b8) {
        this.f104m = i8;
        switch (i8) {
            case 7:
                break;
            default:
                this.f106o = new int[16];
                this.f107p = new C5707d[16];
                break;
        }
    }

    public C0047P(int i8, C11241m c11241m, String str) {
        this.f104m = 18;
        this.f105n = i8;
        this.f106o = c11241m;
        this.f107p = str;
    }

    public C0047P(C0272C c0272c) {
        this.f104m = 2;
        this.f107p = c0272c;
        this.f105n = 1;
    }

    public C0047P(ImageView imageView) {
        this.f104m = 14;
        this.f105n = 0;
        this.f106o = imageView;
    }

    public C0047P(C0061c c0061c) {
        this.f104m = 1;
        this.f106o = new SparseArray();
        this.f107p = c0061c;
        this.f105n = -1;
    }

    public C0047P(C1749u c1749u, int i8) {
        this.f104m = 6;
        this.f106o = c1749u;
        this.f105n = i8;
        this.f107p = new C1747s();
    }

    public C0047P(int i8, C5615E c5615e) {
        this.f104m = 15;
        this.f105n = i8;
        this.f106o = c5615e;
        this.f107p = new C5642y();
    }

    public C0047P(InterfaceC5883g interfaceC5883g) {
        this.f104m = 12;
        C0320d c0320d = new C0320d(0, false);
        c0320d.f1023o = new C5429g(15);
        this.f107p = c0320d;
        this.f106o = interfaceC5883g;
        this.f105n = 1;
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
    }

    public C0047P(C5179E c5179e) {
        this.f104m = 10;
        this.f107p = c5179e;
        this.f106o = C7617c.f31421m;
        this.f105n = Integer.MAX_VALUE;
    }

    public C0047P(CopyOnWriteArrayList copyOnWriteArrayList, int i8, C0039H c0039h) {
        this.f104m = 0;
        this.f107p = copyOnWriteArrayList;
        this.f105n = i8;
        this.f106o = c0039h;
    }

    public C0047P(C11240l c11240l) {
        this.f104m = 17;
        this.f107p = c11240l;
    }

    public C0047P(InterfaceC1614j1 interfaceC1614j1) {
        this.f104m = 5;
        this.f106o = interfaceC1614j1;
    }

    public C0047P(C4711s c4711s, int i8, String str) {
        this.f104m = 9;
        this.f106o = c4711s;
        this.f105n = i8;
        this.f107p = str;
    }

    public C0047P(C11028L0 c11028l0, C11114t0 c11114t0, int i8) {
        this.f104m = 16;
        this.f107p = c11028l0;
        this.f106o = c11114t0;
        this.f105n = i8;
    }
}
