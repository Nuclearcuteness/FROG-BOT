package p062H0;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import p050F6.AbstractC1148q;
import p188W.InterfaceC5141j;
import p188W.InterfaceC5170x0;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p243c0.C6445c;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7736o;
import p384s.C10811B;
import p384s.C10812C;
import p384s.C10837q;
import p384s.C10843w;

/* renamed from: H0.b0 */
/* loaded from: classes.dex */
public final class C1373b0 {

    /* renamed from: a */
    public final /* synthetic */ int f4806a;

    /* renamed from: b */
    public final Object f4807b;

    /* renamed from: c */
    public final Object f4808c;

    /* renamed from: d */
    public Object f4809d;

    /* renamed from: e */
    public final Object f4810e;

    /* renamed from: f */
    public Object f4811f;

    /* renamed from: g */
    public RandomAccess f4812g;

    /* renamed from: h */
    public Object f4813h;

    /* renamed from: i */
    public Object f4814i;

    public C1373b0(C1351G c1351g) {
        this.f4806a = 0;
        this.f4807b = c1351g;
        C1410u c1410u = new C1410u(c1351g);
        this.f4808c = c1410u;
        this.f4809d = c1410u;
        C1411u0 c1411u0 = c1410u.f4921W;
        this.f4810e = c1411u0;
        this.f4811f = c1411u0;
    }

    /* renamed from: a */
    public static final void m2980a(C1373b0 c1373b0, AbstractC7737p abstractC7737p, AbstractC1383g0 abstractC1383g0) {
        c1373b0.getClass();
        for (AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31629q) {
            if (abstractC7737p2 == AbstractC1377d0.f4820a) {
                C1351G m2879s = ((C1351G) c1373b0.f4807b).m2879s();
                abstractC1383g0.f4876z = m2879s != null ? (C1410u) m2879s.f4651J.f4808c : null;
                c1373b0.f4809d = abstractC1383g0;
                return;
            } else {
                if ((abstractC7737p2.f31627o & 2) != 0) {
                    return;
                }
                abstractC7737p2.mo3092x0(abstractC1383g0);
            }
        }
    }

    /* renamed from: b */
    public static AbstractC7737p m2981b(InterfaceC7736o interfaceC7736o, AbstractC7737p abstractC7737p) {
        AbstractC7737p abstractC7737p2;
        if (interfaceC7736o instanceof AbstractC1368Y) {
            abstractC7737p2 = ((AbstractC1368Y) interfaceC7736o).mo2971i();
            abstractC7737p2.f31627o = AbstractC1385h0.m3066g(abstractC7737p2);
        } else {
            C1376d c1376d = new C1376d();
            c1376d.f31627o = AbstractC1385h0.m3064e(interfaceC7736o);
            c1376d.f4819z = interfaceC7736o;
            c1376d.f4818B = new HashSet();
            abstractC7737p2 = c1376d;
        }
        if (abstractC7737p2.f31637y) {
            AbstractC5779a.m9577U("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        abstractC7737p2.f31633u = true;
        AbstractC7737p abstractC7737p3 = abstractC7737p.f31630r;
        if (abstractC7737p3 != null) {
            abstractC7737p3.f31629q = abstractC7737p2;
            abstractC7737p2.f31630r = abstractC7737p3;
        }
        abstractC7737p.f31630r = abstractC7737p2;
        abstractC7737p2.f31629q = abstractC7737p;
        return abstractC7737p2;
    }

    /* renamed from: c */
    public static AbstractC7737p m2982c(AbstractC7737p abstractC7737p) {
        boolean z8 = abstractC7737p.f31637y;
        if (z8) {
            C10843w c10843w = AbstractC1385h0.f4879a;
            if (!z8) {
                AbstractC5779a.m9577U("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            AbstractC1385h0.m3061b(abstractC7737p, -1, 2);
            abstractC7737p.mo3090v0();
            abstractC7737p.mo3087p0();
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        AbstractC7737p abstractC7737p3 = abstractC7737p.f31629q;
        if (abstractC7737p2 != null) {
            abstractC7737p2.f31629q = abstractC7737p3;
            abstractC7737p.f31630r = null;
        }
        if (abstractC7737p3 != null) {
            abstractC7737p3.f31630r = abstractC7737p2;
            abstractC7737p.f31629q = null;
        }
        AbstractC5444k.m9025e(abstractC7737p3);
        return abstractC7737p3;
    }

    /* renamed from: l */
    public static void m2983l(InterfaceC7736o interfaceC7736o, InterfaceC7736o interfaceC7736o2, AbstractC7737p abstractC7737p) {
        if ((interfaceC7736o instanceof AbstractC1368Y) && (interfaceC7736o2 instanceof AbstractC1368Y)) {
            C1375c0 c1375c0 = AbstractC1377d0.f4820a;
            AbstractC5444k.m9026f(abstractC7737p, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC1368Y) interfaceC7736o2).mo2972o(abstractC7737p);
            if (abstractC7737p.f31637y) {
                AbstractC1385h0.m3063d(abstractC7737p);
                return;
            } else {
                abstractC7737p.f31634v = true;
                return;
            }
        }
        if (!(abstractC7737p instanceof C1376d)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C1376d c1376d = (C1376d) abstractC7737p;
        if (c1376d.f31637y) {
            c1376d.m2998z0();
        }
        c1376d.f4819z = interfaceC7736o2;
        c1376d.f31627o = AbstractC1385h0.m3064e(interfaceC7736o2);
        if (c1376d.f31637y) {
            c1376d.m2997y0(false);
        }
        if (abstractC7737p.f31637y) {
            AbstractC1385h0.m3063d(abstractC7737p);
        } else {
            abstractC7737p.f31634v = true;
        }
    }

    /* renamed from: d */
    public void m2984d() {
        C10811B c10811b = (C10811B) this.f4807b;
        if (c10811b.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c10811b.iterator();
            while (true) {
                C6445c c6445c = (C6445c) it;
                if (!c6445c.hasNext()) {
                    return;
                }
                InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) c6445c.next();
                c6445c.remove();
                interfaceC5170x0.mo1541c();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: e */
    public void m2985e() {
        m2987g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.f4809d;
        boolean isEmpty = arrayList.isEmpty();
        C10811B c10811b = (C10811B) this.f4807b;
        if (!isEmpty) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C10812C c10812c = (C10812C) this.f4811f;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof InterfaceC5170x0) {
                        c10811b.remove(obj);
                        ((InterfaceC5170x0) obj).mo1542d();
                    }
                    if (obj instanceof InterfaceC5141j) {
                        if (c10812c == null || !c10812c.m17353c(obj)) {
                            ((InterfaceC5141j) obj).mo2077g();
                        } else {
                            ((InterfaceC5141j) obj).mo2075e();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f4808c;
        if (arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                InterfaceC5170x0 interfaceC5170x0 = (InterfaceC5170x0) arrayList2.get(i8);
                c10811b.remove(interfaceC5170x0);
                interfaceC5170x0.mo1540b();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: f */
    public boolean m2986f(int i8) {
        return (i8 & ((AbstractC7737p) this.f4811f).f31628p) != 0;
    }

    /* renamed from: g */
    public void m2987g(int i8) {
        int i9 = 0;
        ArrayList arrayList = (ArrayList) this.f4812g;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = null;
        C10837q c10837q = null;
        C10837q c10837q2 = null;
        int i10 = 0;
        while (true) {
            C10837q c10837q3 = (C10837q) this.f4814i;
            if (i10 >= c10837q3.f46075b) {
                break;
            }
            if (i8 <= c10837q3.m17415c(i10)) {
                Object remove = arrayList.remove(i10);
                int m17417e = c10837q3.m17417e(i10);
                int m17417e2 = ((C10837q) this.f4813h).m17417e(i10);
                if (arrayList2 == null) {
                    arrayList2 = AbstractC1148q.m2348k0(remove);
                    c10837q2 = new C10837q();
                    c10837q2.m17413a(m17417e);
                    c10837q = new C10837q();
                    c10837q.m17413a(m17417e2);
                } else {
                    AbstractC5444k.m9026f(c10837q, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    AbstractC5444k.m9026f(c10837q2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayList2.add(remove);
                    c10837q2.m17413a(m17417e);
                    c10837q.m17413a(m17417e2);
                }
            } else {
                i10++;
            }
        }
        if (arrayList2 != null) {
            AbstractC5444k.m9026f(c10837q, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            AbstractC5444k.m9026f(c10837q2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayList2.size() - 1;
            while (i9 < size) {
                int i11 = i9 + 1;
                int size2 = arrayList2.size();
                for (int i12 = i11; i12 < size2; i12++) {
                    int m17415c = c10837q2.m17415c(i9);
                    int m17415c2 = c10837q2.m17415c(i12);
                    if (m17415c < m17415c2 || (m17415c2 == m17415c && c10837q.m17415c(i9) < c10837q.m17415c(i12))) {
                        Object obj = arrayList2.get(i9);
                        arrayList2.set(i9, arrayList2.get(i12));
                        arrayList2.set(i12, obj);
                        int m17415c3 = c10837q.m17415c(i9);
                        c10837q.m17418f(i9, c10837q.m17415c(i12));
                        c10837q.m17418f(i12, m17415c3);
                        int m17415c4 = c10837q2.m17415c(i9);
                        c10837q2.m17418f(i9, c10837q2.m17415c(i12));
                        c10837q2.m17418f(i12, m17415c4);
                    }
                }
                i9 = i11;
            }
            ((ArrayList) this.f4809d).addAll(arrayList2);
        }
    }

    /* renamed from: h */
    public void m2988h(Object obj, int i8, int i9, int i10) {
        m2987g(i8);
        if (i10 < 0 || i10 >= i8) {
            ((ArrayList) this.f4809d).add(obj);
            return;
        }
        ((ArrayList) this.f4812g).add(obj);
        ((C10837q) this.f4813h).m17413a(i9);
        ((C10837q) this.f4814i).m17413a(i10);
    }

    /* renamed from: i */
    public void m2989i() {
        for (AbstractC7737p abstractC7737p = (AbstractC7737p) this.f4811f; abstractC7737p != null; abstractC7737p = abstractC7737p.f31630r) {
            abstractC7737p.mo3089u0();
            if (abstractC7737p.f31633u) {
                AbstractC1385h0.m3060a(abstractC7737p);
            }
            if (abstractC7737p.f31634v) {
                AbstractC1385h0.m3063d(abstractC7737p);
            }
            abstractC7737p.f31633u = false;
            abstractC7737p.f31634v = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b5, code lost:
    
        r28[0] = r12;
        r10 = 1;
        r28[1] = r26;
        r28[2] = r21;
        r28[3] = r24;
        r28[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0213, code lost:
    
        r11 = r27 + 2;
        r5 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x019f, code lost:
    
        r26 = r5;
        r27 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017e, code lost:
    
        r24 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0169, code lost:
    
        r5 = r25[(r11 + 1) + r16];
        r12 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x015c, code lost:
    
        r23 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0167, code lost:
    
        r23 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0219, code lost:
    
        r3 = r3 + 1;
        r10 = r19;
        r5 = r20;
        r11 = r25;
        r12 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0143, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
    
        if (r19[(r5 + 1) + r16] > r19[(r24 - 1) + r16]) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0139, code lost:
    
        r25 = r11;
        r28 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013f, code lost:
    
        if ((r18 % 2) != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0141, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0144, code lost:
    
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0145, code lost:
    
        if (r11 > r3) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0147, code lost:
    
        if (r11 == r10) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0149, code lost:
    
        if (r11 == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014b, code lost:
    
        r23 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0159, code lost:
    
        if (r25[(r11 + 1) + r16] >= r25[(r11 - 1) + r16]) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015e, code lost:
    
        r5 = r25[(r11 - 1) + r16];
        r12 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0170, code lost:
    
        r21 = r6 - ((r14 - r12) - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0176, code lost:
    
        if (r3 == 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0178, code lost:
    
        if (r12 == r5) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017b, code lost:
    
        r24 = r21 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0180, code lost:
    
        r21 = r5;
        r5 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0186, code lost:
    
        if (r12 <= r13) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0188, code lost:
    
        if (r5 <= r9) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x018a, code lost:
    
        r26 = r5;
        r27 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0196, code lost:
    
        if (r0.m2979a(r12 - 1, r26 - 1) == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0198, code lost:
    
        r12 = r12 - 1;
        r5 = r26 - 1;
        r11 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a3, code lost:
    
        r25[r16 + r27] = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a7, code lost:
    
        if (r23 == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a9, code lost:
    
        r5 = r18 - r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ab, code lost:
    
        if (r5 < r10) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ad, code lost:
    
        if (r5 > r3) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b3, code lost:
    
        if (r19[r16 + r5] < r12) goto L170;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2990j(int i8, C5707d c5707d, C5707d c5707d2, AbstractC7737p abstractC7737p, boolean z8) {
        int i9;
        C5707d c5707d3;
        C5707d c5707d4;
        int i10;
        C1373b0 c1373b0;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        char c6;
        int i11;
        int i12;
        int i13;
        int i14;
        C1371a0 c1371a0 = (C1371a0) this.f4814i;
        if (c1371a0 == null) {
            i9 = i8;
            c5707d3 = c5707d;
            c5707d4 = c5707d2;
            c1371a0 = new C1371a0(this, abstractC7737p, i9, c5707d3, c5707d4, z8);
            this.f4814i = c1371a0;
        } else {
            i9 = i8;
            c5707d3 = c5707d;
            c5707d4 = c5707d2;
            c1371a0.f4800a = abstractC7737p;
            c1371a0.f4801b = i9;
            c1371a0.f4802c = c5707d3;
            c1371a0.f4803d = c5707d4;
            c1371a0.f4804e = z8;
        }
        int i15 = c5707d3.f22632o - i9;
        int i16 = c5707d4.f22632o - i9;
        int i17 = 1;
        int i18 = ((i15 + i16) + 1) / 2;
        C1412v c1412v = new C1412v(i18 * 3);
        C1412v c1412v2 = new C1412v(i18 * 4);
        c1412v2.m3102d(0, i15, 0, i16);
        int i19 = (i18 * 2) + 1;
        int[] iArr4 = new int[i19];
        int[] iArr5 = new int[i19];
        int[] iArr6 = new int[5];
        while (true) {
            int i20 = c1412v2.f4925b;
            if (i20 == 0) {
                break;
            }
            int[] iArr7 = c1412v2.f4924a;
            int i21 = i20 - 1;
            c1412v2.f4925b = i21;
            int i22 = iArr7[i21];
            int i23 = i20 - 2;
            c1412v2.f4925b = i23;
            int i24 = iArr7[i23];
            int i25 = i20 - 3;
            c1412v2.f4925b = i25;
            int i26 = iArr7[i25];
            int i27 = i20 - 4;
            c1412v2.f4925b = i27;
            int i28 = iArr7[i27];
            int i29 = i26 - i28;
            int i30 = i19;
            int i31 = i22 - i24;
            if (i29 >= i17 && i31 >= i17) {
                int i32 = ((i29 + i31) + 1) / 2;
                int i33 = i30 / 2;
                int i34 = i33 + 1;
                iArr4[i34] = i28;
                iArr5[i34] = i26;
                int i35 = 0;
                while (i35 < i32) {
                    int i36 = i29 - i31;
                    int i37 = i32;
                    iArr = iArr4;
                    int i38 = -i35;
                    boolean z9 = Math.abs(i36) % 2 == 1;
                    int i39 = i38;
                    while (true) {
                        if (i39 > i35) {
                            break;
                        }
                        if (i39 != i38) {
                            if (i39 != i35) {
                                i11 = i39;
                                iArr2 = iArr5;
                            } else {
                                i11 = i39;
                                iArr2 = iArr5;
                            }
                            i12 = iArr[(i11 - 1) + i33];
                            i13 = i12 + 1;
                            int i40 = ((i13 - i28) + i24) - i11;
                            int i41 = (i35 == 0 && i13 == i12) ? i40 - 1 : i40;
                            int i42 = i12;
                            i14 = i40;
                            while (i13 < i26 && i14 < i22 && c1371a0.m2979a(i13, i14)) {
                                i13++;
                                i14++;
                            }
                            iArr[i33 + i11] = i13;
                            if (!z9) {
                                int i43 = i14;
                                int i44 = i36 - i11;
                                iArr3 = iArr6;
                                if (i44 >= i38 + 1 && i44 <= i35 - 1 && iArr2[i33 + i44] <= i13) {
                                    iArr3[0] = i42;
                                    iArr3[1] = i41;
                                    iArr3[2] = i13;
                                    iArr3[3] = i43;
                                    iArr3[4] = 0;
                                    c6 = 1;
                                    break;
                                }
                            } else {
                                iArr3 = iArr6;
                            }
                            i39 = i11 + 2;
                            iArr5 = iArr2;
                            iArr6 = iArr3;
                        } else {
                            i11 = i39;
                            iArr2 = iArr5;
                        }
                        i12 = iArr[i11 + 1 + i33];
                        i13 = i12;
                        int i402 = ((i13 - i28) + i24) - i11;
                        if (i35 == 0) {
                        }
                        int i422 = i12;
                        i14 = i402;
                        while (i13 < i26) {
                            i13++;
                            i14++;
                        }
                        iArr[i33 + i11] = i13;
                        if (!z9) {
                        }
                        i39 = i11 + 2;
                        iArr5 = iArr2;
                        iArr6 = iArr3;
                    }
                    if (AbstractC1382g.m3008i(iArr3) > 0) {
                        int i45 = iArr3[3];
                        int i46 = iArr3[c6];
                        int i47 = i45 - i46;
                        int i48 = iArr3[2];
                        int i49 = iArr3[0];
                        int i50 = i48 - i49;
                        if (i47 == i50) {
                            c1412v.m3101c(i49, i46, i50);
                        } else if (iArr3[4] != 0) {
                            c1412v.m3101c(i49, i46, AbstractC1382g.m3008i(iArr3));
                        } else if (i47 > i50) {
                            c1412v.m3101c(i49, i46 + 1, AbstractC1382g.m3008i(iArr3));
                        } else {
                            c1412v.m3101c(i49 + 1, i46, AbstractC1382g.m3008i(iArr3));
                        }
                    }
                    c1412v2.m3102d(i28, iArr3[0], i24, iArr3[1]);
                    c1412v2.m3102d(iArr3[2], i26, iArr3[3], i22);
                    i19 = i30;
                    iArr4 = iArr;
                    iArr5 = iArr2;
                    iArr6 = iArr3;
                    i17 = 1;
                }
            }
            iArr = iArr4;
            iArr2 = iArr5;
            iArr3 = iArr6;
            i19 = i30;
            iArr4 = iArr;
            iArr5 = iArr2;
            iArr6 = iArr3;
            i17 = 1;
        }
        int i51 = c1412v.f4925b;
        if (i51 % 3 != 0) {
            AbstractC5779a.m9577U("Array size not a multiple of 3");
            throw null;
        }
        if (i51 > 3) {
            i10 = 0;
            c1412v.m3103e(0, i51 - 3);
        } else {
            i10 = 0;
        }
        c1412v.m3101c(i15, i16, i10);
        int i52 = 0;
        int i53 = 0;
        int i54 = 0;
        while (i52 < c1412v.f4925b) {
            int[] iArr8 = c1412v.f4924a;
            int i55 = iArr8[i52];
            int i56 = iArr8[i52 + 2];
            int i57 = i55 - i56;
            int i58 = iArr8[i52 + 1] - i56;
            i52 += 3;
            while (true) {
                c1373b0 = c1371a0.f4805f;
                if (i53 >= i57) {
                    break;
                }
                AbstractC7737p abstractC7737p2 = c1371a0.f4800a.f31630r;
                AbstractC5444k.m9025e(abstractC7737p2);
                c1373b0.getClass();
                if ((abstractC7737p2.f31627o & 2) != 0) {
                    AbstractC1383g0 abstractC1383g0 = abstractC7737p2.f31632t;
                    AbstractC5444k.m9025e(abstractC1383g0);
                    AbstractC1383g0 abstractC1383g02 = abstractC1383g0.f4876z;
                    AbstractC1383g0 abstractC1383g03 = abstractC1383g0.f4875y;
                    AbstractC5444k.m9025e(abstractC1383g03);
                    if (abstractC1383g02 != null) {
                        abstractC1383g02.f4875y = abstractC1383g03;
                    }
                    abstractC1383g03.f4876z = abstractC1383g02;
                    m2980a(c1373b0, c1371a0.f4800a, abstractC1383g03);
                }
                c1371a0.f4800a = m2982c(abstractC7737p2);
                i53++;
            }
            while (i54 < i58) {
                int i59 = c1371a0.f4801b + i54;
                AbstractC7737p abstractC7737p3 = c1371a0.f4800a;
                InterfaceC7736o interfaceC7736o = (InterfaceC7736o) c1371a0.f4803d.f22630m[i59];
                c1373b0.getClass();
                AbstractC7737p m2981b = m2981b(interfaceC7736o, abstractC7737p3);
                c1371a0.f4800a = m2981b;
                if (c1371a0.f4804e) {
                    AbstractC7737p abstractC7737p4 = m2981b.f31630r;
                    AbstractC5444k.m9025e(abstractC7737p4);
                    AbstractC1383g0 abstractC1383g04 = abstractC7737p4.f31632t;
                    AbstractC5444k.m9025e(abstractC1383g04);
                    InterfaceC1418y m3004e = AbstractC1382g.m3004e(c1371a0.f4800a);
                    if (m3004e != null) {
                        C1345A c1345a = new C1345A((C1351G) c1373b0.f4807b, m3004e);
                        c1371a0.f4800a.mo3092x0(c1345a);
                        m2980a(c1373b0, c1371a0.f4800a, c1345a);
                        c1345a.f4876z = abstractC1383g04.f4876z;
                        c1345a.f4875y = abstractC1383g04;
                        abstractC1383g04.f4876z = c1345a;
                    } else {
                        c1371a0.f4800a.mo3092x0(abstractC1383g04);
                    }
                    c1371a0.f4800a.mo3086o0();
                    c1371a0.f4800a.mo3089u0();
                    AbstractC1385h0.m3060a(c1371a0.f4800a);
                } else {
                    m2981b.f31633u = true;
                }
                i54++;
            }
            while (true) {
                int i60 = i56 - 1;
                if (i56 > 0) {
                    AbstractC7737p abstractC7737p5 = c1371a0.f4800a.f31630r;
                    AbstractC5444k.m9025e(abstractC7737p5);
                    c1371a0.f4800a = abstractC7737p5;
                    C5707d c5707d5 = c1371a0.f4802c;
                    int i61 = c1371a0.f4801b;
                    InterfaceC7736o interfaceC7736o2 = (InterfaceC7736o) c5707d5.f22630m[i61 + i53];
                    InterfaceC7736o interfaceC7736o3 = (InterfaceC7736o) c1371a0.f4803d.f22630m[i61 + i54];
                    if (AbstractC5444k.m9023c(interfaceC7736o2, interfaceC7736o3)) {
                        c1373b0.getClass();
                    } else {
                        AbstractC7737p abstractC7737p6 = c1371a0.f4800a;
                        c1373b0.getClass();
                        m2983l(interfaceC7736o2, interfaceC7736o3, abstractC7737p6);
                    }
                    i53++;
                    i54++;
                    i56 = i60;
                }
            }
        }
        int i62 = 0;
        for (AbstractC7737p abstractC7737p7 = ((C1411u0) this.f4810e).f31629q; abstractC7737p7 != null && abstractC7737p7 != AbstractC1377d0.f4820a; abstractC7737p7 = abstractC7737p7.f31629q) {
            i62 |= abstractC7737p7.f31627o;
            abstractC7737p7.f31628p = i62;
        }
    }

    /* renamed from: k */
    public void m2991k() {
        C1351G c1351g;
        C1345A c1345a;
        AbstractC7737p abstractC7737p = ((C1411u0) this.f4810e).f31629q;
        AbstractC1383g0 abstractC1383g0 = (C1410u) this.f4808c;
        AbstractC7737p abstractC7737p2 = abstractC7737p;
        while (true) {
            c1351g = (C1351G) this.f4807b;
            if (abstractC7737p2 == null) {
                break;
            }
            InterfaceC1418y m3004e = AbstractC1382g.m3004e(abstractC7737p2);
            if (m3004e != null) {
                AbstractC1383g0 abstractC1383g02 = abstractC7737p2.f31632t;
                if (abstractC1383g02 != null) {
                    C1345A c1345a2 = (C1345A) abstractC1383g02;
                    InterfaceC1418y interfaceC1418y = c1345a2.f4634W;
                    c1345a2.m2828i1(m3004e);
                    c1345a = c1345a2;
                    if (interfaceC1418y != abstractC7737p2) {
                        InterfaceC1393l0 interfaceC1393l0 = c1345a2.f4872P;
                        c1345a = c1345a2;
                        if (interfaceC1393l0 != null) {
                            interfaceC1393l0.invalidate();
                            c1345a = c1345a2;
                        }
                    }
                } else {
                    C1345A c1345a3 = new C1345A(c1351g, m3004e);
                    abstractC7737p2.mo3092x0(c1345a3);
                    c1345a = c1345a3;
                }
                abstractC1383g0.f4876z = c1345a;
                c1345a.f4875y = abstractC1383g0;
                abstractC1383g0 = c1345a;
            } else {
                abstractC7737p2.mo3092x0(abstractC1383g0);
            }
            abstractC7737p2 = abstractC7737p2.f31629q;
        }
        C1351G m2879s = c1351g.m2879s();
        abstractC1383g0.f4876z = m2879s != null ? (C1410u) m2879s.f4651J.f4808c : null;
        this.f4809d = abstractC1383g0;
    }

    public String toString() {
        switch (this.f4806a) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                AbstractC7737p abstractC7737p = (AbstractC7737p) this.f4811f;
                C1411u0 c1411u0 = (C1411u0) this.f4810e;
                if (abstractC7737p == c1411u0) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (abstractC7737p != null && abstractC7737p != c1411u0) {
                            sb.append(String.valueOf(abstractC7737p));
                            if (abstractC7737p.f31630r == c1411u0) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                abstractC7737p = abstractC7737p.f31630r;
                            }
                        }
                    }
                }
                String sb2 = sb.toString();
                AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public C1373b0(C10811B c10811b) {
        this.f4806a = 1;
        this.f4807b = c10811b;
        this.f4808c = new ArrayList();
        this.f4809d = new ArrayList();
        this.f4810e = new ArrayList();
        this.f4812g = new ArrayList();
        this.f4813h = new C10837q();
        this.f4814i = new C10837q();
    }
}
