package p070I0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p004A3.C0137k;
import p009B0.C0307x;
import p028D1.RunnableC0550v;
import p029D2.C0562c;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.InterfaceC0906e;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1153v;
import p050F6.C1157z;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p121O0.AbstractC3222j;
import p121O0.C3213a;
import p121O0.C3216d;
import p121O0.C3219g;
import p121O0.C3220h;
import p121O0.C3221i;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p130P0.EnumC3490a;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p241b7.C6429a;
import p247c4.C6491A;
import p313j7.C8944b;
import p313j7.C8947e;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p384s.AbstractC10829i;
import p384s.AbstractC10830j;
import p384s.AbstractC10831k;
import p384s.C10818I;
import p384s.C10826f;
import p384s.C10836p;
import p384s.C10837q;
import p384s.C10838r;
import p384s.C10839s;
import p394t1.C10932b;
import p401u1.C11212g;

/* renamed from: I0.L */
/* loaded from: classes.dex */
public final class C1556L extends C10932b {

    /* renamed from: N */
    public static final C10837q f5457N;

    /* renamed from: A */
    public C10838r f5458A;

    /* renamed from: B */
    public final C10839s f5459B;

    /* renamed from: C */
    public final C10836p f5460C;

    /* renamed from: D */
    public final C10836p f5461D;

    /* renamed from: E */
    public final String f5462E;

    /* renamed from: F */
    public final String f5463F;

    /* renamed from: G */
    public final C6491A f5464G;

    /* renamed from: H */
    public final C10838r f5465H;

    /* renamed from: I */
    public C1593c1 f5466I;

    /* renamed from: J */
    public boolean f5467J;

    /* renamed from: K */
    public final RunnableC0550v f5468K;

    /* renamed from: L */
    public final ArrayList f5469L;

    /* renamed from: M */
    public final C1551J f5470M;

    /* renamed from: d */
    public final C1660z f5471d;

    /* renamed from: e */
    public int f5472e = Integer.MIN_VALUE;

    /* renamed from: f */
    public final C1551J f5473f = new C1551J(this, 0);

    /* renamed from: g */
    public final AccessibilityManager f5474g;

    /* renamed from: h */
    public long f5475h;

    /* renamed from: i */
    public final AccessibilityManagerAccessibilityStateChangeListenerC1524A f5476i;

    /* renamed from: j */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC1527B f5477j;

    /* renamed from: k */
    public List f5478k;

    /* renamed from: l */
    public final Handler f5479l;

    /* renamed from: m */
    public final C1539F f5480m;

    /* renamed from: n */
    public int f5481n;

    /* renamed from: o */
    public C11212g f5482o;

    /* renamed from: p */
    public boolean f5483p;

    /* renamed from: q */
    public final C10838r f5484q;

    /* renamed from: r */
    public final C10838r f5485r;

    /* renamed from: s */
    public final C10818I f5486s;

    /* renamed from: t */
    public final C10818I f5487t;

    /* renamed from: u */
    public int f5488u;

    /* renamed from: v */
    public Integer f5489v;

    /* renamed from: w */
    public final C10826f f5490w;

    /* renamed from: x */
    public final C8947e f5491x;

    /* renamed from: y */
    public boolean f5492y;

    /* renamed from: z */
    public C1545H f5493z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i8 = AbstractC10829i.f46052a;
        C10837q c10837q = new C10837q(32);
        int i9 = c10837q.f46075b;
        if (i9 < 0) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Index ", i9, " must be in 0..");
            m16470x.append(c10837q.f46075b);
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        int i10 = i9 + 32;
        c10837q.m17414b(i10);
        int[] iArr2 = c10837q.f46074a;
        int i11 = c10837q.f46075b;
        if (i9 != i11) {
            AbstractC1145n.m2265Y(i10, i9, i11, iArr2, iArr2);
        }
        AbstractC1145n.m2268b0(i9, 0, 12, iArr, iArr2);
        c10837q.f46075b += 32;
        f5457N = c10837q;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [I0.A] */
    /* JADX WARN: Type inference failed for: r2v5, types: [I0.B] */
    public C1556L(C1660z c1660z) {
        this.f5471d = c1660z;
        Object systemService = c1660z.getContext().getSystemService("accessibility");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f5474g = accessibilityManager;
        this.f5475h = 100L;
        this.f5476i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: I0.A
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z8) {
                C1556L c1556l = C1556L.this;
                c1556l.f5478k = z8 ? c1556l.f5474g.getEnabledAccessibilityServiceList(-1) : C1157z.f3959m;
            }
        };
        this.f5477j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: I0.B
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z8) {
                C1556L c1556l = C1556L.this;
                c1556l.f5478k = c1556l.f5474g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f5478k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f5479l = new Handler(Looper.getMainLooper());
        this.f5480m = new C1539F(this);
        this.f5481n = Integer.MIN_VALUE;
        this.f5484q = new C10838r();
        this.f5485r = new C10838r();
        this.f5486s = new C10818I(0);
        this.f5487t = new C10818I(0);
        this.f5488u = -1;
        this.f5490w = new C10826f(0);
        this.f5491x = AbstractC3488b.m6384a(1, 6, null);
        this.f5492y = true;
        C10838r c10838r = AbstractC10830j.f46053a;
        AbstractC5444k.m9026f(c10838r, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f5458A = c10838r;
        this.f5459B = new C10839s();
        this.f5460C = new C10836p();
        this.f5461D = new C10836p();
        this.f5462E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f5463F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f5464G = new C6491A(14);
        this.f5465H = new C10838r();
        C3228p m5629a = c1660z.getSemanticsOwner().m5629a();
        AbstractC5444k.m9026f(c10838r, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f5466I = new C1593c1(m5629a, c10838r);
        c1660z.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1530C(0, this));
        this.f5468K = new RunnableC0550v(3, this);
        this.f5469L = new ArrayList();
        this.f5470M = new C1551J(this, 1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r3v2, types: [V6.a, W6.l] */
    /* renamed from: A */
    public static final boolean m3292A(C3221i c3221i, float f8) {
        ?? r02 = c3221i.f11592a;
        if (f8 >= 0.0f || ((Number) r02.mo15a()).floatValue() <= 0.0f) {
            return f8 > 0.0f && ((Number) r02.mo15a()).floatValue() < ((Number) c3221i.f11593b.mo15a()).floatValue();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r4v1, types: [V6.a, W6.l] */
    /* renamed from: B */
    public static final boolean m3293B(C3221i c3221i) {
        ?? r02 = c3221i.f11592a;
        float floatValue = ((Number) r02.mo15a()).floatValue();
        boolean z8 = c3221i.f11594c;
        if (floatValue <= 0.0f || z8) {
            return ((Number) r02.mo15a()).floatValue() < ((Number) c3221i.f11593b.mo15a()).floatValue() && z8;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r2v0, types: [V6.a, W6.l] */
    /* renamed from: C */
    public static final boolean m3294C(C3221i c3221i) {
        ?? r02 = c3221i.f11592a;
        float floatValue = ((Number) r02.mo15a()).floatValue();
        float floatValue2 = ((Number) c3221i.f11593b.mo15a()).floatValue();
        boolean z8 = c3221i.f11594c;
        if (floatValue >= floatValue2 || z8) {
            return ((Number) r02.mo15a()).floatValue() > 0.0f && z8;
        }
        return true;
    }

    /* renamed from: H */
    public static /* synthetic */ void m3295H(C1556L c1556l, int i8, int i9, Integer num, int i10) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        c1556l.m3302G(i8, i9, num, null);
    }

    /* renamed from: P */
    public static CharSequence m3296P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i8 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i8 = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i8);
                AbstractC5444k.m9026f(subSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return subSequence;
            }
        }
        return charSequence;
    }

    /* renamed from: u */
    public static boolean m3297u(C3228p c3228p) {
        Object obj = c3228p.f11631d.f11622m.get(C3231s.f11650B);
        if (obj == null) {
            obj = null;
        }
        EnumC3490a enumC3490a = (EnumC3490a) obj;
        C3235w c3235w = C3231s.f11674s;
        LinkedHashMap linkedHashMap = c3228p.f11631d.f11622m;
        Object obj2 = linkedHashMap.get(c3235w);
        if (obj2 == null) {
            obj2 = null;
        }
        C3220h c3220h = (C3220h) obj2;
        boolean z8 = enumC3490a != null;
        Object obj3 = linkedHashMap.get(C3231s.f11649A);
        if (((Boolean) (obj3 != null ? obj3 : null)) == null || (c3220h != null && c3220h.f11591a == 4)) {
            return z8;
        }
        return true;
    }

    /* renamed from: w */
    public static String m3298w(C3228p c3228p) {
        C3625f c3625f;
        if (c3228p != null) {
            C3235w c3235w = C3231s.f11656a;
            C3223k c3223k = c3228p.f11631d;
            LinkedHashMap linkedHashMap = c3223k.f11622m;
            if (linkedHashMap.containsKey(c3235w)) {
                return AbstractC3488b.m6361B((List) c3223k.m5609a(c3235w), ",", null, 62);
            }
            C3235w c3235w2 = C3231s.f11679x;
            if (linkedHashMap.containsKey(c3235w2)) {
                Object obj = linkedHashMap.get(c3235w2);
                if (obj == null) {
                    obj = null;
                }
                C3625f c3625f2 = (C3625f) obj;
                if (c3625f2 != null) {
                    return c3625f2.f13147m;
                }
            } else {
                Object obj2 = linkedHashMap.get(C3231s.f11676u);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (c3625f = (C3625f) AbstractC1147p.m2301M0(list)) != null) {
                    return c3625f.f13147m;
                }
            }
        }
        return null;
    }

    /* renamed from: D */
    public final int m3299D(int i8) {
        if (i8 == this.f5471d.getSemanticsOwner().m5629a().f11634g) {
            return -1;
        }
        return i8;
    }

    /* renamed from: E */
    public final void m3300E(C3228p c3228p, C1593c1 c1593c1) {
        int[] iArr = AbstractC10831k.f46054a;
        C10839s c10839s = new C10839s();
        List m5614h = C3228p.m5614h(c3228p, 4);
        int size = m5614h.size();
        int i8 = 0;
        while (true) {
            C1351G c1351g = c3228p.f11630c;
            if (i8 >= size) {
                C10839s c10839s2 = c1593c1.f5621b;
                int[] iArr2 = c10839s2.f46083b;
                long[] jArr = c10839s2.f46082a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j8 = jArr[i9];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((255 & j8) < 128 && !c10839s.m17430c(iArr2[(i9 << 3) + i11])) {
                                    m3325z(c1351g);
                                    return;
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
                List m5614h2 = C3228p.m5614h(c3228p, 4);
                int size2 = m5614h2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    C3228p c3228p2 = (C3228p) m5614h2.get(i12);
                    if (m3321t().m17420b(c3228p2.f11634g)) {
                        Object m17424f = this.f5465H.m17424f(c3228p2.f11634g);
                        AbstractC5444k.m9025e(m17424f);
                        m3300E(c3228p2, (C1593c1) m17424f);
                    }
                }
                return;
            }
            C3228p c3228p3 = (C3228p) m5614h.get(i8);
            if (m3321t().m17420b(c3228p3.f11634g)) {
                C10839s c10839s3 = c1593c1.f5621b;
                int i13 = c3228p3.f11634g;
                if (!c10839s3.m17430c(i13)) {
                    m3325z(c1351g);
                    return;
                }
                c10839s.m17428a(i13);
            }
            i8++;
        }
    }

    /* renamed from: F */
    public final boolean m3301F(AccessibilityEvent accessibilityEvent) {
        if (!m3323x()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f5483p = true;
        }
        try {
            return ((Boolean) this.f5473f.mo350c(accessibilityEvent)).booleanValue();
        } finally {
            this.f5483p = false;
        }
    }

    /* renamed from: G */
    public final boolean m3302G(int i8, int i9, Integer num, List list) {
        if (i8 == Integer.MIN_VALUE || !m3323x()) {
            return false;
        }
        AccessibilityEvent m3316o = m3316o(i8, i9);
        if (num != null) {
            m3316o.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            m3316o.setContentDescription(AbstractC3488b.m6361B(list, ",", null, 62));
        }
        Trace.beginSection("sendEvent");
        try {
            return m3301F(m3316o);
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: I */
    public final void m3303I(int i8, int i9, String str) {
        AccessibilityEvent m3316o = m3316o(m3299D(i8), 32);
        m3316o.setContentChangeTypes(i9);
        if (str != null) {
            m3316o.getText().add(str);
        }
        m3301F(m3316o);
    }

    /* renamed from: J */
    public final void m3304J(int i8) {
        C1545H c1545h = this.f5493z;
        if (c1545h != null) {
            if (i8 != c1545h.m3282d().f11634g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c1545h.m3284f() <= 1000) {
                AccessibilityEvent m3316o = m3316o(m3299D(c1545h.m3282d().f11634g), 131072);
                m3316o.setFromIndex(c1545h.m3280b());
                m3316o.setToIndex(c1545h.m3283e());
                m3316o.setAction(c1545h.m3279a());
                m3316o.setMovementGranularity(c1545h.m3281c());
                m3316o.getText().add(m3298w(c1545h.m3282d()));
                m3301F(m3316o);
            }
        }
        this.f5493z = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x050b, code lost:
    
        if (r2 != null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0510, code lost:
    
        if (r2 == null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0515, code lost:
    
        if (r1 != false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0494, code lost:
    
        if (r2.containsAll(r3) != false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0497, code lost:
    
        r21 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3305K(C10838r c10838r) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i8;
        int i9;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i10;
        int i11;
        C3223k c3223k;
        int i12;
        boolean z8;
        C3235w c3235w;
        C3235w c3235w2;
        C1593c1 c1593c1;
        ArrayList arrayList3;
        int[] iArr3;
        C3228p c3228p;
        int i13;
        C3228p c3228p2;
        long[] jArr3;
        int i14;
        int i15;
        int i16;
        int i17;
        AccessibilityEvent m3317p;
        int i18;
        String str;
        int i19;
        boolean z9;
        C10838r c10838r2 = c10838r;
        ArrayList arrayList4 = this.f5469L;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr4 = c10838r2.f46077b;
        long[] jArr4 = c10838r2.f46076a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i20 = 0;
        while (true) {
            long j8 = jArr4[i20];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i21 = 8;
                int i22 = 8 - ((~(i20 - length)) >>> 31);
                long j9 = j8;
                int i23 = 0;
                while (i23 < i22) {
                    if ((j9 & 255) < 128) {
                        int i24 = iArr4[(i20 << 3) + i23];
                        C1593c1 c1593c12 = (C1593c1) this.f5465H.m17424f(i24);
                        if (c1593c12 != null) {
                            C1596d1 c1596d1 = (C1596d1) c10838r2.m17424f(i24);
                            C3228p c3228p3 = c1596d1 != null ? c1596d1.f5629a : null;
                            if (c3228p3 == null) {
                                AbstractC5779a.m9578V("no value for specified key");
                                throw null;
                            }
                            C3223k c3223k2 = c3228p3.f11631d;
                            Iterator it = c3223k2.iterator();
                            boolean z10 = false;
                            while (true) {
                                boolean hasNext = it.hasNext();
                                c3223k = c1593c12.f5620a;
                                if (!hasNext) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                int i25 = i23;
                                C3235w c3235w3 = C3231s.f11670o;
                                if (AbstractC5444k.m9023c(key, c3235w3)) {
                                    i12 = i22;
                                } else {
                                    i12 = i22;
                                    if (!AbstractC5444k.m9023c(entry.getKey(), C3231s.f11671p)) {
                                        z8 = false;
                                        LinkedHashMap linkedHashMap = c3223k.f11622m;
                                        if (!z8) {
                                            Object value = entry.getValue();
                                            Object obj = linkedHashMap.get((C3235w) entry.getKey());
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            if (AbstractC5444k.m9023c(value, obj)) {
                                                c1593c1 = c1593c12;
                                                c3228p = c3228p3;
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr4;
                                                i14 = i12;
                                                i15 = i24;
                                                i18 = length;
                                                i22 = i14;
                                                i24 = i15;
                                                c3228p3 = c3228p;
                                                i23 = i25;
                                                length = i18;
                                                c1593c12 = c1593c1;
                                                arrayList5 = arrayList3;
                                                iArr4 = iArr3;
                                                jArr4 = jArr3;
                                            }
                                        }
                                        c3235w = (C3235w) entry.getKey();
                                        c3235w2 = C3231s.f11659d;
                                        if (!AbstractC5444k.m9023c(c3235w, c3235w2)) {
                                            Object value2 = entry.getValue();
                                            AbstractC5444k.m9026f(value2, "null cannot be cast to non-null type kotlin.String");
                                            String str2 = (String) value2;
                                            if (linkedHashMap.containsKey(c3235w2)) {
                                                m3303I(i24, 8, str2);
                                            }
                                        } else if (AbstractC5444k.m9023c(c3235w, C3231s.f11657b) ? true : AbstractC5444k.m9023c(c3235w, C3231s.f11650B)) {
                                            m3295H(this, m3299D(i24), 2048, 64, 8);
                                            m3295H(this, m3299D(i24), 2048, 0, 8);
                                        } else {
                                            c1593c1 = c1593c12;
                                            if (AbstractC5444k.m9023c(c3235w, C3231s.f11658c)) {
                                                m3295H(this, m3299D(i24), 2048, 64, 8);
                                                m3295H(this, m3299D(i24), 2048, 0, 8);
                                                c3228p = c3228p3;
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr4;
                                                i14 = i12;
                                                i15 = i24;
                                                i18 = length;
                                                i22 = i14;
                                                i24 = i15;
                                                c3228p3 = c3228p;
                                                i23 = i25;
                                                length = i18;
                                                c1593c12 = c1593c1;
                                                arrayList5 = arrayList3;
                                                iArr4 = iArr3;
                                                jArr4 = jArr3;
                                            } else {
                                                C3235w c3235w4 = C3231s.f11649A;
                                                boolean m9023c = AbstractC5444k.m9023c(c3235w, c3235w4);
                                                C1351G c1351g = c3228p3.f11630c;
                                                arrayList3 = arrayList5;
                                                LinkedHashMap linkedHashMap2 = c3223k2.f11622m;
                                                iArr3 = iArr4;
                                                if (m9023c) {
                                                    Object obj2 = linkedHashMap2.get(C3231s.f11674s);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    C3220h c3220h = (C3220h) obj2;
                                                    if (c3220h != null && c3220h.f11591a == 4) {
                                                        Object obj3 = linkedHashMap2.get(c3235w4);
                                                        if (obj3 == null) {
                                                            obj3 = null;
                                                        }
                                                        if (AbstractC5444k.m9023c(obj3, Boolean.TRUE)) {
                                                            AccessibilityEvent m3316o = m3316o(m3299D(i24), 4);
                                                            C3228p c3228p4 = new C3228p(c3228p3.f11628a, true, c1351g, c3223k2);
                                                            Object obj4 = c3228p4.m5622i().f11622m.get(C3231s.f11656a);
                                                            if (obj4 == null) {
                                                                obj4 = null;
                                                            }
                                                            List list = (List) obj4;
                                                            String m6361B = list != null ? AbstractC3488b.m6361B(list, ",", null, 62) : null;
                                                            Object obj5 = c3228p4.m5622i().f11622m.get(C3231s.f11676u);
                                                            if (obj5 == null) {
                                                                obj5 = null;
                                                            }
                                                            List list2 = (List) obj5;
                                                            String m6361B2 = list2 != null ? AbstractC3488b.m6361B(list2, ",", null, 62) : null;
                                                            if (m6361B != null) {
                                                                m3316o.setContentDescription(m6361B);
                                                            }
                                                            if (m6361B2 != null) {
                                                                m3316o.getText().add(m6361B2);
                                                            }
                                                            m3301F(m3316o);
                                                        } else {
                                                            m3295H(this, m3299D(i24), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        m3295H(this, m3299D(i24), 2048, 64, 8);
                                                        m3295H(this, m3299D(i24), 2048, 0, 8);
                                                    }
                                                } else if (AbstractC5444k.m9023c(c3235w, C3231s.f11656a)) {
                                                    int m3299D = m3299D(i24);
                                                    Object value3 = entry.getValue();
                                                    AbstractC5444k.m9026f(value3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                    m3302G(m3299D, 2048, 4, (List) value3);
                                                } else {
                                                    C3235w c3235w5 = C3231s.f11679x;
                                                    String str3 = "";
                                                    if (AbstractC5444k.m9023c(c3235w, c3235w5)) {
                                                        if (linkedHashMap2.containsKey(AbstractC3222j.f11604i)) {
                                                            Object obj6 = linkedHashMap.get(c3235w5);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            C3625f c3625f = (C3625f) obj6;
                                                            if (c3625f == null) {
                                                                c3625f = "";
                                                            }
                                                            Object obj7 = linkedHashMap2.get(c3235w5);
                                                            if (obj7 == null) {
                                                                obj7 = null;
                                                            }
                                                            CharSequence charSequence = (C3625f) obj7;
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            c3228p2 = c3228p3;
                                                            CharSequence m3296P = m3296P(charSequence);
                                                            int length2 = c3625f.length();
                                                            int length3 = charSequence.length();
                                                            int i26 = length2 > length3 ? length3 : length2;
                                                            int i27 = 0;
                                                            while (true) {
                                                                i16 = length3;
                                                                if (i27 >= i26) {
                                                                    jArr3 = jArr4;
                                                                    break;
                                                                }
                                                                jArr3 = jArr4;
                                                                if (c3625f.charAt(i27) != charSequence.charAt(i27)) {
                                                                    break;
                                                                }
                                                                i27++;
                                                                length3 = i16;
                                                                jArr4 = jArr3;
                                                            }
                                                            int i28 = 0;
                                                            while (true) {
                                                                if (i28 >= i26 - i27) {
                                                                    i17 = i28;
                                                                    break;
                                                                }
                                                                i17 = i28;
                                                                if (c3625f.charAt((length2 - 1) - i28) != charSequence.charAt((i16 - 1) - i17)) {
                                                                    break;
                                                                } else {
                                                                    i28 = i17 + 1;
                                                                }
                                                            }
                                                            int i29 = (length2 - i17) - i27;
                                                            int i30 = (i16 - i17) - i27;
                                                            C3235w c3235w6 = C3231s.f11651C;
                                                            boolean containsKey = linkedHashMap.containsKey(c3235w6);
                                                            boolean containsKey2 = linkedHashMap2.containsKey(c3235w6);
                                                            boolean containsKey3 = linkedHashMap.containsKey(C3231s.f11679x);
                                                            boolean z11 = containsKey3 && !containsKey && containsKey2;
                                                            boolean z12 = containsKey3 && containsKey && !containsKey2;
                                                            if (z11 || z12) {
                                                                i13 = i24;
                                                                i14 = i12;
                                                                m3317p = m3317p(m3299D(i24), 0, 0, Integer.valueOf(i16), m3296P);
                                                            } else {
                                                                m3317p = m3316o(m3299D(i24), 16);
                                                                m3317p.setFromIndex(i27);
                                                                m3317p.setRemovedCount(i29);
                                                                m3317p.setAddedCount(i30);
                                                                m3317p.setBeforeText(c3625f);
                                                                m3317p.getText().add(m3296P);
                                                                i13 = i24;
                                                                i14 = i12;
                                                            }
                                                            m3317p.setClassName("android.widget.EditText");
                                                            m3301F(m3317p);
                                                            if (z11 || z12) {
                                                                long j10 = ((C3616L) c3223k2.m5609a(C3231s.f11680y)).f13121a;
                                                                m3317p.setFromIndex((int) (j10 >> 32));
                                                                m3317p.setToIndex((int) (j10 & 4294967295L));
                                                                m3301F(m3317p);
                                                            }
                                                        } else {
                                                            i13 = i24;
                                                            c3228p2 = c3228p3;
                                                            jArr3 = jArr4;
                                                            i14 = i12;
                                                            m3295H(this, m3299D(i13), 2048, 2, 8);
                                                        }
                                                        i15 = i13;
                                                        c3228p = c3228p2;
                                                        i18 = length;
                                                        i22 = i14;
                                                        i24 = i15;
                                                        c3228p3 = c3228p;
                                                        i23 = i25;
                                                        length = i18;
                                                        c1593c12 = c1593c1;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr4 = jArr3;
                                                    } else {
                                                        c3228p = c3228p3;
                                                        jArr3 = jArr4;
                                                        i14 = i12;
                                                        i15 = i24;
                                                        C3235w c3235w7 = C3231s.f11680y;
                                                        boolean m9023c2 = AbstractC5444k.m9023c(c3235w, c3235w7);
                                                        i18 = length;
                                                        int i31 = c3228p.f11634g;
                                                        if (m9023c2) {
                                                            Object obj8 = linkedHashMap2.get(c3235w5);
                                                            if (obj8 == null) {
                                                                obj8 = null;
                                                            }
                                                            C3625f c3625f2 = (C3625f) obj8;
                                                            if (c3625f2 != null && (str = c3625f2.f13147m) != null) {
                                                                str3 = str;
                                                            }
                                                            C3616L c3616l = (C3616L) c3223k2.m5609a(c3235w7);
                                                            int m3299D2 = m3299D(i15);
                                                            long j11 = c3616l.f13121a;
                                                            m3301F(m3317p(m3299D2, Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) (j11 & 4294967295L)), Integer.valueOf(str3.length()), m3296P(str3)));
                                                            m3304J(i31);
                                                        } else if (AbstractC5444k.m9023c(c3235w, c3235w3) ? true : AbstractC5444k.m9023c(c3235w, C3231s.f11671p)) {
                                                            m3325z(c1351g);
                                                            C1590b1 m3487r = AbstractC1577W.m3487r(i15, arrayList4);
                                                            AbstractC5444k.m9025e(m3487r);
                                                            Object obj9 = linkedHashMap2.get(c3235w3);
                                                            if (obj9 == null) {
                                                                obj9 = null;
                                                            }
                                                            m3487r.m3525b((C3221i) obj9);
                                                            Object obj10 = linkedHashMap2.get(C3231s.f11671p);
                                                            if (obj10 == null) {
                                                                obj10 = null;
                                                            }
                                                            m3487r.m3526c((C3221i) obj10);
                                                            if (m3487r.mo2886z()) {
                                                                this.f5471d.getSnapshotObserver().m3095a(m3487r, this.f5470M, new C0137k(m3487r, 5, this));
                                                            }
                                                        } else if (AbstractC5444k.m9023c(c3235w, C3231s.f11666k)) {
                                                            Object value4 = entry.getValue();
                                                            AbstractC5444k.m9026f(value4, "null cannot be cast to non-null type kotlin.Boolean");
                                                            if (((Boolean) value4).booleanValue()) {
                                                                i19 = 8;
                                                                m3301F(m3316o(m3299D(i31), 8));
                                                            } else {
                                                                i19 = 8;
                                                            }
                                                            m3295H(this, m3299D(i31), 2048, 0, i19);
                                                        } else {
                                                            C3235w c3235w8 = AbstractC3222j.f11617v;
                                                            if (AbstractC5444k.m9023c(c3235w, c3235w8)) {
                                                                List list3 = (List) c3223k2.m5609a(c3235w8);
                                                                Object obj11 = linkedHashMap.get(c3235w8);
                                                                if (obj11 == null) {
                                                                    obj11 = null;
                                                                }
                                                                List list4 = (List) obj11;
                                                                if (list4 != null) {
                                                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                    int size = list3.size();
                                                                    for (int i32 = 0; i32 < size; i32++) {
                                                                        linkedHashSet.add(((C3216d) list3.get(i32)).f11585a);
                                                                    }
                                                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                    int size2 = list4.size();
                                                                    for (int i33 = 0; i33 < size2; i33++) {
                                                                        linkedHashSet2.add(((C3216d) list4.get(i33)).f11585a);
                                                                    }
                                                                    if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                    }
                                                                    z10 = true;
                                                                } else if (!list3.isEmpty()) {
                                                                    i22 = i14;
                                                                    i24 = i15;
                                                                    c3228p3 = c3228p;
                                                                    i23 = i25;
                                                                    length = i18;
                                                                    c1593c12 = c1593c1;
                                                                    arrayList5 = arrayList3;
                                                                    iArr4 = iArr3;
                                                                    jArr4 = jArr3;
                                                                    z10 = true;
                                                                }
                                                            } else {
                                                                if (entry.getValue() instanceof C3213a) {
                                                                    Object value5 = entry.getValue();
                                                                    AbstractC5444k.m9026f(value5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                    C3213a c3213a = (C3213a) value5;
                                                                    Object obj12 = linkedHashMap.get((C3235w) entry.getKey());
                                                                    if (obj12 == null) {
                                                                        obj12 = null;
                                                                    }
                                                                    if (c3213a != obj12) {
                                                                        if (obj12 instanceof C3213a) {
                                                                            C3213a c3213a2 = (C3213a) obj12;
                                                                            if (AbstractC5444k.m9023c(c3213a.f11578a, c3213a2.f11578a)) {
                                                                                InterfaceC0906e interfaceC0906e = c3213a2.f11579b;
                                                                                InterfaceC0906e interfaceC0906e2 = c3213a.f11579b;
                                                                                if (interfaceC0906e2 == null) {
                                                                                }
                                                                                if (interfaceC0906e2 != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                        z9 = false;
                                                                    }
                                                                    z9 = true;
                                                                }
                                                                z10 = true;
                                                            }
                                                        }
                                                        i22 = i14;
                                                        i24 = i15;
                                                        c3228p3 = c3228p;
                                                        i23 = i25;
                                                        length = i18;
                                                        c1593c12 = c1593c1;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr4 = jArr3;
                                                    }
                                                }
                                                c3228p = c3228p3;
                                                jArr3 = jArr4;
                                                i14 = i12;
                                                i15 = i24;
                                                i18 = length;
                                                i22 = i14;
                                                i24 = i15;
                                                c3228p3 = c3228p;
                                                i23 = i25;
                                                length = i18;
                                                c1593c12 = c1593c1;
                                                arrayList5 = arrayList3;
                                                iArr4 = iArr3;
                                                jArr4 = jArr3;
                                            }
                                        }
                                        c1593c1 = c1593c12;
                                        c3228p = c3228p3;
                                        arrayList3 = arrayList5;
                                        iArr3 = iArr4;
                                        jArr3 = jArr4;
                                        i14 = i12;
                                        i15 = i24;
                                        i18 = length;
                                        i22 = i14;
                                        i24 = i15;
                                        c3228p3 = c3228p;
                                        i23 = i25;
                                        length = i18;
                                        c1593c12 = c1593c1;
                                        arrayList5 = arrayList3;
                                        iArr4 = iArr3;
                                        jArr4 = jArr3;
                                    }
                                }
                                C1590b1 m3487r2 = AbstractC1577W.m3487r(i24, arrayList5);
                                if (m3487r2 != null) {
                                    z8 = false;
                                } else {
                                    m3487r2 = new C1590b1(i24, arrayList4);
                                    z8 = true;
                                }
                                arrayList4.add(m3487r2);
                                LinkedHashMap linkedHashMap3 = c3223k.f11622m;
                                if (!z8) {
                                }
                                c3235w = (C3235w) entry.getKey();
                                c3235w2 = C3231s.f11659d;
                                if (!AbstractC5444k.m9023c(c3235w, c3235w2)) {
                                }
                                c1593c1 = c1593c12;
                                c3228p = c3228p3;
                                arrayList3 = arrayList5;
                                iArr3 = iArr4;
                                jArr3 = jArr4;
                                i14 = i12;
                                i15 = i24;
                                i18 = length;
                                i22 = i14;
                                i24 = i15;
                                c3228p3 = c3228p;
                                i23 = i25;
                                length = i18;
                                c1593c12 = c1593c1;
                                arrayList5 = arrayList3;
                                iArr4 = iArr3;
                                jArr4 = jArr3;
                            }
                            i9 = i23;
                            C3228p c3228p5 = c3228p3;
                            arrayList2 = arrayList5;
                            iArr2 = iArr4;
                            jArr2 = jArr4;
                            i10 = length;
                            int i34 = i24;
                            i11 = i22;
                            if (!z10) {
                                Iterator it2 = c3223k.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (!c3228p5.m5622i().f11622m.containsKey((C3235w) ((Map.Entry) it2.next()).getKey())) {
                                            z10 = true;
                                            break;
                                        }
                                    } else {
                                        z10 = false;
                                        break;
                                    }
                                }
                            }
                            if (z10) {
                                i21 = 8;
                                m3295H(this, m3299D(i34), 2048, 0, 8);
                            } else {
                                i21 = 8;
                            }
                            j9 >>= i21;
                            i23 = i9 + 1;
                            c10838r2 = c10838r;
                            i22 = i11;
                            length = i10;
                            arrayList5 = arrayList2;
                            iArr4 = iArr2;
                            jArr4 = jArr2;
                        }
                    }
                    i9 = i23;
                    arrayList2 = arrayList5;
                    iArr2 = iArr4;
                    jArr2 = jArr4;
                    i10 = length;
                    i11 = i22;
                    j9 >>= i21;
                    i23 = i9 + 1;
                    c10838r2 = c10838r;
                    i22 = i11;
                    length = i10;
                    arrayList5 = arrayList2;
                    iArr4 = iArr2;
                    jArr4 = jArr2;
                }
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr4;
                int i35 = length;
                if (i22 != i21) {
                    return;
                } else {
                    i8 = i35;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr4;
                i8 = length;
            }
            if (i20 == i8) {
                return;
            }
            i20++;
            c10838r2 = c10838r;
            length = i8;
            arrayList5 = arrayList;
            iArr4 = iArr;
            jArr4 = jArr;
        }
    }

    /* renamed from: L */
    public final void m3306L(C1351G c1351g, C10839s c10839s) {
        C3223k m2875o;
        if (c1351g.m2845E() && !this.f5471d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c1351g)) {
            C1351G c1351g2 = null;
            if (!c1351g.f4651J.m2986f(8)) {
                c1351g = c1351g.m2879s();
                while (true) {
                    if (c1351g == null) {
                        c1351g = null;
                        break;
                    } else if (c1351g.f4651J.m2986f(8)) {
                        break;
                    } else {
                        c1351g = c1351g.m2879s();
                    }
                }
            }
            if (c1351g == null || (m2875o = c1351g.m2875o()) == null) {
                return;
            }
            if (!m2875o.f11623n) {
                C1351G m2879s = c1351g.m2879s();
                while (true) {
                    if (m2879s != null) {
                        C3223k m2875o2 = m2879s.m2875o();
                        if (m2875o2 != null && m2875o2.f11623n) {
                            c1351g2 = m2879s;
                            break;
                        }
                        m2879s = m2879s.m2879s();
                    } else {
                        break;
                    }
                }
                if (c1351g2 != null) {
                    c1351g = c1351g2;
                }
            }
            int i8 = c1351g.f4665n;
            if (c10839s.m17428a(i8)) {
                m3295H(this, m3299D(i8), 2048, 1, 8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r0v18, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r0v8, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r2v1, types: [V6.a, W6.l] */
    /* renamed from: M */
    public final void m3307M(C1351G c1351g) {
        if (c1351g.m2845E() && !this.f5471d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c1351g)) {
            int i8 = c1351g.f4665n;
            C3221i c3221i = (C3221i) this.f5484q.m17424f(i8);
            C3221i c3221i2 = (C3221i) this.f5485r.m17424f(i8);
            if (c3221i == null && c3221i2 == null) {
                return;
            }
            AccessibilityEvent m3316o = m3316o(i8, 4096);
            if (c3221i != null) {
                m3316o.setScrollX((int) ((Number) c3221i.f11592a.mo15a()).floatValue());
                m3316o.setMaxScrollX((int) ((Number) c3221i.f11593b.mo15a()).floatValue());
            }
            if (c3221i2 != null) {
                m3316o.setScrollY((int) ((Number) c3221i2.f11592a.mo15a()).floatValue());
                m3316o.setMaxScrollY((int) ((Number) c3221i2.f11593b.mo15a()).floatValue());
            }
            m3301F(m3316o);
        }
    }

    /* renamed from: N */
    public final boolean m3308N(C3228p c3228p, int i8, int i9, boolean z8) {
        String m3298w;
        C3223k c3223k = c3228p.f11631d;
        C3235w c3235w = AbstractC3222j.f11603h;
        if (c3223k.f11622m.containsKey(c3235w) && AbstractC1577W.m3483i(c3228p)) {
            InterfaceC5045f interfaceC5045f = (InterfaceC5045f) ((C3213a) c3228p.f11631d.m5609a(c3235w)).f11579b;
            if (interfaceC5045f != null) {
                return ((Boolean) interfaceC5045f.mo360e(Integer.valueOf(i8), Integer.valueOf(i9), Boolean.valueOf(z8))).booleanValue();
            }
        } else if ((i8 != i9 || i9 != this.f5488u) && (m3298w = m3298w(c3228p)) != null) {
            if (i8 < 0 || i8 != i9 || i9 > m3298w.length()) {
                i8 = -1;
            }
            this.f5488u = i8;
            boolean z9 = m3298w.length() > 0;
            int i10 = c3228p.f11634g;
            m3301F(m3317p(m3299D(i10), z9 ? Integer.valueOf(this.f5488u) : null, z9 ? Integer.valueOf(this.f5488u) : null, z9 ? Integer.valueOf(m3298w.length()) : null, m3298w));
            m3304J(i10);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d2 A[LOOP:1: B:8:0x002f->B:26:0x00d2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7 A[EDGE_INSN: B:27:0x00d7->B:28:0x00d7 BREAK  A[LOOP:1: B:8:0x002f->B:26:0x00d2], SYNTHETIC] */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m3309O(ArrayList arrayList, boolean z8) {
        char c6;
        int i8 = 1;
        C10838r c10838r = AbstractC10830j.f46053a;
        C10838r c10838r2 = new C10838r();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            m3318q((C3228p) arrayList.get(i9), arrayList2, c10838r2);
        }
        ArrayList arrayList3 = new ArrayList();
        int m2344g0 = AbstractC1148q.m2344g0(arrayList2);
        if (m2344g0 >= 0) {
            int i10 = 0;
            while (true) {
                C3228p c3228p = (C3228p) arrayList2.get(i10);
                if (i10 != 0) {
                    C10334d m5620f = c3228p.m5620f();
                    C10334d m5620f2 = c3228p.m5620f();
                    float f8 = m5620f.f44136b;
                    float f9 = m5620f2.f44138d;
                    boolean z9 = f8 >= f9;
                    int m2344g02 = AbstractC1148q.m2344g0(arrayList3);
                    if (m2344g02 >= 0) {
                        int i11 = 0;
                        while (true) {
                            C10334d c10334d = (C10334d) ((C0911j) arrayList3.get(i11)).f3268m;
                            float f10 = c10334d.f44136b;
                            c6 = 0;
                            float f11 = c10334d.f44138d;
                            boolean z10 = f10 >= f11;
                            if (!z9 && !z10 && Math.max(f8, f10) < Math.min(f9, f11)) {
                                arrayList3.set(i11, new C0911j(new C10334d(Math.max(c10334d.f44135a, 0.0f), Math.max(c10334d.f44136b, f8), Math.min(c10334d.f44137c, Float.POSITIVE_INFINITY), Math.min(f11, f9)), ((C0911j) arrayList3.get(i11)).f3269n));
                                ((List) ((C0911j) arrayList3.get(i11)).f3269n).add(c3228p);
                                break;
                            }
                            if (i11 == m2344g02) {
                                break;
                            }
                            i11++;
                        }
                        if (i10 != m2344g0) {
                            break;
                        }
                        i10++;
                    }
                }
                c6 = 0;
                C10334d m5620f3 = c3228p.m5620f();
                C3228p[] c3228pArr = new C3228p[1];
                c3228pArr[c6] = c3228p;
                arrayList3.add(new C0911j(m5620f3, AbstractC1148q.m2348k0(c3228pArr)));
                if (i10 != m2344g0) {
                }
            }
        }
        AbstractC1153v.m2357t0(C1542G.f5401p, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i12 = 0; i12 < size2; i12++) {
            C0911j c0911j = (C0911j) arrayList3.get(i12);
            AbstractC1153v.m2357t0(new C1554K(i8, new C1554K(z8 ? C1542G.f5400o : C1542G.f5399n)), (List) c0911j.f3269n);
            arrayList4.addAll((Collection) c0911j.f3269n);
        }
        AbstractC1153v.m2357t0(new C0562c(10), arrayList4);
        int i13 = 0;
        while (i13 <= AbstractC1148q.m2344g0(arrayList4)) {
            List list = (List) c10838r2.m17424f(((C3228p) arrayList4.get(i13)).f11634g);
            if (list != null) {
                if (m3324y((C3228p) arrayList4.get(i13))) {
                    i13++;
                } else {
                    arrayList4.remove(i13);
                }
                arrayList4.addAll(i13, list);
                i13 += list.size();
            } else {
                i13++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0142, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014c, code lost:
    
        if (((r7 & ((~r7) << 6)) & r22) == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014e, code lost:
    
        r1 = -1;
     */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3310Q() {
        long j8;
        long j9;
        long j10;
        char c6;
        long[] jArr;
        long[] jArr2;
        long j11;
        char c8;
        int i8;
        int i9;
        long j12;
        String str;
        C10839s c10839s = new C10839s();
        C10839s c10839s2 = this.f5459B;
        int[] iArr = c10839s2.f46083b;
        long[] jArr3 = c10839s2.f46082a;
        int length = jArr3.length - 2;
        C10838r c10838r = this.f5465H;
        char c9 = 7;
        long j13 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            j9 = 128;
            while (true) {
                long j14 = jArr3[i10];
                j10 = 255;
                if ((((~j14) << c9) & j14 & j13) != j13) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j14 & 255) < 128) {
                            int i13 = iArr[(i10 << 3) + i12];
                            j12 = j13;
                            C1596d1 c1596d1 = (C1596d1) m3321t().m17424f(i13);
                            C3228p c3228p = c1596d1 != null ? c1596d1.f5629a : null;
                            if (c3228p != null) {
                                if (c3228p.f11631d.f11622m.containsKey(C3231s.f11659d)) {
                                }
                            }
                            c10839s.m17428a(i13);
                            C1593c1 c1593c1 = (C1593c1) c10838r.m17424f(i13);
                            if (c1593c1 != null) {
                                Object obj = c1593c1.f5620a.f11622m.get(C3231s.f11659d);
                                str = (String) (obj == null ? null : obj);
                            } else {
                                str = null;
                            }
                            m3303I(i13, 32, str);
                        } else {
                            j12 = j13;
                        }
                        j14 >>= 8;
                        i12++;
                        j13 = j12;
                    }
                    j8 = j13;
                    c6 = 7;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    j8 = j13;
                    c6 = 7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                j13 = j8;
                c9 = 7;
            }
        } else {
            j8 = -9187201950435737472L;
            j9 = 128;
            j10 = 255;
            c6 = 7;
        }
        int[] iArr2 = c10839s.f46083b;
        long[] jArr4 = c10839s.f46082a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i14 = 0;
            while (true) {
                long j15 = jArr4[i14];
                if ((((~j15) << c6) & j15 & j8) != j8) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j15 & j10) < j9) {
                            int i17 = iArr2[(i14 << 3) + i16];
                            int i18 = (-862048943) * i17;
                            int i19 = i18 ^ (i18 << 16);
                            int i20 = i19 & 127;
                            int i21 = c10839s2.f46084c;
                            int i22 = (i19 >>> 7) & i21;
                            int i23 = 0;
                            c8 = '\b';
                            while (true) {
                                long[] jArr5 = c10839s2.f46082a;
                                int i24 = i22 >> 3;
                                jArr2 = jArr4;
                                int i25 = (i22 & 7) << 3;
                                j11 = j15;
                                long j16 = (jArr5[i24] >>> i25) | ((jArr5[i24 + 1] << (64 - i25)) & ((-i25) >> 63));
                                int i26 = i21;
                                long j17 = (i20 * 72340172838076673L) ^ j16;
                                long j18 = (j17 - 72340172838076673L) & (~j17) & j8;
                                while (true) {
                                    if (j18 == 0) {
                                        break;
                                    }
                                    int numberOfTrailingZeros = (i22 + (Long.numberOfTrailingZeros(j18) >> 3)) & i26;
                                    int i27 = i26;
                                    if (c10839s2.f46083b[numberOfTrailingZeros] == i17) {
                                        i9 = numberOfTrailingZeros;
                                        break;
                                    } else {
                                        j18 &= j18 - 1;
                                        i26 = i27;
                                    }
                                }
                                i23 += 8;
                                i22 = (i22 + i23) & i8;
                                jArr4 = jArr2;
                                i21 = i8;
                                j15 = j11;
                            }
                            if (i9 >= 0) {
                                c10839s2.m17433f(i9);
                            }
                        } else {
                            jArr2 = jArr4;
                            j11 = j15;
                            c8 = '\b';
                        }
                        j15 = j11 >> c8;
                        i16++;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i15 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i14 == length2) {
                    break;
                }
                i14++;
                jArr4 = jArr;
            }
        }
        c10838r.m17419a();
        C10838r m3321t = m3321t();
        int[] iArr3 = m3321t.f46077b;
        Object[] objArr = m3321t.f46078c;
        long[] jArr6 = m3321t.f46076a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i28 = 0;
            while (true) {
                long j19 = jArr6[i28];
                if ((((~j19) << c6) & j19 & j8) != j8) {
                    int i29 = 8 - ((~(i28 - length3)) >>> 31);
                    for (int i30 = 0; i30 < i29; i30++) {
                        if ((j19 & j10) < j9) {
                            int i31 = (i28 << 3) + i30;
                            int i32 = iArr3[i31];
                            C1596d1 c1596d12 = (C1596d1) objArr[i31];
                            C3223k c3223k = c1596d12.f5629a.f11631d;
                            C3235w c3235w = C3231s.f11659d;
                            boolean containsKey = c3223k.f11622m.containsKey(c3235w);
                            C3228p c3228p2 = c1596d12.f5629a;
                            if (containsKey && c10839s2.m17428a(i32)) {
                                m3303I(i32, 16, (String) c3228p2.f11631d.m5609a(c3235w));
                            }
                            c10838r.m17427i(i32, new C1593c1(c3228p2, m3321t()));
                        }
                        j19 >>= 8;
                    }
                    if (i29 != 8) {
                        break;
                    }
                }
                if (i28 == length3) {
                    break;
                } else {
                    i28++;
                }
            }
        }
        this.f5466I = new C1593c1(this.f5471d.getSemanticsOwner().m5629a(), m3321t());
    }

    @Override // p394t1.C10932b
    /* renamed from: b */
    public final C0307x mo1724b(View view) {
        return this.f5480m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final void m3311j(int i8, C11212g c11212g, String str, Bundle bundle) {
        C3228p c3228p;
        RectF rectF;
        C1596d1 c1596d1 = (C1596d1) m3321t().m17424f(i8);
        if (c1596d1 == null || (c3228p = c1596d1.f5629a) == null) {
            return;
        }
        String m3298w = m3298w(c3228p);
        boolean m9023c = AbstractC5444k.m9023c(str, this.f5462E);
        AccessibilityNodeInfo accessibilityNodeInfo = c11212g.f47666a;
        if (m9023c) {
            int m17410e = this.f5460C.m17410e(i8);
            if (m17410e != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, m17410e);
                return;
            }
            return;
        }
        if (AbstractC5444k.m9023c(str, this.f5463F)) {
            int m17410e2 = this.f5461D.m17410e(i8);
            if (m17410e2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, m17410e2);
                return;
            }
            return;
        }
        C3235w c3235w = AbstractC3222j.f11596a;
        C3223k c3223k = c3228p.f11631d;
        LinkedHashMap linkedHashMap = c3223k.f11622m;
        AbstractC1383g0 abstractC1383g0 = null;
        if (!linkedHashMap.containsKey(c3235w) || bundle == null || !AbstractC5444k.m9023c(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            C3235w c3235w2 = C3231s.f11675t;
            if (!linkedHashMap.containsKey(c3235w2) || bundle == null || !AbstractC5444k.m9023c(str, "androidx.compose.ui.semantics.testTag")) {
                if (AbstractC5444k.m9023c(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, c3228p.f11634g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(c3235w2);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i9 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i10 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i10 > 0 && i9 >= 0) {
            if (i9 < (m3298w != null ? m3298w.length() : Integer.MAX_VALUE)) {
                C3613I m3490u = AbstractC1577W.m3490u(c3223k);
                if (m3490u == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = i9 + i11;
                    if (i12 >= m3490u.f13105a.f13095a.f13147m.length()) {
                        arrayList.add(abstractC1383g0);
                    } else {
                        C10334d m6699b = m3490u.m6699b(i12);
                        AbstractC1383g0 m5617c = c3228p.m5617c();
                        long j8 = 0;
                        if (m5617c != null) {
                            if (!m5617c.mo2825K0().f31637y) {
                                m5617c = abstractC1383g0;
                            }
                            if (m5617c != null) {
                                j8 = m5617c.mo2085L(0L);
                            }
                        }
                        C10334d m16548i = m6699b.m16548i(j8);
                        C10334d m5619e = c3228p.m5619e();
                        C10334d m16544e = m16548i.m16546g(m5619e) ? m16548i.m16544e(m5619e) : abstractC1383g0;
                        if (m16544e != 0) {
                            long m16042I = AbstractC10102f.m16042I(m16544e.f44135a, m16544e.f44136b);
                            C1660z c1660z = this.f5471d;
                            long m3592v = c1660z.m3592v(m16042I);
                            long m3592v2 = c1660z.m3592v(AbstractC10102f.m16042I(m16544e.f44137c, m16544e.f44138d));
                            rectF = new RectF(C10333c.m16533f(m3592v), C10333c.m16534g(m3592v), C10333c.m16533f(m3592v2), C10333c.m16534g(m3592v2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i11++;
                    abstractC1383g0 = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* renamed from: k */
    public final Rect m3312k(C1596d1 c1596d1) {
        Rect rect = c1596d1.f5630b;
        long m16042I = AbstractC10102f.m16042I(rect.left, rect.top);
        C1660z c1660z = this.f5471d;
        long m3592v = c1660z.m3592v(m16042I);
        long m3592v2 = c1660z.m3592v(AbstractC10102f.m16042I(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C10333c.m16533f(m3592v)), (int) Math.floor(C10333c.m16534g(m3592v)), (int) Math.ceil(C10333c.m16533f(m3592v2)), (int) Math.ceil(C10333c.m16534g(m3592v2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00be, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r7, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:14:0x0059, B:20:0x006c, B:22:0x0074, B:25:0x007f, B:27:0x0084, B:29:0x0093, B:31:0x009a, B:32:0x00a3, B:40:0x0042), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007d -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00be -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3313l(AbstractC3097c abstractC3097c) {
        C1548I c1548i;
        int i8;
        C1556L c1556l;
        C10839s c10839s;
        C8944b c8944b;
        C10839s c10839s2;
        C8944b c8944b2;
        Object m14912b;
        try {
            if (abstractC3097c instanceof C1548I) {
                c1548i = (C1548I) abstractC3097c;
                int i9 = c1548i.f5444u;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c1548i.f5444u = i9 - Integer.MIN_VALUE;
                    Object obj = c1548i.f5442s;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c1548i.f5444u;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        try {
                            c10839s = new C10839s();
                            C8947e c8947e = this.f5491x;
                            c8947e.getClass();
                            c8944b = new C8944b(c8947e);
                            c1556l = this;
                            c1548i.f5439p = c1556l;
                            c1548i.f5440q = c10839s;
                            c1548i.f5441r = c8944b;
                            c1548i.f5444u = 1;
                            m14912b = c8944b.m14912b(c1548i);
                            if (m14912b == enumC2975a) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            c1556l = this;
                            c1556l.f5490w.clear();
                            throw th;
                        }
                    } else if (i8 == 1) {
                        c8944b2 = c1548i.f5441r;
                        c10839s2 = c1548i.f5440q;
                        c1556l = c1548i.f5439p;
                        AbstractC4759u.m7881Y(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8944b2 = c1548i.f5441r;
                        c10839s2 = c1548i.f5440q;
                        c1556l = c1548i.f5439p;
                        AbstractC4759u.m7881Y(obj);
                        c10839s = c10839s2;
                        c8944b = c8944b2;
                        c1548i.f5439p = c1556l;
                        c1548i.f5440q = c10839s;
                        c1548i.f5441r = c8944b;
                        c1548i.f5444u = 1;
                        m14912b = c8944b.m14912b(c1548i);
                        if (m14912b == enumC2975a) {
                            return enumC2975a;
                        }
                        C8944b c8944b3 = c8944b;
                        c10839s2 = c10839s;
                        obj = m14912b;
                        c8944b2 = c8944b3;
                        if (((Boolean) obj).booleanValue()) {
                            c1556l.f5490w.clear();
                            return C0900B.f3255a;
                        }
                        c8944b2.m14913c();
                        boolean m3323x = c1556l.m3323x();
                        C10826f c10826f = c1556l.f5490w;
                        if (m3323x) {
                            int i10 = c10826f.f46049o;
                            for (int i11 = 0; i11 < i10; i11++) {
                                C1351G c1351g = (C1351G) c10826f.f46048n[i11];
                                c1556l.m3306L(c1351g, c10839s2);
                                c1556l.m3307M(c1351g);
                            }
                            c10839s2.m17429b();
                            if (!c1556l.f5467J) {
                                c1556l.f5467J = true;
                                c1556l.f5479l.post(c1556l.f5468K);
                            }
                            c10826f.clear();
                            c1556l.f5484q.m17419a();
                            c1556l.f5485r.m17419a();
                            long j8 = c1556l.f5475h;
                            c1548i.f5439p = c1556l;
                            c1548i.f5440q = c10839s2;
                            c1548i.f5441r = c8944b2;
                            c1548i.f5444u = 2;
                        }
                        c10839s = c10839s2;
                        c8944b = c8944b2;
                        c1548i.f5439p = c1556l;
                        c1548i.f5440q = c10839s;
                        c1548i.f5441r = c8944b;
                        c1548i.f5444u = 1;
                        m14912b = c8944b.m14912b(c1548i);
                        if (m14912b == enumC2975a) {
                        }
                    }
                }
            }
            if (i8 != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c1548i = new C1548I(this, abstractC3097c);
        Object obj2 = c1548i.f5442s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1548i.f5444u;
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r6v10, types: [V6.a, W6.l] */
    /* renamed from: m */
    public final boolean m3314m(int i8, long j8, boolean z8) {
        C3235w c3235w;
        char c6;
        if (!AbstractC5444k.m9023c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        C10838r m3321t = m3321t();
        if (C10333c.m16530c(j8, 9205357640488583168L) || !C10333c.m16535h(j8)) {
            return false;
        }
        if (z8) {
            c3235w = C3231s.f11671p;
        } else {
            if (z8) {
                throw new C0907f();
            }
            c3235w = C3231s.f11670o;
        }
        Object[] objArr = m3321t.f46078c;
        long[] jArr = m3321t.f46076a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i9 = 0;
        boolean z9 = false;
        while (true) {
            long j9 = jArr[i9];
            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i9 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((j9 & 255) < 128) {
                        C1596d1 c1596d1 = (C1596d1) objArr[(i9 << 3) + i11];
                        if (AbstractC6577C.m11706S(c1596d1.f5630b).m16540a(j8)) {
                            Object obj = c1596d1.f5629a.f11631d.f11622m.get(c3235w);
                            if (obj == null) {
                                obj = null;
                            }
                            C3221i c3221i = (C3221i) obj;
                            if (c3221i != null) {
                                boolean z10 = c3221i.f11594c;
                                c6 = '\b';
                                int i12 = z10 ? -i8 : i8;
                                if (i8 == 0 && z10) {
                                    i12 = -1;
                                }
                                ?? r62 = c3221i.f11592a;
                                if (i12 < 0) {
                                    if (((Number) r62.mo15a()).floatValue() <= 0.0f) {
                                    }
                                    z9 = true;
                                } else {
                                    if (((Number) r62.mo15a()).floatValue() >= ((Number) c3221i.f11593b.mo15a()).floatValue()) {
                                    }
                                    z9 = true;
                                }
                            }
                        }
                        c6 = '\b';
                    } else {
                        c6 = '\b';
                    }
                    j9 >>= c6;
                }
                if (i10 != 8) {
                    return z9;
                }
            }
            if (i9 == length) {
                return z9;
            }
            i9++;
        }
    }

    /* renamed from: n */
    public final void m3315n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m3323x()) {
                m3300E(this.f5471d.getSemanticsOwner().m5629a(), this.f5466I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m3305K(m3321t());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m3310Q();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: o */
    public final AccessibilityEvent m3316o(int i8, int i9) {
        C1596d1 c1596d1;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i9);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        C1660z c1660z = this.f5471d;
        obtain.setPackageName(c1660z.getContext().getPackageName());
        obtain.setSource(c1660z, i8);
        if (m3323x() && (c1596d1 = (C1596d1) m3321t().m17424f(i8)) != null) {
            obtain.setPassword(c1596d1.f5629a.f11631d.f11622m.containsKey(C3231s.f11651C));
        }
        return obtain;
    }

    /* renamed from: p */
    public final AccessibilityEvent m3317p(int i8, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent m3316o = m3316o(i8, 8192);
        if (num != null) {
            m3316o.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            m3316o.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            m3316o.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            m3316o.getText().add(charSequence);
        }
        return m3316o;
    }

    /* renamed from: q */
    public final void m3318q(C3228p c3228p, ArrayList arrayList, C10838r c10838r) {
        boolean m3484o = AbstractC1577W.m3484o(c3228p);
        Object obj = c3228p.f11631d.f11622m.get(C3231s.f11667l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i8 = c3228p.f11634g;
        if ((booleanValue || m3324y(c3228p)) && m3321t().m17421c(i8)) {
            arrayList.add(c3228p);
        }
        if (booleanValue) {
            c10838r.m17427i(i8, m3309O(AbstractC1147p.m2334t1(C3228p.m5614h(c3228p, 7)), m3484o));
            return;
        }
        List m5614h = C3228p.m5614h(c3228p, 7);
        int size = m5614h.size();
        for (int i9 = 0; i9 < size; i9++) {
            m3318q((C3228p) m5614h.get(i9), arrayList, c10838r);
        }
    }

    /* renamed from: r */
    public final int m3319r(C3228p c3228p) {
        C3223k c3223k = c3228p.f11631d;
        if (!c3223k.f11622m.containsKey(C3231s.f11656a)) {
            C3235w c3235w = C3231s.f11680y;
            C3223k c3223k2 = c3228p.f11631d;
            if (c3223k2.f11622m.containsKey(c3235w)) {
                return (int) (4294967295L & ((C3616L) c3223k2.m5609a(c3235w)).f13121a);
            }
        }
        return this.f5488u;
    }

    /* renamed from: s */
    public final int m3320s(C3228p c3228p) {
        C3223k c3223k = c3228p.f11631d;
        if (!c3223k.f11622m.containsKey(C3231s.f11656a)) {
            C3235w c3235w = C3231s.f11680y;
            C3223k c3223k2 = c3228p.f11631d;
            if (c3223k2.f11622m.containsKey(c3235w)) {
                return (int) (((C3616L) c3223k2.m5609a(c3235w)).f13121a >> 32);
            }
        }
        return this.f5488u;
    }

    /* renamed from: t */
    public final C10838r m3321t() {
        if (this.f5492y) {
            this.f5492y = false;
            this.f5458A = AbstractC1577W.m3488s(this.f5471d.getSemanticsOwner());
            if (m3323x()) {
                C10836p c10836p = this.f5460C;
                c10836p.m17406a();
                C10836p c10836p2 = this.f5461D;
                c10836p2.m17406a();
                C1596d1 c1596d1 = (C1596d1) m3321t().m17424f(-1);
                C3228p c3228p = c1596d1 != null ? c1596d1.f5629a : null;
                AbstractC5444k.m9025e(c3228p);
                ArrayList m3309O = m3309O(AbstractC1148q.m2348k0(c3228p), AbstractC1577W.m3484o(c3228p));
                int m2344g0 = AbstractC1148q.m2344g0(m3309O);
                if (1 <= m2344g0) {
                    int i8 = 1;
                    while (true) {
                        int i9 = ((C3228p) m3309O.get(i8 - 1)).f11634g;
                        int i10 = ((C3228p) m3309O.get(i8)).f11634g;
                        c10836p.m17412g(i9, i10);
                        c10836p2.m17412g(i10, i9);
                        if (i8 == m2344g0) {
                            break;
                        }
                        i8++;
                    }
                }
            }
        }
        return this.f5458A;
    }

    /* renamed from: v */
    public final String m3322v(C3228p c3228p) {
        int i8;
        Object obj = c3228p.f11631d.f11622m.get(C3231s.f11657b);
        String str = null;
        if (obj == null) {
            obj = null;
        }
        C3235w c3235w = C3231s.f11650B;
        C3223k c3223k = c3228p.f11631d;
        LinkedHashMap linkedHashMap = c3223k.f11622m;
        Object obj2 = linkedHashMap.get(c3235w);
        if (obj2 == null) {
            obj2 = null;
        }
        EnumC3490a enumC3490a = (EnumC3490a) obj2;
        Object obj3 = linkedHashMap.get(C3231s.f11674s);
        if (obj3 == null) {
            obj3 = null;
        }
        C3220h c3220h = (C3220h) obj3;
        C1660z c1660z = this.f5471d;
        if (enumC3490a != null) {
            int ordinal = enumC3490a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2 && obj == null) {
                        obj = c1660z.getContext().getResources().getString(R.string.indeterminate);
                    }
                } else if (c3220h != null && c3220h.f11591a == 2 && obj == null) {
                    obj = c1660z.getContext().getResources().getString(R.string.state_off);
                }
            } else if (c3220h != null && c3220h.f11591a == 2 && obj == null) {
                obj = c1660z.getContext().getResources().getString(R.string.state_on);
            }
        }
        Object obj4 = linkedHashMap.get(C3231s.f11649A);
        if (obj4 == null) {
            obj4 = null;
        }
        Boolean bool = (Boolean) obj4;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if ((c3220h == null || c3220h.f11591a != 4) && obj == null) {
                obj = booleanValue ? c1660z.getContext().getResources().getString(R.string.selected) : c1660z.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj5 = linkedHashMap.get(C3231s.f11658c);
        if (obj5 == null) {
            obj5 = null;
        }
        C3219g c3219g = (C3219g) obj5;
        if (c3219g != null) {
            if (c3219g != C3219g.f11587d) {
                if (obj == null) {
                    C6429a c6429a = c3219g.f11589b;
                    float floatValue = ((Number) c6429a.m11001a()).floatValue() - ((Number) c6429a.m11002b()).floatValue() == 0.0f ? 0.0f : (c3219g.f11588a - ((Number) c6429a.m11002b()).floatValue()) / (((Number) c6429a.m11001a()).floatValue() - ((Number) c6429a.m11002b()).floatValue());
                    if (floatValue < 0.0f) {
                        floatValue = 0.0f;
                    }
                    if (floatValue > 1.0f) {
                        floatValue = 1.0f;
                    }
                    if (floatValue == 0.0f) {
                        i8 = 0;
                    } else {
                        i8 = 100;
                        if (floatValue != 1.0f) {
                            i8 = AbstractC3487a.m6301E(Math.round(floatValue * 100), 1, 99);
                        }
                    }
                    obj = c1660z.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(i8));
                }
            } else if (obj == null) {
                obj = c1660z.getContext().getResources().getString(R.string.in_progress);
            }
        }
        C3235w c3235w2 = C3231s.f11679x;
        if (linkedHashMap.containsKey(c3235w2)) {
            C3223k m5622i = new C3228p(c3228p.f11628a, true, c3228p.f11630c, c3223k).m5622i();
            C3235w c3235w3 = C3231s.f11656a;
            LinkedHashMap linkedHashMap2 = m5622i.f11622m;
            Object obj6 = linkedHashMap2.get(c3235w3);
            if (obj6 == null) {
                obj6 = null;
            }
            Collection collection = (Collection) obj6;
            if (collection == null || collection.isEmpty()) {
                Object obj7 = linkedHashMap2.get(C3231s.f11676u);
                if (obj7 == null) {
                    obj7 = null;
                }
                Collection collection2 = (Collection) obj7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj8 = linkedHashMap2.get(c3235w2);
                    if (obj8 == null) {
                        obj8 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj8;
                    if (charSequence == null || charSequence.length() == 0) {
                        str = c1660z.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            obj = str;
        }
        return (String) obj;
    }

    /* renamed from: x */
    public final boolean m3323x() {
        return this.f5474g.isEnabled() && !this.f5478k.isEmpty();
    }

    /* renamed from: y */
    public final boolean m3324y(C3228p c3228p) {
        boolean z8;
        Object obj = c3228p.f11631d.f11622m.get(C3231s.f11656a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        String str = list != null ? (String) AbstractC1147p.m2301M0(list) : null;
        C3223k c3223k = c3228p.f11631d;
        if (str == null) {
            Object obj2 = c3223k.f11622m.get(C3231s.f11679x);
            if (obj2 == null) {
                obj2 = null;
            }
            C3625f c3625f = (C3625f) obj2;
            Object obj3 = c3223k.f11622m.get(C3231s.f11676u);
            if (obj3 == null) {
                obj3 = null;
            }
            List list2 = (List) obj3;
            C3625f c3625f2 = list2 != null ? (C3625f) AbstractC1147p.m2301M0(list2) : null;
            if (c3625f == null) {
                c3625f = c3625f2;
            }
            if (c3625f == null && m3322v(c3228p) == null && !m3297u(c3228p)) {
                z8 = false;
                return !AbstractC1577W.m3493x(c3228p) && (c3223k.f11623n || (c3228p.m5626m() && z8));
            }
        }
        z8 = true;
        if (AbstractC1577W.m3493x(c3228p)) {
        }
    }

    /* renamed from: z */
    public final void m3325z(C1351G c1351g) {
        if (this.f5490w.add(c1351g)) {
            this.f5491x.mo14943s(C0900B.f3255a);
        }
    }
}
