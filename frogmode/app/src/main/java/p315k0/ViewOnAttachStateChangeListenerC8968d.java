package p315k0;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.InterfaceC6211e;
import androidx.lifecycle.InterfaceC6230w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p009B0.AbstractC0289f;
import p028D1.RunnableC0550v;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p070I0.AbstractC1558M;
import p070I0.AbstractC1577W;
import p070I0.C1593c1;
import p070I0.C1633q;
import p070I0.C1660z;
import p096L0.AbstractC2775b;
import p096L0.AbstractC2776c;
import p096L0.AbstractC2777d;
import p096L0.C2774a;
import p096L0.C2778e;
import p096L0.C2783j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p121O0.AbstractC3222j;
import p121O0.C3213a;
import p121O0.C3220h;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p129P.AbstractC3488b;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3625f;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6460o;
import p244c1.InterfaceC6447b;
import p304j$.util.Objects;
import p313j7.C8944b;
import p313j7.C8947e;
import p350o0.C10334d;
import p384s.AbstractC10830j;
import p384s.C10826f;
import p384s.C10838r;
import p384s.C10839s;

/* renamed from: k0.d */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC8968d implements InterfaceC6211e, View.OnAttachStateChangeListener {

    /* renamed from: A */
    public C1593c1 f37532A;

    /* renamed from: B */
    public boolean f37533B;

    /* renamed from: C */
    public final RunnableC0550v f37534C;

    /* renamed from: m */
    public final C1660z f37535m;

    /* renamed from: n */
    public final C1633q f37536n;

    /* renamed from: o */
    public C2778e f37537o;

    /* renamed from: p */
    public final C10838r f37538p = new C10838r();

    /* renamed from: q */
    public final C10839s f37539q = new C10839s();

    /* renamed from: r */
    public final long f37540r = 100;

    /* renamed from: s */
    public int f37541s = 1;

    /* renamed from: t */
    public boolean f37542t = true;

    /* renamed from: u */
    public final C10826f f37543u = new C10826f(0);

    /* renamed from: v */
    public final C8947e f37544v = AbstractC3488b.m6384a(1, 6, null);

    /* renamed from: w */
    public final Handler f37545w = new Handler(Looper.getMainLooper());

    /* renamed from: x */
    public C10838r f37546x;

    /* renamed from: y */
    public long f37547y;

    /* renamed from: z */
    public final C10838r f37548z;

    public ViewOnAttachStateChangeListenerC8968d(C1660z c1660z, C1633q c1633q) {
        this.f37535m = c1660z;
        this.f37536n = c1633q;
        C10838r c10838r = AbstractC10830j.f46053a;
        AbstractC5444k.m9026f(c10838r, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f37546x = c10838r;
        this.f37548z = new C10838r();
        C3228p m5629a = c1660z.getSemanticsOwner().m5629a();
        AbstractC5444k.m9026f(c10838r, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f37532A = new C1593c1(m5629a, c10838r);
        this.f37534C = new RunnableC0550v(10, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r6, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:12:0x002a, B:13:0x004f, B:18:0x005c, B:20:0x0064, B:22:0x006d, B:23:0x0070, B:25:0x0074, B:26:0x007d, B:34:0x003d), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008e -> B:13:0x004f). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14992a(AbstractC3097c abstractC3097c) {
        C8967c c8967c;
        Object obj;
        EnumC2975a enumC2975a;
        int i8;
        ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d;
        C8944b c8944b;
        try {
            if (abstractC3097c instanceof C8967c) {
                c8967c = (C8967c) abstractC3097c;
                int i9 = c8967c.f37531t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c8967c.f37531t = i9 - Integer.MIN_VALUE;
                    obj = c8967c.f37529r;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c8967c.f37531t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        try {
                            C8947e c8947e = this.f37544v;
                            c8947e.getClass();
                            c8944b = new C8944b(c8947e);
                            viewOnAttachStateChangeListenerC8968d = this;
                        } catch (Throwable th) {
                            th = th;
                            viewOnAttachStateChangeListenerC8968d = this;
                            viewOnAttachStateChangeListenerC8968d.f37543u.clear();
                            throw th;
                        }
                    } else if (i8 == 1) {
                        c8944b = c8967c.f37528q;
                        viewOnAttachStateChangeListenerC8968d = c8967c.f37527p;
                        AbstractC4759u.m7881Y(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            viewOnAttachStateChangeListenerC8968d.f37543u.clear();
                            return C0900B.f3255a;
                        }
                        c8944b.m14913c();
                        if (viewOnAttachStateChangeListenerC8968d.m14994f()) {
                            viewOnAttachStateChangeListenerC8968d.m14995g();
                        }
                        if (!viewOnAttachStateChangeListenerC8968d.f37533B) {
                            viewOnAttachStateChangeListenerC8968d.f37533B = true;
                            viewOnAttachStateChangeListenerC8968d.f37545w.post(viewOnAttachStateChangeListenerC8968d.f37534C);
                        }
                        viewOnAttachStateChangeListenerC8968d.f37543u.clear();
                        long j8 = viewOnAttachStateChangeListenerC8968d.f37540r;
                        c8967c.f37527p = viewOnAttachStateChangeListenerC8968d;
                        c8967c.f37528q = c8944b;
                        c8967c.f37531t = 2;
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8944b = c8967c.f37528q;
                        viewOnAttachStateChangeListenerC8968d = c8967c.f37527p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    c8967c.f37527p = viewOnAttachStateChangeListenerC8968d;
                    c8967c.f37528q = c8944b;
                    c8967c.f37531t = 1;
                    obj = c8944b.m14912b(c8967c);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i8 != 0) {
            }
            c8967c.f37527p = viewOnAttachStateChangeListenerC8968d;
            c8967c.f37528q = c8944b;
            c8967c.f37531t = 1;
            obj = c8944b.m14912b(c8967c);
            if (obj == enumC2975a) {
            }
            if (!((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c8967c = new C8967c(this, abstractC3097c);
        obj = c8967c.f37529r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c8967c.f37531t;
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: b */
    public final void mo1348b(InterfaceC6230w interfaceC6230w) {
        AbstractC5444k.m9028h(interfaceC6230w, "owner");
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: c */
    public final /* synthetic */ void mo1349c(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: d */
    public final C10838r m14993d() {
        if (this.f37542t) {
            this.f37542t = false;
            this.f37546x = AbstractC1577W.m3488s(this.f37535m.getSemanticsOwner());
            this.f37547y = System.currentTimeMillis();
        }
        return this.f37546x;
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: e */
    public final /* synthetic */ void mo1350e(InterfaceC6230w interfaceC6230w) {
        AbstractC5147m.m8432c(interfaceC6230w);
    }

    /* renamed from: f */
    public final boolean m14994f() {
        return this.f37537o != null;
    }

    /* renamed from: g */
    public final void m14995g() {
        long j8;
        long j9;
        char c6;
        long j10;
        C2778e c2778e = this.f37537o;
        if (c2778e != null && Build.VERSION.SDK_INT >= 29) {
            C10838r c10838r = this.f37538p;
            int i8 = c10838r.f46080e;
            Object obj = c2778e.f9825a;
            String str = "TREAT_AS_VIEW_TREE_APPEARED";
            long j11 = -9187201950435737472L;
            View view = c2778e.f9826b;
            if (i8 != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = c10838r.f46078c;
                j9 = 255;
                long[] jArr = c10838r.f46076a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    c6 = 7;
                    while (true) {
                        long j12 = jArr[i9];
                        if ((((~j12) << 7) & j12 & j11) != j11) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            int i11 = 0;
                            while (i11 < i10) {
                                if ((j12 & 255) < 128) {
                                    j10 = j11;
                                    arrayList.add((C2783j) objArr[(i9 << 3) + i11]);
                                } else {
                                    j10 = j11;
                                }
                                j12 >>= 8;
                                i11++;
                                j11 = j10;
                            }
                            j8 = j11;
                            if (i10 != 8) {
                                break;
                            }
                        } else {
                            j8 = j11;
                        }
                        if (i9 == length) {
                            break;
                        }
                        i9++;
                        j11 = j8;
                    }
                } else {
                    j8 = -9187201950435737472L;
                    c6 = 7;
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList2.add(((C2783j) arrayList.get(i12)).m5093h());
                }
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 34) {
                    AbstractC2777d.m5074a(AbstractC0289f.m658g(obj), arrayList2);
                } else if (i13 >= 29) {
                    ViewStructure m5069b = AbstractC2776c.m5069b(AbstractC0289f.m658g(obj), view);
                    AbstractC2775b.m5067a(m5069b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    AbstractC2776c.m5071d(AbstractC0289f.m658g(obj), m5069b);
                    for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                        AbstractC2776c.m5071d(AbstractC0289f.m658g(obj), AbstractC1558M.m3343k(arrayList2.get(i14)));
                    }
                    ViewStructure m5069b2 = AbstractC2776c.m5069b(AbstractC0289f.m658g(obj), view);
                    str = "TREAT_AS_VIEW_TREE_APPEARED";
                    AbstractC2775b.m5067a(m5069b2).putBoolean(str, true);
                    AbstractC2776c.m5071d(AbstractC0289f.m658g(obj), m5069b2);
                    c10838r.m17419a();
                }
                str = "TREAT_AS_VIEW_TREE_APPEARED";
                c10838r.m17419a();
            } else {
                j8 = -9187201950435737472L;
                j9 = 255;
                c6 = 7;
            }
            C10839s c10839s = this.f37539q;
            if (c10839s.f46085d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = c10839s.f46083b;
                long[] jArr2 = c10839s.f46082a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j13 = jArr2[i15];
                        if ((((~j13) << c6) & j13 & j8) != j8) {
                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                            for (int i17 = 0; i17 < i16; i17++) {
                                if ((j13 & j9) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i15 << 3) + i17]));
                                }
                                j13 >>= 8;
                            }
                            if (i16 != 8) {
                                break;
                            }
                        }
                        if (i15 == length2) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i18)).intValue()));
                }
                long[] m2333s1 = AbstractC1147p.m2333s1(arrayList4);
                int i19 = Build.VERSION.SDK_INT;
                if (i19 >= 34) {
                    ContentCaptureSession m658g = AbstractC0289f.m658g(obj);
                    C2774a m9602v = AbstractC5779a.m9602v(view);
                    Objects.requireNonNull(m9602v);
                    AbstractC2776c.m5073f(m658g, m9602v.m5066a(), m2333s1);
                } else if (i19 >= 29) {
                    ViewStructure m5069b3 = AbstractC2776c.m5069b(AbstractC0289f.m658g(obj), view);
                    AbstractC2775b.m5067a(m5069b3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    AbstractC2776c.m5071d(AbstractC0289f.m658g(obj), m5069b3);
                    ContentCaptureSession m658g2 = AbstractC0289f.m658g(obj);
                    C2774a m9602v2 = AbstractC5779a.m9602v(view);
                    Objects.requireNonNull(m9602v2);
                    AbstractC2776c.m5073f(m658g2, m9602v2.m5066a(), m2333s1);
                    ViewStructure m5069b4 = AbstractC2776c.m5069b(AbstractC0289f.m658g(obj), view);
                    AbstractC2775b.m5067a(m5069b4).putBoolean(str, true);
                    AbstractC2776c.m5071d(AbstractC0289f.m658g(obj), m5069b4);
                }
                c10839s.m17429b();
            }
        }
    }

    /* renamed from: h */
    public final void m14996h(C3228p c3228p, C1593c1 c1593c1) {
        List m5614h = C3228p.m5614h(c3228p, 4);
        int size = m5614h.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3228p c3228p2 = (C3228p) m5614h.get(i8);
            if (m14993d().m17420b(c3228p2.f11634g) && !c1593c1.f5621b.m17430c(c3228p2.f11634g)) {
                m14999l(c3228p2);
            }
        }
        C10838r c10838r = this.f37548z;
        int[] iArr = c10838r.f46077b;
        long[] jArr = c10838r.f46076a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j8 = jArr[i9];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j8) < 128) {
                            int i12 = iArr[(i9 << 3) + i11];
                            if (!m14993d().m17420b(i12)) {
                                C10838r c10838r2 = this.f37538p;
                                if (c10838r2.m17421c(i12)) {
                                    c10838r2.m17426h(i12);
                                } else {
                                    this.f37539q.m17428a(i12);
                                }
                            }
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
        for (int i13 = 0; i13 < size2; i13++) {
            C3228p c3228p3 = (C3228p) m5614h2.get(i13);
            if (m14993d().m17420b(c3228p3.f11634g)) {
                int i14 = c3228p3.f11634g;
                if (c10838r.m17420b(i14)) {
                    Object m17424f = c10838r.m17424f(i14);
                    if (m17424f == null) {
                        AbstractC5779a.m9578V("node not present in pruned tree before this change");
                        throw null;
                    }
                    m14996h(c3228p3, (C1593c1) m17424f);
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: j */
    public final void m14997j(int i8, String str) {
        C2778e c2778e;
        AutofillId autofillId;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29 && (c2778e = this.f37537o) != null) {
            long j8 = i8;
            Object obj = c2778e.f9825a;
            if (i9 >= 29) {
                ContentCaptureSession m658g = AbstractC0289f.m658g(obj);
                C2774a m9602v = AbstractC5779a.m9602v(c2778e.f9826b);
                Objects.requireNonNull(m9602v);
                autofillId = AbstractC2776c.m5068a(m658g, m9602v.m5066a(), j8);
            } else {
                autofillId = null;
            }
            if (autofillId == null) {
                AbstractC5779a.m9578V("Invalid content capture ID");
                throw null;
            }
            if (i9 >= 29) {
                AbstractC2776c.m5072e(AbstractC0289f.m658g(obj), autofillId, str);
            }
        }
    }

    /* renamed from: k */
    public final void m14998k(C3228p c3228p, C1593c1 c1593c1) {
        C10839s c10839s = new C10839s();
        List m5614h = C3228p.m5614h(c3228p, 4);
        int size = m5614h.size();
        int i8 = 0;
        while (true) {
            C0900B c0900b = C0900B.f3255a;
            C8947e c8947e = this.f37544v;
            C10826f c10826f = this.f37543u;
            C1351G c1351g = c3228p.f11630c;
            if (i8 >= size) {
                C10839s c10839s2 = c1593c1.f5621b;
                int[] iArr = c10839s2.f46083b;
                long[] jArr = c10839s2.f46082a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j8 = jArr[i9];
                        int[] iArr2 = iArr;
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j8 & 255) < 128 && !c10839s.m17430c(iArr2[(i9 << 3) + i11])) {
                                    if (c10826f.add(c1351g)) {
                                        c8947e.mo14943s(c0900b);
                                        return;
                                    }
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
                        }
                        i9++;
                        iArr = iArr2;
                    }
                }
                List m5614h2 = C3228p.m5614h(c3228p, 4);
                int size2 = m5614h2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    C3228p c3228p2 = (C3228p) m5614h2.get(i12);
                    if (m14993d().m17420b(c3228p2.f11634g)) {
                        Object m17424f = this.f37548z.m17424f(c3228p2.f11634g);
                        if (m17424f == null) {
                            AbstractC5779a.m9578V("node not present in pruned tree before this change");
                            throw null;
                        }
                        m14998k(c3228p2, (C1593c1) m17424f);
                    }
                }
                return;
            }
            C3228p c3228p3 = (C3228p) m5614h.get(i8);
            if (m14993d().m17420b(c3228p3.f11634g)) {
                C10839s c10839s3 = c1593c1.f5621b;
                int i13 = c3228p3.f11634g;
                if (!c10839s3.m17430c(i13)) {
                    if (c10826f.add(c1351g)) {
                        c8947e.mo14943s(c0900b);
                        return;
                    }
                    return;
                }
                c10839s.m17428a(i13);
            }
            i8++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x021c, code lost:
    
        if (((r2 & ((~r2) << 6)) & (-9187201950435737472L)) == 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x021e, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
    
        if (r2 == null) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14999l(C3228p c3228p) {
        InterfaceC5042c interfaceC5042c;
        int i8;
        int i9;
        C2774a m9602v;
        AutofillId m5066a;
        AbstractC1383g0 m5617c;
        String m3481A;
        InterfaceC5042c interfaceC5042c2;
        if (m14994f()) {
            C3223k c3223k = c3228p.f11631d;
            C3235w c3235w = C3231s.f11678w;
            LinkedHashMap linkedHashMap = c3223k.f11622m;
            Object obj = linkedHashMap.get(c3235w);
            if (obj == null) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            int i10 = 1;
            if (this.f37541s == 1 && AbstractC5444k.m9023c(bool, Boolean.TRUE)) {
                Object obj2 = linkedHashMap.get(AbstractC3222j.f11606k);
                if (obj2 == null) {
                    obj2 = null;
                }
                C3213a c3213a = (C3213a) obj2;
                if (c3213a != null && (interfaceC5042c2 = (InterfaceC5042c) c3213a.f11579b) != null) {
                }
            } else if (this.f37541s == 2 && AbstractC5444k.m9023c(bool, Boolean.FALSE)) {
                Object obj3 = linkedHashMap.get(AbstractC3222j.f11606k);
                if (obj3 == null) {
                    obj3 = null;
                }
                C3213a c3213a2 = (C3213a) obj3;
                if (c3213a2 != null && (interfaceC5042c = (InterfaceC5042c) c3213a2.f11579b) != null) {
                }
            }
            C2778e c2778e = this.f37537o;
            int i11 = c3228p.f11634g;
            if (c2778e != null && (i9 = Build.VERSION.SDK_INT) >= 29 && (m9602v = AbstractC5779a.m9602v(this.f37535m)) != null) {
                C3228p m5623j = c3228p.m5623j();
                Object obj4 = c2778e.f9825a;
                if (m5623j != null) {
                    long j8 = m5623j.f11634g;
                    if (i9 >= 29) {
                        ContentCaptureSession m658g = AbstractC0289f.m658g(obj4);
                        C2774a m9602v2 = AbstractC5779a.m9602v(c2778e.f9826b);
                        Objects.requireNonNull(m9602v2);
                        m5066a = AbstractC2776c.m5068a(m658g, m9602v2.m5066a(), j8);
                    } else {
                        m5066a = null;
                    }
                } else {
                    m5066a = m9602v.m5066a();
                }
                C2783j m5085i = i9 >= 29 ? C2783j.m5085i(AbstractC2776c.m5070c(AbstractC0289f.m658g(obj4), m5066a, i11)) : 0;
                if (m5085i != 0) {
                    C3235w c3235w2 = C3231s.f11651C;
                    C3223k c3223k2 = c3228p.f11631d;
                    LinkedHashMap linkedHashMap2 = c3223k2.f11622m;
                    if (!linkedHashMap2.containsKey(c3235w2)) {
                        Bundle m5086a = m5085i.m5086a();
                        if (m5086a != null) {
                            m5086a.putLong("android.view.contentcapture.EventTimestamp", this.f37547y);
                        }
                        Object obj5 = linkedHashMap2.get(C3231s.f11675t);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        String str = (String) obj5;
                        if (str != null) {
                            m5085i.m5090e(i11, str);
                        }
                        Object obj6 = linkedHashMap2.get(C3231s.f11676u);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        List list = (List) obj6;
                        if (list != null) {
                            m5085i.m5087b("android.widget.TextView");
                            m5085i.m5091f(AbstractC3488b.m6361B(list, "\n", null, 62));
                        }
                        Object obj7 = linkedHashMap2.get(C3231s.f11679x);
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        C3625f c3625f = (C3625f) obj7;
                        if (c3625f != null) {
                            m5085i.m5087b("android.widget.EditText");
                            m5085i.m5091f(c3625f);
                        }
                        Object obj8 = linkedHashMap2.get(C3231s.f11656a);
                        if (obj8 == null) {
                            obj8 = null;
                        }
                        List list2 = (List) obj8;
                        if (list2 != null) {
                            m5085i.m5088c(AbstractC3488b.m6361B(list2, "\n", null, 62));
                        }
                        Object obj9 = linkedHashMap2.get(C3231s.f11674s);
                        if (obj9 == null) {
                            obj9 = null;
                        }
                        C3220h c3220h = (C3220h) obj9;
                        if (c3220h != null && (m3481A = AbstractC1577W.m3481A(c3220h.f11591a)) != null) {
                            m5085i.m5087b(m3481A);
                        }
                        C3613I m3490u = AbstractC1577W.m3490u(c3223k2);
                        if (m3490u != null) {
                            C3612H c3612h = m3490u.f13105a;
                            float m11153c = C6460o.m11153c(c3612h.f13096b.f13123a.f13073b);
                            InterfaceC6447b interfaceC6447b = c3612h.f13101g;
                            m5085i.m5092g(interfaceC6447b.mo625p() * interfaceC6447b.mo615b() * m11153c);
                        }
                        C3228p m5623j2 = c3228p.m5623j();
                        C10334d c10334d = C10334d.f44134e;
                        if (m5623j2 != null && (m5617c = c3228p.m5617c()) != null) {
                            r4 = m5617c.mo2825K0().f31637y ? m5617c : null;
                            if (r4 != null) {
                                c10334d = AbstractC1382g.m3014o(m5623j2.f11628a, 8).mo2082A(r4, true);
                            }
                        }
                        m5085i.m5089d((int) c10334d.f44135a, (int) c10334d.f44136b, (int) c10334d.m16543d(), (int) c10334d.m16542c());
                        r4 = m5085i;
                    }
                }
            }
            if (r4 != null) {
                C10839s c10839s = this.f37539q;
                if (c10839s.m17430c(i11)) {
                    int i12 = (-862048943) * i11;
                    int i13 = i12 ^ (i12 << 16);
                    int i14 = i13 & 127;
                    int i15 = c10839s.f46084c;
                    int i16 = (i13 >>> 7) & i15;
                    int i17 = 0;
                    loop0: while (true) {
                        long[] jArr = c10839s.f46082a;
                        int i18 = i16 >> 3;
                        int i19 = (i16 & 7) << 3;
                        long j9 = (((-i19) >> 63) & (jArr[i18 + i10] << (64 - i19))) | (jArr[i18] >>> i19);
                        long j10 = (i14 * 72340172838076673L) ^ j9;
                        long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L);
                        while (true) {
                            if (j11 == 0) {
                                break;
                            }
                            i8 = ((Long.numberOfTrailingZeros(j11) >> 3) + i16) & i15;
                            if (c10839s.f46083b[i8] == i11) {
                                break loop0;
                            } else {
                                j11 &= j11 - 1;
                            }
                        }
                        i17 += 8;
                        i16 = (i16 + i17) & i15;
                        i10 = 1;
                    }
                    if (i8 >= 0) {
                        c10839s.m17433f(i8);
                    }
                } else {
                    this.f37538p.m17427i(i11, r4);
                }
            }
            List m5614h = C3228p.m5614h(c3228p, 4);
            int size = m5614h.size();
            for (int i20 = 0; i20 < size; i20++) {
                m14999l((C3228p) m5614h.get(i20));
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: m */
    public final /* synthetic */ void mo1351m(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: n */
    public final void m15000n(C3228p c3228p) {
        if (m14994f()) {
            int i8 = c3228p.f11634g;
            C10838r c10838r = this.f37538p;
            if (c10838r.m17421c(i8)) {
                c10838r.m17426h(i8);
            } else {
                this.f37539q.m17428a(i8);
            }
            List m5614h = C3228p.m5614h(c3228p, 4);
            int size = m5614h.size();
            for (int i9 = 0; i9 < size; i9++) {
                m15000n((C3228p) m5614h.get(i9));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f37545w.removeCallbacks(this.f37534C);
        this.f37537o = null;
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: q */
    public final void mo1352q(InterfaceC6230w interfaceC6230w) {
        this.f37537o = (C2778e) this.f37536n.mo15a();
        m14999l(this.f37535m.getSemanticsOwner().m5629a());
        m14995g();
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: t */
    public final void mo1353t(InterfaceC6230w interfaceC6230w) {
        m15000n(this.f37535m.getSemanticsOwner().m5629a());
        m14995g();
        this.f37537o = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
