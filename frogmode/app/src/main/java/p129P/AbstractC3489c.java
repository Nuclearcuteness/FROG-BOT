package p129P;

import android.database.Cursor;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC6230w;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.anilili.data.model.EpisodeItem;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import p000A.C0013n;
import p003A2.C0044M;
import p004A3.C0109A;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0247o0;
import p008B.C0265x0;
import p028D1.RunnableC0550v;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p047F3.C1079r;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1126H;
import p050F6.C1127I;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p078J.AbstractC1863j;
import p091K4.C1995A1;
import p091K4.C2294V9;
import p093K6.InterfaceC2723j;
import p100L4.EnumC2938t;
import p100L4.EnumC2941u;
import p102L6.EnumC2975a;
import p109M4.C3019O;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p121O0.AbstractC3225m;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3513d;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3617M;
import p137Q0.C3640u;
import p141Q4.AbstractC3673N;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3689m;
import p141Q4.AbstractC3692p;
import p141Q4.C3661B;
import p141Q4.C3679c;
import p141Q4.C3681e;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p141Q4.C3702z;
import p146R0.AbstractC3722B;
import p146R0.C3748z;
import p150R4.AbstractC3780G1;
import p150R4.C3869c1;
import p150R4.C3922n;
import p150R4.C3934p1;
import p150R4.C3938q0;
import p150R4.C3939q1;
import p150R4.C3954t1;
import p150R4.C3969w1;
import p150R4.C3984z1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p162T.C4370i0;
import p163T0.AbstractC4462d;
import p166T3.AbstractC4497M;
import p166T3.C4486B;
import p166T3.C4500a;
import p166T3.C4503d;
import p166T3.C4508i;
import p174U3.AbstractC4759u;
import p174U3.C4754p;
import p174U3.InterfaceC4745g;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.InterfaceC5437d;
import p222a.AbstractC5852a;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p244c1.C6460o;
import p247c4.AbstractC6513v;
import p247c4.C6505n;
import p247c4.C6510s;
import p247c4.C6516y;
import p249c7.InterfaceC6563b;
import p251d.C6789M;
import p251d.InterfaceC6788L;
import p260e.AbstractC6921i;
import p260e.C6916d;
import p260e.C6917e;
import p260e.C6918f;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p268f0.AbstractC7071m;
import p268f0.AbstractC7073o;
import p268f0.C7059a;
import p268f0.C7060b;
import p268f0.InterfaceC7069k;
import p279g2.C7417T;
import p287h1.C7534h;
import p287h1.C7537k;
import p287h1.C7539m;
import p287h1.InterfaceC7535i;
import p293h7.AbstractC7635F;
import p293h7.C7625A;
import p293h7.C7691l;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7692l0;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p313j7.C8958p;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: P.c */
/* loaded from: classes.dex */
public abstract class AbstractC3489c {

    /* renamed from: a */
    public static C11428g f12668a;

    /* renamed from: b */
    public static C11428g f12669b;

    /* renamed from: c */
    public static C11428g f12670c;

    /* renamed from: d */
    public static C11428g f12671d;

    /* renamed from: A */
    public static final void m6421A(WorkDatabase workDatabase, C4500a c4500a, C4754p c4754p) {
        int i8;
        AbstractC5444k.m9028h(workDatabase, "workDatabase");
        AbstractC5444k.m9028h(c4500a, "configuration");
        AbstractC5444k.m9028h(c4754p, "continuation");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        ArrayList m2348k0 = AbstractC1148q.m2348k0(c4754p);
        int i9 = 0;
        while (!m2348k0.isEmpty()) {
            List list = ((C4754p) AbstractC1154w.m2359B0(m2348k0)).f18807h;
            AbstractC5444k.m9027g(list, "current.work");
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i8 = 0;
            } else {
                Iterator it = list2.iterator();
                i8 = 0;
                while (it.hasNext()) {
                    if (((AbstractC4497M) it.next()).f17413b.f26283j.m7557a() && (i8 = i8 + 1) < 0) {
                        AbstractC1148q.m2352o0();
                        throw null;
                    }
                }
            }
            i9 += i8;
        }
        if (i9 == 0) {
            return;
        }
        C6516y mo10831v = workDatabase.mo10831v();
        mo10831v.getClass();
        C1079r m2161c = C1079r.m2161c(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = mo10831v.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            int i10 = m19516K.moveToFirst() ? m19516K.getInt(0) : 0;
            m19516K.close();
            m2161c.m2167i();
            int i11 = i10 + i9;
            int i12 = c4500a.f17427j;
            if (i11 > i12) {
                throw new IllegalArgumentException(AbstractC0203L.m514o(AbstractC0203L.m517r(i12, i10, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: "), i9, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
            }
        } catch (Throwable th) {
            m19516K.close();
            m2161c.m2167i();
            throw th;
        }
    }

    /* renamed from: B */
    public static void m6422B(int i8, int i9) {
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* renamed from: C */
    public static void m6423C(C7417T c7417t) {
        c7417t.getClass();
    }

    /* renamed from: D */
    public static void m6424D(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: E */
    public static void m6425E(Object obj, boolean z8) {
        if (!z8) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: F */
    public static void m6426F(boolean z8) {
        if (!z8) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: G */
    public static void m6427G(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: H */
    public static void m6428H(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: I */
    public static final long m6429I(int i8, long j8) {
        int i9 = C3616L.f13120c;
        int i10 = (int) (j8 >> 32);
        int m6301E = AbstractC3487a.m6301E(i10, 0, i8);
        int i11 = (int) (4294967295L & j8);
        int m6301E2 = AbstractC3487a.m6301E(i11, 0, i8);
        return (m6301E == i10 && m6301E2 == i11) ? j8 : m6471m(m6301E, m6301E2);
    }

    /* renamed from: J */
    public static final long m6430J(long j8, long j9) {
        return AbstractC3487a.m6332g(AbstractC3487a.m6301E((int) (j9 >> 32), C6446a.m11063j(j8), C6446a.m11061h(j8)), AbstractC3487a.m6301E((int) (j9 & 4294967295L), C6446a.m11062i(j8), C6446a.m11060g(j8)));
    }

    /* renamed from: K */
    public static final long m6431K(long j8, long j9) {
        return m6449b(AbstractC3487a.m6301E(C6446a.m11063j(j9), C6446a.m11063j(j8), C6446a.m11061h(j8)), AbstractC3487a.m6301E(C6446a.m11061h(j9), C6446a.m11063j(j8), C6446a.m11061h(j8)), AbstractC3487a.m6301E(C6446a.m11062i(j9), C6446a.m11062i(j8), C6446a.m11060g(j8)), AbstractC3487a.m6301E(C6446a.m11060g(j9), C6446a.m11062i(j8), C6446a.m11060g(j8)));
    }

    /* renamed from: L */
    public static final int m6432L(int i8, long j8) {
        return AbstractC3487a.m6301E(i8, C6446a.m11062i(j8), C6446a.m11060g(j8));
    }

    /* renamed from: M */
    public static final int m6433M(int i8, long j8) {
        return AbstractC3487a.m6301E(i8, C6446a.m11063j(j8), C6446a.m11061h(j8));
    }

    /* renamed from: N */
    public static final long m6434N(int i8, int i9, int i10, int i11) {
        int i12 = i11 == Integer.MAX_VALUE ? i10 : i11;
        int m6484u = m6484u(i12);
        int i13 = i9 == Integer.MAX_VALUE ? i8 : i9;
        int m6484u2 = m6484u(i13);
        if (m6484u + m6484u2 > 31) {
            throw new IllegalArgumentException(AbstractC0203L.m510k(i13, i12, "Can't represent a width of ", " and height of ", " in Constraints"));
        }
        int i14 = i9 + 1;
        int i15 = i14 & (~(i14 >> 31));
        int i16 = i11 + 1;
        int i17 = i16 & (~(i16 >> 31));
        int i18 = 0;
        if (m6484u2 != 13) {
            if (m6484u2 == 18) {
                i18 = 3;
            } else if (m6484u2 == 15) {
                i18 = 1;
            } else if (m6484u2 == 16) {
                i18 = 2;
            }
        }
        int i19 = (((i18 & 2) >> 1) * 3) + ((i18 & 1) << 1);
        return (i15 << 33) | i18 | (i8 << 2) | (i10 << (i19 + 15)) | (i17 << (i19 + 46));
    }

    /* renamed from: O */
    public static ArrayList m6435O(List list) {
        AbstractC5444k.m9028h(list, "episodes");
        ArrayList m2293E0 = AbstractC1147p.m2293E0(list, 100);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2293E0, 10));
        int size = m2293E0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2293E0.get(i8);
            i8++;
            List list2 = (List) obj;
            String displayNumber = ((EpisodeItem) AbstractC1147p.m2299K0(list2)).getDisplayNumber();
            String displayNumber2 = ((EpisodeItem) AbstractC1147p.m2307S0(list2)).getDisplayNumber();
            if (!AbstractC5444k.m9023c(displayNumber, displayNumber2)) {
                displayNumber = AbstractC5147m.m8428G(displayNumber, " – ", displayNumber2);
            }
            arrayList.add(new C3934p1(displayNumber, list2));
        }
        return arrayList;
    }

    /* renamed from: P */
    public static final C7537k m6436P(Executor executor, String str, InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(executor, "<this>");
        return m6443W(new C0044M(executor, str, interfaceC5040a, 2));
    }

    /* renamed from: Q */
    public static final float m6437Q(float f8) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f8) & 8589934591L) / 3)) + 709952852);
        float f9 = intBitsToFloat - ((intBitsToFloat - (f8 / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f9 - ((f9 - (f8 / (f9 * f9))) * 0.33333334f);
    }

    /* renamed from: R */
    public static final List m6438R(String str, List list) {
        String distinctTitle;
        AbstractC5444k.m9028h(list, "episodes");
        AbstractC5444k.m9028h(str, "query");
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (obj.length() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            EpisodeItem episodeItem = (EpisodeItem) obj2;
            AbstractC5444k.m9028h(episodeItem, "episode");
            String obj3 = AbstractC7049p.m12333E1(obj).toString();
            if (obj3.length() == 0 || AbstractC7056w.m12391I0(episodeItem.getDisplayNumber(), obj3, true) || ((distinctTitle = episodeItem.getDistinctTitle()) != null && AbstractC7049p.m12340O0(distinctTitle, obj3, true))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj4 = arrayList.get(i8);
            i8++;
            if (AbstractC7056w.m12391I0(((EpisodeItem) obj4).getDisplayNumber(), obj, true)) {
                arrayList2.add(obj4);
            } else {
                arrayList3.add(obj4);
            }
        }
        return AbstractC1147p.m2317c1(arrayList2, arrayList3);
    }

    /* renamed from: S */
    public static final String m6439S(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* renamed from: T */
    public static final float m6440T(Layout layout, int i8, Paint paint) {
        float abs;
        float width;
        float lineLeft = layout.getLineLeft(i8);
        C3748z c3748z = AbstractC3722B.f13518a;
        if (layout.getEllipsisCount(i8) <= 0 || layout.getParagraphDirection(i8) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i8) + layout.getLineStart(i8)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i8);
        if ((paragraphAlignment == null ? -1 : AbstractC4462d.f17266a[paragraphAlignment.ordinal()]) == 1) {
            abs = Math.abs(lineLeft);
            width = (layout.getWidth() - measureText) / 2.0f;
        } else {
            abs = Math.abs(lineLeft);
            width = layout.getWidth() - measureText;
        }
        return width + abs;
    }

    /* renamed from: U */
    public static final float m6441U(Layout layout, int i8, Paint paint) {
        float width;
        float width2;
        C3748z c3748z = AbstractC3722B.f13518a;
        if (layout.getEllipsisCount(i8) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i8) != -1 || layout.getWidth() >= layout.getLineRight(i8)) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getLineRight(i8) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i8) + layout.getLineStart(i8)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i8);
        if ((paragraphAlignment != null ? AbstractC4462d.f17266a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i8);
            width2 = (layout.getWidth() - measureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i8);
            width2 = layout.getWidth() - measureText;
        }
        return width - width2;
    }

    /* renamed from: V */
    public static final C11428g m6442V() {
        C11428g c11428g = f12668a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(16.5f, 3.0f);
        m504e.m8407k(-1.74f, 0.0f, -3.41f, 0.81f, -4.5f, 2.09f);
        m504e.m8406j(10.91f, 3.81f, 9.24f, 3.0f, 7.5f, 3.0f);
        m504e.m8406j(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
        m504e.m8407k(0.0f, 3.78f, 3.4f, 6.86f, 8.55f, 11.54f);
        m504e.m8411o(12.0f, 21.35f);
        m504e.m8412p(1.45f, -1.32f);
        m504e.m8406j(18.6f, 15.36f, 22.0f, 12.28f, 22.0f, 8.5f);
        m504e.m8406j(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
        m504e.m8405i();
        m504e.m8413q(12.1f, 18.55f);
        m504e.m8412p(-0.1f, 0.1f);
        m504e.m8412p(-0.1f, -0.1f);
        m504e.m8406j(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        m504e.m8406j(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        m504e.m8407k(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        m504e.m8410n(1.87f);
        m504e.m8406j(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        m504e.m8407k(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        m504e.m8407k(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12668a = m18651b;
        return m18651b;
    }

    /* renamed from: W */
    public static C7537k m6443W(InterfaceC7535i interfaceC7535i) {
        C7534h c7534h = new C7534h();
        c7534h.f31022c = new C7539m();
        C7537k c7537k = new C7537k(c7534h);
        c7534h.f31021b = c7537k;
        c7534h.f31020a = interfaceC7535i.getClass();
        try {
            Object mo91h = interfaceC7535i.mo91h(c7534h);
            if (mo91h != null) {
                c7534h.f31020a = mo91h;
                return c7537k;
            }
        } catch (Exception e3) {
            c7537k.f31026n.mo13048i(e3);
        }
        return c7537k;
    }

    /* renamed from: X */
    public static final Class m6444X(InterfaceC6563b interfaceC6563b) {
        AbstractC5444k.m9028h(interfaceC6563b, "<this>");
        Class mo9015a = ((InterfaceC5437d) interfaceC6563b).mo9015a();
        AbstractC5444k.m9026f(mo9015a, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return mo9015a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: Y */
    public static final Class m6445Y(InterfaceC6563b interfaceC6563b) {
        AbstractC5444k.m9028h(interfaceC6563b, "<this>");
        Class mo9015a = ((InterfaceC5437d) interfaceC6563b).mo9015a();
        if (mo9015a.isPrimitive()) {
            String name = mo9015a.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return mo9015a;
    }

    /* renamed from: Z */
    public static final C11428g m6446Z() {
        C11428g c11428g = f12669b;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 22.0f);
        m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        m504e.m8410n(-4.0f);
        m504e.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        m504e.m8405i();
        m504e.m8413q(18.0f, 16.0f);
        m504e.m8421y(-5.0f);
        m504e.m8407k(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
        m504e.m8411o(13.5f, 4.0f);
        m504e.m8407k(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        m504e.m8415s(-1.5f, 0.67f, -1.5f, 1.5f);
        m504e.m8421y(0.68f);
        m504e.m8406j(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        m504e.m8421y(5.0f);
        m504e.m8412p(-2.0f, 2.0f);
        m504e.m8421y(1.0f);
        m504e.m8410n(16.0f);
        m504e.m8421y(-1.0f);
        m504e.m8412p(-2.0f, -2.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12669b = m18651b;
        return m18651b;
    }

    /* renamed from: a */
    public static final void m6447a(boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8, int i9) {
        int i10;
        c5155q.m8509a0(-361453782);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC5040a) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                z8 = true;
            }
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            c5155q.m8507Z(-971159753);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = new C6918f(z8, m8571Z);
                c5155q.m8525i0(m8497O);
            }
            C6918f c6918f = (C6918f) m8497O;
            c5155q.m8536q(false);
            c5155q.m8507Z(-971159481);
            boolean m8520g = c5155q.m8520g(c6918f) | c5155q.m8522h(z8);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C6916d(c6918f, z8);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8591k((InterfaceC5040a) m8497O2, c5155q);
            InterfaceC6788L m12216a = AbstractC6921i.m12216a(c5155q);
            if (m12216a == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            Object mo3759a = m12216a.mo3759a();
            Object obj2 = (InterfaceC6230w) c5155q.m8530l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c5155q.m8507Z(-971159120);
            boolean m8520g2 = c5155q.m8520g(mo3759a) | c5155q.m8520g(obj2) | c5155q.m8520g(c6918f);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj) {
                m8497O3 = new C0247o0(mo3759a, obj2, c6918f, 2);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8578d(obj2, mo3759a, (InterfaceC5042c) m8497O3, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6917e(z8, interfaceC5040a, i8, i9);
        }
    }

    /* renamed from: a0 */
    public static final C11428g m6448a0() {
        C11428g c11428g = f12670c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(15.5f, 14.0f);
        c5144k0.m8410n(-0.79f);
        c5144k0.m8412p(-0.28f, -0.27f);
        c5144k0.m8406j(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        c5144k0.m8406j(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        c5144k0.m8414r(3.0f, 5.91f, 3.0f, 9.5f);
        c5144k0.m8414r(5.91f, 16.0f, 9.5f, 16.0f);
        c5144k0.m8407k(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        c5144k0.m8412p(0.27f, 0.28f);
        c5144k0.m8421y(0.79f);
        c5144k0.m8412p(5.0f, 4.99f);
        c5144k0.m8411o(20.49f, 19.0f);
        c5144k0.m8412p(-4.99f, -5.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(9.5f, 14.0f);
        c5144k0.m8406j(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        c5144k0.m8414r(7.01f, 5.0f, 9.5f, 5.0f);
        c5144k0.m8414r(14.0f, 7.01f, 14.0f, 9.5f);
        c5144k0.m8414r(11.99f, 14.0f, 9.5f, 14.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12670c = m18651b;
        return m18651b;
    }

    /* renamed from: b */
    public static final long m6449b(int i8, int i9, int i10, int i11) {
        boolean z8 = false;
        if (!(i9 >= i8)) {
            AbstractC6453h.m11077F("maxWidth(" + i9 + ") must be >= than minWidth(" + i8 + ')');
            throw null;
        }
        if (!(i11 >= i10)) {
            AbstractC6453h.m11077F("maxHeight(" + i11 + ") must be >= than minHeight(" + i10 + ')');
            throw null;
        }
        if (i8 >= 0 && i10 >= 0) {
            z8 = true;
        }
        if (z8) {
            return m6434N(i8, i9, i10, i11);
        }
        AbstractC6453h.m11077F("minWidth(" + i8 + ") and minHeight(" + i10 + ") must be >= 0");
        throw null;
    }

    /* renamed from: b0 */
    public static final int m6450b0(int i8, int i9) {
        return (i8 >> i9) & 31;
    }

    /* renamed from: c */
    public static /* synthetic */ long m6451c(int i8, int i9, int i10, int i11) {
        if ((i11 & 1) != 0) {
            i8 = 0;
        }
        if ((i11 & 2) != 0) {
            i9 = Integer.MAX_VALUE;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return m6449b(i8, i9, 0, i10);
    }

    /* renamed from: c0 */
    public static final int m6452c0(int i8, int i9) {
        return (i8 >> i9) & 31;
    }

    /* renamed from: d */
    public static final void m6453d(List list, int i8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i9) {
        int i10;
        InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2;
        AbstractC5444k.m9028h(interfaceC5042c, "onSelect");
        c5155q.m8509a0(921550664);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8524i(list) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8516e(i8) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C3934p1 c3934p1 = (C3934p1) AbstractC1147p.m2302N0(i8, list);
            if (c3934p1 == null) {
                c3934p1 = (C3934p1) AbstractC1147p.m2299K0(list);
            }
            C3934p1 c3934p12 = c3934p1;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            float f8 = 10;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC10102f.m16047N(AbstractC6065a.m10176b(AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), m6858c.m6859a(C10548x.f44720h), AbstractC1523g.m3266b(f8)), AbstractC1523g.m3266b(f8)), 1, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16745A, AbstractC1523g.m3266b(f8));
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3019O(25, interfaceC5122Z2);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            float f9 = 12;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6065a.m10179e(m16044K, false, "Choose episode range", null, (InterfaceC5040a) m8497O2, 5), 14, f9, 6, f9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10200k);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            String str = c3934p12.f14393a;
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
            C5173z c5173z = AbstractC4425t0.f17068a;
            AbstractC4237E3.m7395b(str, null, m6858c.m6864f(((C10548x) c5155q.m8530l(c5173z)).f44723a), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 0, 3072, 57338);
            AbstractC4239F0.m7398b(AbstractC5852a.m9686y(), null, null, m6858c.m6864f(((C10548x) c5155q.m8530l(c5173z)).f44723a), c5155q, 48, 4);
            c5155q.m8536q(true);
            boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O3 = new C3019O(26, interfaceC5122Z);
                c5155q.m8525i0(m8497O3);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O3, AbstractC6079e.m10218i(c7735n, 0.0f, 360, 1), 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(-1205843725, new C3969w1(list, interfaceC5042c, i8, interfaceC5122Z, 0), c5155q), c5155q, 432, 2040);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3938q0(list, i8, interfaceC5042c, i9);
        }
    }

    /* renamed from: d0 */
    public static final boolean m6454d0(long j8, long j9) {
        int m11063j = C6446a.m11063j(j8);
        int m11061h = C6446a.m11061h(j8);
        int i8 = (int) (j9 >> 32);
        if (m11063j > i8 || i8 > m11061h) {
            return false;
        }
        int i9 = (int) (j9 & 4294967295L);
        return C6446a.m11062i(j8) <= i9 && i9 <= C6446a.m11060g(j8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v10, types: [i0.q] */
    /* renamed from: e */
    public static final void m6455e(final List list, final int i8, final InterfaceC5042c interfaceC5042c, final String str, final InterfaceC5042c interfaceC5042c2, EnumC2938t enumC2938t, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, C10257p c10257p, C3699w c3699w, EnumC2941u enumC2941u, InterfaceC5040a interfaceC5040a2, C5155q c5155q, final int i9, final int i10, final int i11) {
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        int ordinal;
        int i16;
        int i17;
        boolean z12;
        InterfaceC5040a interfaceC5040a3;
        C0230g m578i;
        EnumC2938t enumC2938t2;
        final boolean z13;
        final InterfaceC5040a interfaceC5040a4;
        final boolean z14;
        final C3699w c3699w2;
        final EnumC2941u enumC2941u2;
        final C10257p c10257p2;
        ?? m10257b;
        AbstractC5444k.m9028h(interfaceC5042c, "onSelectBlock");
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(interfaceC5042c2, "onQueryChange");
        AbstractC5444k.m9028h(enumC2938t, "layout");
        AbstractC5444k.m9028h(interfaceC5040a, "onToggleLayout");
        c5155q.m8509a0(-1364194006);
        int i18 = i9 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8520g(str) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c2) ? 16384 : 8192);
        if ((i9 & 196608) == 0) {
            i18 |= c5155q.m8516e(enumC2938t.ordinal()) ? 131072 : 65536;
        }
        if ((i9 & 1572864) == 0) {
            i18 |= c5155q.m8524i(interfaceC5040a) ? 1048576 : 524288;
        }
        int i19 = (c5155q.m8520g(interfaceC7738q) ? 8388608 : 4194304) | i18;
        int i20 = i11 & 256;
        if (i20 != 0) {
            i19 |= 100663296;
            z10 = z8;
        } else {
            z10 = z8;
            if ((i9 & 100663296) == 0) {
                i19 |= c5155q.m8522h(z10) ? 67108864 : 33554432;
            }
        }
        int i21 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i21 != 0) {
            i19 |= 805306368;
            z11 = z9;
        } else {
            z11 = z9;
            if ((i9 & 805306368) == 0) {
                i19 |= c5155q.m8522h(z11) ? 536870912 : 268435456;
            }
        }
        int i22 = i11 & 1024;
        if (i22 != 0) {
            i13 = i22;
            i12 = 6;
        } else {
            if ((i10 & 6) == 0) {
                i12 = i10 | (c5155q.m8520g(c10257p) ? 4 : 2);
            } else {
                i12 = i10;
            }
            i13 = i22;
        }
        int i23 = i11 & 2048;
        if (i23 != 0) {
            i14 = i12 | 48;
        } else {
            i14 = i12 | (c5155q.m8520g(c3699w) ? 32 : 16);
        }
        int i24 = i14;
        int i25 = i11 & 4096;
        if (i25 != 0) {
            i16 = i24 | 384;
        } else {
            if (enumC2941u == null) {
                i15 = i24;
                ordinal = -1;
            } else {
                i15 = i24;
                ordinal = enumC2941u.ordinal();
            }
            i16 = i15 | (c5155q.m8516e(ordinal) ? 256 : 128);
        }
        int i26 = 8192 & i11;
        if (i26 != 0) {
            i17 = i16 | 3072;
        } else {
            i17 = i16 | (c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024);
        }
        if ((i19 & 306783379) == 306783378 && (i17 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c10257p2 = c10257p;
            c3699w2 = c3699w;
            enumC2938t2 = enumC2938t;
            z13 = z11;
            z14 = z10;
            enumC2941u2 = enumC2941u;
            interfaceC5040a4 = interfaceC5040a2;
        } else {
            C7735n c7735n = C7735n.f31624m;
            if (i20 != 0) {
                z10 = true;
            }
            if (i21 != 0) {
                z11 = true;
            }
            C10257p c10257p3 = i13 != 0 ? null : c10257p;
            C3699w c3699w3 = i23 != 0 ? null : c3699w;
            int i27 = i17;
            EnumC2941u enumC2941u3 = i25 != 0 ? null : enumC2941u;
            boolean z15 = z11;
            if (i26 != 0) {
                c5155q.m8506Y(1849434622);
                Object m8497O = c5155q.m8497O();
                z12 = z10;
                if (m8497O == C5145l.f20694a) {
                    m8497O = new C2294V9(28);
                    c5155q.m8525i0(m8497O);
                }
                interfaceC5040a3 = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
            } else {
                z12 = z10;
                interfaceC5040a3 = interfaceC5040a2;
            }
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            if (c10257p3 != null && (m10257b = AbstractC6093a.m10257b(c7735n, c10257p3)) != 0) {
                c7735n = m10257b;
            }
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6567a.m11596c(m10214e.mo483j(c7735n), c3699w3));
            if (z15) {
                m578i = AbstractC0240l.m577h(8);
            } else {
                C0222c c0222c = AbstractC0240l.f806a;
                m578i = AbstractC0240l.m578i(8, C7723b.f31597A);
            }
            C0265x0 m589b = AbstractC0261v0.m589b(m578i, C7723b.f31609w, c5155q, 48);
            int i28 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10182a);
            InterfaceC1392l.f4899d.getClass();
            C3699w c3699w4 = c3699w3;
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            C10257p c10257p4 = c10257p3;
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i28))) {
                AbstractC10303E.m16437A(i28, c5155q, i28, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(-1553288769);
            if (z15) {
                c5155q.m8506Y(-1553288021);
                if (list.size() > 1) {
                    m6453d(list, i8, interfaceC5042c, c5155q, i19 & 1022);
                }
                c5155q.m8536q(false);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                m6457f(str, interfaceC5042c2, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c5155q, (i19 >> 9) & 126);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-1553274732);
            if (enumC2941u3 != null) {
                m6463i(enumC2941u3, interfaceC5040a3, c5155q, (i27 >> 6) & 126);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-1553271941);
            if (z12) {
                enumC2938t2 = enumC2938t;
                m6459g(enumC2938t2, interfaceC5040a, c5155q, (i19 >> 15) & 126);
            } else {
                enumC2938t2 = enumC2938t;
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            z13 = z15;
            interfaceC5040a4 = interfaceC5040a3;
            z14 = z12;
            c3699w2 = c3699w4;
            enumC2941u2 = enumC2941u3;
            c10257p2 = c10257p4;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            final EnumC2938t enumC2938t3 = enumC2938t2;
            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.s1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i10);
                    List list2 = list;
                    InterfaceC5040a interfaceC5040a5 = interfaceC5040a4;
                    int i29 = i11;
                    AbstractC3489c.m6455e(list2, i8, interfaceC5042c, str, interfaceC5042c2, enumC2938t3, interfaceC5040a, interfaceC7738q, z14, z13, c10257p2, c3699w2, enumC2941u2, interfaceC5040a5, (C5155q) obj, m8587h0, m8587h02, i29);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: e0 */
    public static C7537k m6456e0(final InterfaceC2723j interfaceC2723j, final InterfaceC5044e interfaceC5044e) {
        final EnumC7633E enumC7633E = EnumC7633E.f31443m;
        AbstractC5444k.m9028h(interfaceC2723j, "context");
        return m6443W(new InterfaceC7535i(enumC7633E, interfaceC5044e) { // from class: T3.n

            /* renamed from: n */
            public final /* synthetic */ EnumC7633E f17462n;

            /* renamed from: o */
            public final /* synthetic */ AbstractC3103i f17463o;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.f17463o = (AbstractC3103i) interfaceC5044e;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [M6.i, V6.e] */
            @Override // p287h1.InterfaceC7535i
            /* renamed from: h */
            public final Object mo91h(C7534h c7534h) {
                C7625A c7625a = C7625A.f31439n;
                InterfaceC2723j interfaceC2723j2 = InterfaceC2723j.this;
                RunnableC0550v runnableC0550v = new RunnableC0550v(8, (InterfaceC7692l0) interfaceC2723j2.mo3363z(c7625a));
                EnumC4510k enumC4510k = EnumC4510k.f17455m;
                C7539m c7539m = c7534h.f31022c;
                if (c7539m != null) {
                    c7539m.mo11832c(runnableC0550v, enumC4510k);
                }
                return AbstractC7635F.m13243x(AbstractC7635F.m13221b(interfaceC2723j2), null, this.f17462n, new C4515p(this.f17463o, c7534h, null), 1);
            }
        });
    }

    /* renamed from: f */
    public static final void m6457f(String str, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        String str2;
        int i9;
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-553823118);
        if ((i8 & 6) == 0) {
            str2 = str;
            i9 = (c5155q2.m8520g(str2) ? 4 : 2) | i8;
        } else {
            str2 = str;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i9 |= c5155q2.m8520g(interfaceC7738q2) ? 256 : 128;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else if (((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i()) {
            c5155q2.m8506Y(-1974913321);
            AbstractC3673N.m6832a(str2, interfaceC5042c, "Filter episodes", interfaceC7738q2, null, 0, null, null, null, null, null, false, false, null, 0.0f, null, c5155q, (i10 & 14) | 384 | (i10 & 112) | ((i10 << 3) & 7168), 0, 65520);
            c5155q2 = c5155q;
            c5155q2.m8536q(false);
        } else {
            Object m506g = AbstractC0203L.m506g(-1974639622, 1849434622, c5155q2);
            if (m506g == C5145l.f20694a) {
                m506g = AbstractC10303E.m16463q(c5155q2);
            }
            c5155q2.m8536q(false);
            C4370i0 c4370i0 = (C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a);
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16152m, c4370i0.f16784q, 0L, null, null, 0L, null, null, 0, 0L, null, 16777214);
            AbstractC1863j.m3925a(str, interfaceC5042c, interfaceC7738q, false, m6723a, null, null, true, 0, 0, null, null, (C0013n) m506g, new C10525d0(c4370i0.f16768a), AbstractC6929b.m12224b(1291264881, new C3869c1(c4370i0, str, interfaceC5042c, m6723a, 1), c5155q2), c5155q2, 100663296 | (i10 & 14) | (i10 & 112) | (i10 & 896), 199680, 7896);
            c5155q2.m8536q(false);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(str, interfaceC5042c, interfaceC7738q, i8, 3);
        }
    }

    /* renamed from: f0 */
    public static final float m6458f0(float f8, float f9, float f10) {
        return (f10 * f9) + ((1 - f10) * f8);
    }

    /* renamed from: g */
    public static final void m6459g(EnumC2938t enumC2938t, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        InterfaceC5040a interfaceC5040a2;
        C5155q c5155q2;
        AbstractC5444k.m9028h(enumC2938t, "layout");
        AbstractC5444k.m9028h(interfaceC5040a, "onToggle");
        c5155q.m8509a0(881665460);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8516e(enumC2938t.ordinal()) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5040a2 = interfaceC5040a;
            c5155q2 = c5155q;
        } else {
            boolean z8 = enumC2938t == EnumC2938t.f10613o;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            interfaceC5040a2 = interfaceC5040a;
            AbstractC4362g2.m7468c(interfaceC5040a2, AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(1537643793, new C3984z1(z8, m6858c, 0), c5155q), c5155q, ((i9 >> 3) & 14) | 196608, 20);
            c5155q2 = c5155q;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(enumC2938t, interfaceC5040a2, i8, 1);
        }
    }

    /* renamed from: g0 */
    public static final int m6460g0(float f8, int i8, int i9) {
        return i8 + ((int) Math.round((i9 - i8) * f8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* renamed from: h */
    public static final void m6461h(final EpisodeItem episodeItem, final boolean z8, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, final float f8, InterfaceC5040a interfaceC5040a2, boolean z9, C5155q c5155q, final int i8, final int i9) {
        InterfaceC5040a interfaceC5040a3;
        int i10;
        boolean z10;
        int i11;
        long j8;
        C5155q c5155q2;
        InterfaceC5040a interfaceC5040a4;
        long j9;
        int i12;
        InterfaceC7738q interfaceC7738q2;
        C7735n c7735n;
        C3693q c3693q;
        int i13;
        InterfaceC7738q interfaceC7738q3;
        long j10;
        C5155q c5155q3;
        C3693q c3693q2;
        InterfaceC5040a interfaceC5040a5;
        InterfaceC7738q m10179e;
        boolean z11;
        EpisodeItem episodeItem2;
        InterfaceC7738q interfaceC7738q4;
        C3617M c3617m;
        long j11;
        ?? r8;
        boolean z12;
        final InterfaceC5040a interfaceC5040a6;
        final boolean z13;
        C5155q c5155q4;
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(1071764299);
        int i14 = i8 | (c5155q.m8520g(episodeItem) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i14 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        int i15 = i14 | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024) | (c5155q.m8514d(f8) ? 16384 : 8192);
        int i16 = i9 & 32;
        if (i16 != 0) {
            i10 = i15 | 196608;
            interfaceC5040a3 = interfaceC5040a2;
        } else {
            interfaceC5040a3 = interfaceC5040a2;
            i10 = i15 | (c5155q.m8524i(interfaceC5040a3) ? 131072 : 65536);
        }
        int i17 = i9 & 64;
        if (i17 != 0) {
            i11 = i10 | 1572864;
            z10 = z9;
        } else {
            z10 = z9;
            i11 = i10 | (c5155q.m8522h(z10) ? 1048576 : 524288);
        }
        int i18 = i11;
        if ((599187 & i18) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5040a6 = interfaceC5040a3;
            z13 = z10;
            c5155q4 = c5155q;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC5040a interfaceC5040a7 = i16 != 0 ? null : interfaceC5040a3;
            boolean z14 = i17 != 0 ? false : z10;
            if (z8) {
                c5155q.m8506Y(-826648014);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                c5155q.m8536q(false);
            } else if (episodeItem.getFiller()) {
                c5155q.m8506Y(-826646087);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16785r;
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-826644270);
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p;
                c5155q.m8536q(false);
            }
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(interfaceC7738q, z14 ? 0.38f : 1.0f);
            C5112U c5112u = C5145l.f20694a;
            if (z14) {
                c5155q.m8506Y(-826621325);
                c5155q.m8536q(false);
                c5155q2 = c5155q;
                interfaceC7738q2 = c7735n2;
                interfaceC5040a4 = interfaceC5040a7;
                j9 = j8;
                i12 = 5004770;
            } else if (interfaceC5040a7 != null) {
                c5155q.m8506Y(-826619322);
                c5155q2 = c5155q;
                j9 = j8;
                i12 = 5004770;
                interfaceC7738q2 = AbstractC3689m.m6855a(c7735n2, interfaceC5040a, interfaceC5040a7, false, c5155q2, ((i18 >> 3) & 112) | 6 | ((i18 >> 9) & 896), 4);
                c7735n2 = c7735n2;
                interfaceC5040a4 = interfaceC5040a7;
                c5155q2.m8536q(false);
            } else {
                c5155q2 = c5155q;
                interfaceC5040a4 = interfaceC5040a7;
                j9 = j8;
                i12 = 5004770;
                c5155q2.m8506Y(-826615680);
                c5155q2.m8506Y(5004770);
                boolean z15 = (i18 & 896) == 256;
                Object m8497O = c5155q2.m8497O();
                if (z15 || m8497O == c5112u) {
                    m8497O = new C3513d(2, interfaceC5040a);
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10269b = AbstractC6097a.m10269b(c7735n2, (InterfaceC5042c) m8497O);
                c5155q2.m8536q(false);
                interfaceC7738q2 = m10269b;
            }
            InterfaceC7738q mo483j = m11426u.mo483j(interfaceC7738q2);
            c5155q2.m8506Y(-826595426);
            if (z14) {
                c7735n = c7735n2;
                c3693q = m6858c;
                i13 = 8;
                interfaceC7738q3 = c7735n;
            } else {
                c7735n = c7735n2;
                i13 = 8;
                interfaceC7738q3 = AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q2, 6, 4);
                c3693q = m6858c;
            }
            C5155q c5155q5 = c5155q2;
            c5155q5.m8536q(false);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(mo483j.mo483j(interfaceC7738q3), 44);
            float f9 = i13;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(m10216g, AbstractC1523g.m3266b(f9)), c3693q.m6859a(j9), AbstractC10513V.f44630a);
            float f10 = 1;
            if (z8) {
                c5155q5.m8506Y(-826585454);
                j10 = ((C4370i0) c5155q5.m8530l(AbstractC4380k0.f16860a)).f16768a;
            } else {
                c5155q5.m8506Y(-826584206);
                j10 = ((C4370i0) c5155q5.m8530l(AbstractC4380k0.f16860a)).f16745A;
            }
            c5155q5.m8536q(false);
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f10, j10, AbstractC1523g.m3266b(f9));
            if (z14) {
                c5155q3 = c5155q5;
                c3693q2 = c3693q;
                interfaceC5040a5 = interfaceC5040a4;
                m10179e = c7735n;
            } else if (interfaceC5040a4 != null) {
                c5155q3 = c5155q;
                c3693q2 = c3693q;
                InterfaceC5040a interfaceC5040a8 = interfaceC5040a4;
                m10179e = AbstractC6065a.m10181g(c7735n, null, null, "Mark episode watched", interfaceC5040a8, interfaceC5040a, 39);
                interfaceC5040a5 = interfaceC5040a8;
            } else {
                c5155q3 = c5155q5;
                c3693q2 = c3693q;
                interfaceC5040a5 = interfaceC5040a4;
                m10179e = AbstractC6065a.m10179e(c7735n, false, null, null, interfaceC5040a, 7);
            }
            InterfaceC7738q mo483j2 = m16044K.mo483j(m10179e);
            c5155q3.m8506Y(-826566846);
            if (z14) {
                c5155q3.m8506Y(i12);
                boolean z16 = (i18 & 14) == 4;
                Object m8497O2 = c5155q3.m8497O();
                if (z16 || m8497O2 == c5112u) {
                    episodeItem2 = episodeItem;
                    m8497O2 = new C0158f(21, episodeItem2);
                    c5155q3.m8525i0(m8497O2);
                } else {
                    episodeItem2 = episodeItem;
                }
                z11 = false;
                c5155q3.m8536q(false);
                interfaceC7738q4 = AbstractC3225m.m5612a(c7735n, false, (InterfaceC5042c) m8497O2);
            } else {
                z11 = false;
                episodeItem2 = episodeItem;
                interfaceC7738q4 = c7735n;
            }
            c5155q3.m8536q(z11);
            InterfaceC7738q mo483j3 = mo483j2.mo483j(interfaceC7738q4);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, z11);
            int i19 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, mo483j3);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i19))) {
                AbstractC10303E.m16437A(i19, c5155q3, i19, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            C6076b c6076b = C6076b.f24403a;
            String displayNumber = episodeItem2.getDisplayNumber();
            C3617M c3617m2 = ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16152m;
            if (z8) {
                c5155q3.m8506Y(-1202120658);
                c3617m = c3617m2;
                j11 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16769b;
                c5155q3.m8536q(false);
                r8 = 0;
            } else {
                c3617m = c3617m2;
                c5155q3.m8506Y(-1202118962);
                j11 = ((C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a)).f16784q;
                r8 = 0;
                c5155q3.m8536q(false);
            }
            C5155q c5155q6 = c5155q3;
            AbstractC4237E3.m7395b(displayNumber, null, c3693q2.m6864f(j11), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q6, 0, 0, 65530);
            C5155q c5155q7 = c5155q6;
            c5155q7.m8506Y(-1202117664);
            C5155q c5155q8 = c5155q7;
            if (z8) {
                AbstractC3780G1.m7043w(AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31601o), 0.0f, 4, 5, 0.0f, 9), 3, c3693q2.m6864f(((C4370i0) c5155q7.m8530l(AbstractC4380k0.f16860a)).f16769b), 2, 10, c5155q, 27696, 0);
                c5155q8 = c5155q;
            }
            c5155q8.m8536q(r8);
            c5155q8.m8506Y(-1202106413);
            if (episodeItem2.getFiller()) {
                z12 = true;
                AbstractC3488b.m6392e(48, r8, c5155q8, AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31599m), 4, 3, 0.0f, 0.0f, 12), true);
            } else {
                z12 = true;
            }
            c5155q8.m8536q(r8);
            c5155q8.m8506Y(-1202096428);
            if (!z8) {
                AbstractC3488b.m6402j(f8, (i18 >> 12) & 14, c5155q8, AbstractC6075a.m10198i(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31606t), 1.0f), f9, 4));
            }
            c5155q8.m8536q(r8);
            c5155q8.m8536q(z12);
            interfaceC5040a6 = interfaceC5040a5;
            z13 = z14;
            c5155q4 = c5155q8;
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.r1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    EpisodeItem episodeItem3 = EpisodeItem.this;
                    boolean z17 = z13;
                    AbstractC3489c.m6461h(episodeItem3, z8, interfaceC5040a, interfaceC7738q, f8, interfaceC5040a6, z17, (C5155q) obj, m8587h0, i9);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: h0 */
    public static final long m6462h0(int i8, long j8, int i9) {
        int m11063j = C6446a.m11063j(j8) + i8;
        if (m11063j < 0) {
            m11063j = 0;
        }
        int m11061h = C6446a.m11061h(j8);
        if (m11061h != Integer.MAX_VALUE && (m11061h = m11061h + i8) < 0) {
            m11061h = 0;
        }
        int m11062i = C6446a.m11062i(j8) + i9;
        if (m11062i < 0) {
            m11062i = 0;
        }
        int m11060g = C6446a.m11060g(j8);
        return m6449b(m11063j, m11061h, m11062i, (m11060g == Integer.MAX_VALUE || (m11060g = m11060g + i9) >= 0) ? m11060g : 0);
    }

    /* renamed from: i */
    public static final void m6463i(EnumC2941u enumC2941u, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-2047895822);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q2.m8516e(enumC2941u.ordinal()) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i10 = i9;
        if ((i10 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            String str = enumC2941u == EnumC2941u.f10624p ? "Newest" : "Oldest";
            C7735n c7735n = C7735n.f31624m;
            float f8 = 10;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC10102f.m16047N(AbstractC6065a.m10176b(AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q2, 6, 4), m6858c.m6859a(C10548x.f44720h), AbstractC1523g.m3266b(f8)), AbstractC1523g.m3266b(f8)), 1, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16745A, AbstractC1523g.m3266b(f8));
            c5155q2.m8506Y(5004770);
            boolean z8 = (i10 & 112) == 32;
            Object m8497O = c5155q2.m8497O();
            Object obj = C5145l.f20694a;
            if (z8 || m8497O == obj) {
                m8497O = new C3954t1(0, interfaceC5040a);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m16044K, false, "Change episode order", null, (InterfaceC5040a) m8497O, 5);
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(str);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C1995A1(str, 12);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            float f9 = 11;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O2), 8, f9, f8, f9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10200k);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C11428g m2701I = AbstractC1302e.m2701I();
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, 18);
            C5173z c5173z = AbstractC4425t0.f17068a;
            AbstractC4239F0.m7398b(m2701I, null, m10221l, m6858c.m6864f(((C10548x) c5155q2.m8530l(c5173z)).f44723a), c5155q, 432, 0);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 4, 0.0f, 0.0f, 0.0f, 14), m6858c.m6864f(((C10548x) c5155q.m8530l(c5173z)).f44723a), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q, 48, 3072, 57336);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(enumC2941u, interfaceC5040a, i8, 0);
        }
    }

    /* renamed from: i0 */
    public static /* synthetic */ long m6464i0(int i8, int i9, int i10, long j8) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return m6462h0(i8, j8, i9);
    }

    /* renamed from: j */
    public static final long m6465j(int i8, int i9) {
        return (i9 & 4294967295L) | (i8 << 32);
    }

    /* renamed from: j0 */
    public static EpisodeItem m6466j0(List list, Double d8, InterfaceC5042c interfaceC5042c) {
        Object obj;
        AbstractC5444k.m9028h(list, "episodes");
        Object obj2 = null;
        if (!list.isEmpty()) {
            if (d8 != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (AbstractC5444k.m9021a(((EpisodeItem) obj).getNumber(), d8)) {
                        break;
                    }
                }
                EpisodeItem episodeItem = (EpisodeItem) obj;
                if (episodeItem != null) {
                    return episodeItem;
                }
            }
            if (list.size() > 100) {
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    Object previous = listIterator.previous();
                    if (!((Boolean) interfaceC5042c.mo350c((EpisodeItem) previous)).booleanValue()) {
                        obj2 = previous;
                        break;
                    }
                }
                EpisodeItem episodeItem2 = (EpisodeItem) obj2;
                return episodeItem2 == null ? (EpisodeItem) AbstractC1147p.m2307S0(list) : episodeItem2;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static final void m6467k(final C3702z c3702z, final InterfaceC5040a interfaceC5040a, C5155q c5155q, final int i8) {
        int i9;
        AbstractC5444k.m9028h(interfaceC5040a, "onRefresh");
        c5155q.m8509a0(-1390649794);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c3702z) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (c3702z == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: Q4.A
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = i10;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).intValue();
                            switch (i11) {
                                case 0:
                                    AbstractC3489c.m6467k(c3702z, interfaceC5040a, c5155q2, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC3489c.m6467k(c3702z, interfaceC5040a, c5155q2, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            c5155q.m8506Y(5004770);
            int i11 = i9 & 14;
            boolean z8 = i11 == 4;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            C5130d0 c5130d0 = c3702z.f13429a;
            if (z8 || m8497O == obj) {
                m8497O = AbstractC5157r.m8562Q(c5130d0.m8389f());
                c5155q.m8525i0(m8497O);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(c5130d0.m8389f());
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(c5130d02) | (i11 == 4) | c5155q.m8520g(m8571Z);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C3661B(c3702z, c5130d02, m8571Z, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: Q4.A
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj22) {
                    int i112 = i12;
                    C5155q c5155q2 = (C5155q) obj2;
                    ((Integer) obj22).intValue();
                    switch (i112) {
                        case 0:
                            AbstractC3489c.m6467k(c3702z, interfaceC5040a, c5155q2, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        default:
                            AbstractC3489c.m6467k(c3702z, interfaceC5040a, c5155q2, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: k0 */
    public static final List m6468k0(ArrayList arrayList, EnumC2941u enumC2941u) {
        AbstractC5444k.m9028h(enumC2941u, "order");
        if (enumC2941u != EnumC2941u.f10624p) {
            return arrayList;
        }
        C1127I m2291C0 = AbstractC1147p.m2291C0(arrayList);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2291C0, 10));
        Iterator it = m2291C0.iterator();
        while (true) {
            ListIterator listIterator = ((C1126H) it).f3918m;
            if (!listIterator.hasPrevious()) {
                return arrayList2;
            }
            C3934p1 c3934p1 = (C3934p1) listIterator.previous();
            C1127I m2291C02 = AbstractC1147p.m2291C0(c3934p1.f14394b);
            String str = c3934p1.f14393a;
            AbstractC5444k.m9028h(str, "label");
            arrayList2.add(new C3934p1(str, m2291C02));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0206, code lost:
    
        if (r3 == r1) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x004e  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6469l(final String str, final C3617M c3617m, final int i8, InterfaceC7738q interfaceC7738q, long j8, long j9, long j10, C5155q c5155q, final int i9, final int i10) {
        InterfaceC7738q interfaceC7738q2;
        int i11;
        long j11;
        int i12;
        long j12;
        int i13;
        long j13;
        Object obj;
        long j14;
        long j15;
        final long j16;
        final long j17;
        final long j18;
        final InterfaceC7738q interfaceC7738q3;
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(-1764026847);
        int i14 = (c5155q.m8520g(str) ? 4 : 2) | i9 | (c5155q.m8520g(c3617m) ? 32 : 16);
        int i15 = i10 & 8;
        if (i15 != 0) {
            i14 |= 3072;
        } else if ((i9 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i14 |= c5155q.m8520g(interfaceC7738q2) ? 2048 : 1024;
            i11 = i10 & 16;
            if (i11 == 0) {
                i14 |= 24576;
            } else if ((i9 & 24576) == 0) {
                j11 = j8;
                i14 |= c5155q.m8518f(j11) ? 16384 : 8192;
                i12 = i10 & 32;
                if (i12 != 0) {
                    i14 |= 196608;
                } else if ((196608 & i9) == 0) {
                    j12 = j9;
                    i14 |= c5155q.m8518f(j12) ? 131072 : 65536;
                    i13 = i14 | 1572864;
                    if ((i13 & 599187) == 599186 || !c5155q.m8487E()) {
                        InterfaceC7738q interfaceC7738q4 = i15 == 0 ? C7735n.f31624m : interfaceC7738q2;
                        long j19 = i11 == 0 ? C10548x.f44721i : j11;
                        long m6368I = i12 == 0 ? AbstractC3488b.m6368I(13) : j12;
                        final long m6368I2 = AbstractC3488b.m6368I(1);
                        j13 = c3617m.f13123a.f13073b;
                        c5155q.m8506Y(1282295594);
                        if (!AbstractC3488b.m6375P(j13)) {
                            int i16 = i13 >> 6;
                            final InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
                            final long j20 = j19;
                            AbstractC4237E3.m7395b(str, interfaceC7738q5, j20, 0L, null, null, 0L, null, 0L, 2, false, i8, 0, null, c3617m, c5155q, (i13 & 14) | (i16 & 112) | (i16 & 896), 3120 | ((i13 << 15) & 3670016), 55288);
                            c5155q.m8536q(false);
                            C5154p0 m8541v = c5155q.m8541v();
                            if (m8541v != null) {
                                final int i17 = 0;
                                final long j21 = m6368I;
                                m8541v.f20721d = new InterfaceC5044e() { // from class: R4.C2
                                    @Override // p186V6.InterfaceC5044e
                                    /* renamed from: i */
                                    public final Object mo3i(Object obj2, Object obj3) {
                                        switch (i17) {
                                            case 0:
                                                ((Integer) obj3).getClass();
                                                int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                                                C3617M c3617m2 = c3617m;
                                                long j22 = m6368I2;
                                                AbstractC3489c.m6469l(str, c3617m2, i8, interfaceC7738q5, j20, j21, j22, (C5155q) obj2, m8587h0, i10);
                                                break;
                                            default:
                                                ((Integer) obj3).getClass();
                                                int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                                                C3617M c3617m3 = c3617m;
                                                long j23 = m6368I2;
                                                AbstractC3489c.m6469l(str, c3617m3, i8, interfaceC7738q5, j20, j21, j23, (C5155q) obj2, m8587h02, i10);
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        InterfaceC7738q interfaceC7738q6 = interfaceC7738q4;
                        long j22 = j19;
                        final long j23 = m6368I;
                        c5155q.m8536q(false);
                        c5155q.m8506Y(-1746271574);
                        int i18 = i13 & 14;
                        boolean m8518f = c5155q.m8518f(j13) | (i18 == 4);
                        Object m8497O = c5155q.m8497O();
                        Object obj2 = C5145l.f20694a;
                        C5112U c5112u = C5112U.f20651r;
                        if (m8518f || m8497O == obj2) {
                            m8497O = AbstractC5157r.m8564S(new C6460o(j13), c5112u);
                            c5155q.m8525i0(m8497O);
                        }
                        final InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                        c5155q.m8536q(false);
                        c5155q.m8506Y(-1746271574);
                        boolean m8518f2 = (i18 == 4) | c5155q.m8518f(j13);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8518f2 || m8497O2 == obj2) {
                            m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                            c5155q.m8525i0(m8497O2);
                        }
                        final InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
                        c5155q.m8536q(false);
                        C3640u c3640u = c3617m.f13124b;
                        boolean m6375P = AbstractC3488b.m6375P(c3640u.f13197c);
                        long j24 = c3640u.f13197c;
                        if (!m6375P && C6460o.m11153c(j13) > 0.0f) {
                            j24 = AbstractC3488b.m6380U((C6460o.m11153c(((C6460o) interfaceC5122Z.getValue()).f26005a) / C6460o.m11153c(j13)) * C6460o.m11153c(j24), 4294967296L);
                        }
                        C3617M m6723a = C3617M.m6723a(c3617m, 0L, ((C6460o) interfaceC5122Z.getValue()).f26005a, null, null, 0L, null, null, 0, j24, null, 16646141);
                        c5155q.m8506Y(5004770);
                        boolean m8520g = c5155q.m8520g(interfaceC5122Z2);
                        Object m8497O3 = c5155q.m8497O();
                        if (m8520g) {
                            obj = obj2;
                        } else {
                            obj = obj2;
                        }
                        m8497O3 = new C3681e(4, interfaceC5122Z2);
                        c5155q.m8525i0(m8497O3);
                        c5155q.m8536q(false);
                        InterfaceC7738q m10254c = AbstractC6092a.m10254c(interfaceC7738q6, (InterfaceC5042c) m8497O3);
                        c5155q.m8506Y(-1224400529);
                        boolean m8520g2 = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z) | ((i13 & 458752) == 131072);
                        Object m8497O4 = c5155q.m8497O();
                        if (m8520g2 || m8497O4 == obj) {
                            m8497O4 = new InterfaceC5042c() { // from class: R4.D2
                                @Override // p186V6.InterfaceC5042c
                                /* renamed from: c */
                                public final Object mo350c(Object obj3) {
                                    C3613I c3613i = (C3613I) obj3;
                                    AbstractC5444k.m9028h(c3613i, "result");
                                    boolean m6701d = c3613i.m6701d();
                                    InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z2;
                                    if (m6701d) {
                                        InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z;
                                        float m11153c = C6460o.m11153c(((C6460o) interfaceC5122Z4.getValue()).f26005a);
                                        long j25 = m6368I2;
                                        if (m11153c - C6460o.m11153c(j25) >= C6460o.m11153c(j23)) {
                                            interfaceC5122Z4.setValue(new C6460o(AbstractC3488b.m6380U(C6460o.m11153c(((C6460o) interfaceC5122Z4.getValue()).f26005a) - C6460o.m11153c(j25), 4294967296L)));
                                        } else {
                                            interfaceC5122Z3.setValue(Boolean.TRUE);
                                        }
                                    } else {
                                        interfaceC5122Z3.setValue(Boolean.TRUE);
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            j14 = m6368I2;
                            j15 = j23;
                            c5155q.m8525i0(m8497O4);
                        } else {
                            j14 = m6368I2;
                            j15 = j23;
                        }
                        c5155q.m8536q(false);
                        AbstractC4237E3.m7395b(str, m10254c, j22, 0L, null, null, 0L, null, 0L, 2, false, i8, 0, (InterfaceC5042c) m8497O4, m6723a, c5155q, i18 | ((i13 >> 6) & 896), 3120, 22520);
                        j16 = j22;
                        j17 = j15;
                        j18 = j14;
                        interfaceC7738q3 = interfaceC7738q6;
                    } else {
                        c5155q.m8500S();
                        interfaceC7738q3 = interfaceC7738q2;
                        j16 = j11;
                        j17 = j12;
                        j18 = j10;
                    }
                    C5154p0 m8541v2 = c5155q.m8541v();
                    if (m8541v2 != null) {
                        final int i19 = 1;
                        m8541v2.f20721d = new InterfaceC5044e() { // from class: R4.C2
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj22, Object obj3) {
                                switch (i19) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                                        C3617M c3617m2 = c3617m;
                                        long j222 = j18;
                                        AbstractC3489c.m6469l(str, c3617m2, i8, interfaceC7738q3, j16, j17, j222, (C5155q) obj22, m8587h0, i10);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                                        C3617M c3617m3 = c3617m;
                                        long j232 = j18;
                                        AbstractC3489c.m6469l(str, c3617m3, i8, interfaceC7738q3, j16, j17, j232, (C5155q) obj22, m8587h02, i10);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        return;
                    }
                    return;
                }
                j12 = j9;
                i13 = i14 | 1572864;
                if ((i13 & 599187) == 599186) {
                }
                if (i15 == 0) {
                }
                if (i11 == 0) {
                }
                if (i12 == 0) {
                }
                final long m6368I22 = AbstractC3488b.m6368I(1);
                j13 = c3617m.f13123a.f13073b;
                c5155q.m8506Y(1282295594);
                if (!AbstractC3488b.m6375P(j13)) {
                }
            }
            j11 = j8;
            i12 = i10 & 32;
            if (i12 != 0) {
            }
            j12 = j9;
            i13 = i14 | 1572864;
            if ((i13 & 599187) == 599186) {
            }
            if (i15 == 0) {
            }
            if (i11 == 0) {
            }
            if (i12 == 0) {
            }
            final long m6368I222 = AbstractC3488b.m6368I(1);
            j13 = c3617m.f13123a.f13073b;
            c5155q.m8506Y(1282295594);
            if (!AbstractC3488b.m6375P(j13)) {
            }
        }
        interfaceC7738q2 = interfaceC7738q;
        i11 = i10 & 16;
        if (i11 == 0) {
        }
        j11 = j8;
        i12 = i10 & 32;
        if (i12 != 0) {
        }
        j12 = j9;
        i13 = i14 | 1572864;
        if ((i13 & 599187) == 599186) {
        }
        if (i15 == 0) {
        }
        if (i11 == 0) {
        }
        if (i12 == 0) {
        }
        final long m6368I2222 = AbstractC3488b.m6368I(1);
        j13 = c3617m.f13123a.f13073b;
        c5155q.m8506Y(1282295594);
        if (!AbstractC3488b.m6375P(j13)) {
        }
    }

    /* renamed from: l0 */
    public static final List m6470l0(List list, EnumC2941u enumC2941u) {
        AbstractC5444k.m9028h(enumC2941u, "order");
        return enumC2941u == EnumC2941u.f10624p ? AbstractC1147p.m2291C0(list) : list;
    }

    /* renamed from: m */
    public static final long m6471m(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i8 + ", end: " + i9 + ']').toString());
        }
        if (i9 >= 0) {
            long j8 = (i9 & 4294967295L) | (i8 << 32);
            int i10 = C3616L.f13120c;
            return j8;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i8 + ", end: " + i9 + ']').toString());
    }

    /* renamed from: m0 */
    public static final Object m6472m0(Object[] objArr, C6505n c6505n, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8, int i9) {
        Object[] objArr2;
        Object obj;
        Object mo1556d;
        if ((i9 & 2) != 0) {
            c6505n = AbstractC7073o.f28434a;
        }
        C6505n c6505n2 = c6505n;
        int i10 = c5155q.f20740P;
        AbstractC3487a.m6356w(36);
        String num = Integer.toString(i10, 36);
        AbstractC5444k.m9027g(num, "toString(this, checkRadix(radix))");
        AbstractC5444k.m9026f(c6505n2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        InterfaceC7069k interfaceC7069k = (InterfaceC7069k) c5155q.m8530l(AbstractC7071m.f28433a);
        Object m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (m8497O == obj2) {
            Object mo350c = (interfaceC7069k == null || (mo1556d = interfaceC7069k.mo1556d(num)) == null) ? null : ((InterfaceC5042c) c6505n2.f26246n).mo350c(mo1556d);
            if (mo350c == null) {
                mo350c = interfaceC5040a.mo15a();
            }
            objArr2 = objArr;
            Object c7060b = new C7060b(c6505n2, interfaceC7069k, num, mo350c, objArr2);
            c5155q.m8525i0(c7060b);
            m8497O = c7060b;
        } else {
            objArr2 = objArr;
        }
        C7060b c7060b2 = (C7060b) m8497O;
        Object obj3 = Arrays.equals(objArr2, c7060b2.f28407q) ? c7060b2.f28406p : null;
        if (obj3 == null) {
            obj3 = interfaceC5040a.mo15a();
        }
        boolean m8524i = c5155q.m8524i(c7060b2) | c5155q.m8524i(c6505n2) | c5155q.m8524i(interfaceC7069k) | c5155q.m8520g(num) | c5155q.m8524i(obj3) | c5155q.m8524i(objArr2);
        Object m8497O2 = c5155q.m8497O();
        if (m8524i || m8497O2 == obj2) {
            Object[] objArr3 = objArr2;
            obj = obj3;
            Object c7059a = new C7059a(c7060b2, c6505n2, interfaceC7069k, num, obj, objArr3);
            c5155q.m8525i0(c7059a);
            m8497O2 = c7059a;
        } else {
            obj = obj3;
        }
        AbstractC5157r.m8591k((InterfaceC5040a) m8497O2, c5155q);
        return obj;
    }

    /* renamed from: n */
    public static final Object[] m6473n(Object[] objArr, int i8, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC1145n.m2269c0(0, i8, 6, objArr, objArr2);
        AbstractC1145n.m2266Z(i8 + 2, i8, objArr.length, objArr, objArr2);
        objArr2[i8] = obj;
        objArr2[i8 + 1] = obj2;
        return objArr2;
    }

    /* renamed from: n0 */
    public static final C3702z m6474n0(C5155q c5155q) {
        Object m506g = AbstractC0203L.m506g(-1431175140, 1849434622, c5155q);
        if (m506g == C5145l.f20694a) {
            m506g = new C3702z();
            c5155q.m8525i0(m506g);
        }
        C3702z c3702z = (C3702z) m506g;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return c3702z;
    }

    /* renamed from: o */
    public static final int m6475o(int i8) {
        if (i8 < 8191) {
            return 262142;
        }
        if (i8 < 32767) {
            return 65534;
        }
        if (i8 < 65535) {
            return 32766;
        }
        if (i8 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Can't represent a size of ", i8, " in Constraints"));
    }

    /* renamed from: o0 */
    public static final long m6476o0(long j8) {
        return (Math.round(C10333c.m16534g(j8)) & 4294967295L) | (Math.round(C10333c.m16533f(j8)) << 32);
    }

    /* renamed from: p */
    public static final Object[] m6477p(int i8, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC1145n.m2269c0(0, i8, 6, objArr, objArr2);
        AbstractC1145n.m2266Z(i8, i8 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* renamed from: q */
    public static final Object[] m6478q(int i8, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC1145n.m2269c0(0, i8, 6, objArr, objArr2);
        AbstractC1145n.m2266Z(i8, i8 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* renamed from: q0 */
    public static String m6479q0(int i8) {
        return i8 == 0 ? "Unspecified" : i8 == 1 ? "Text" : i8 == 2 ? "Ascii" : i8 == 3 ? "Number" : i8 == 4 ? "Phone" : i8 == 5 ? "Uri" : i8 == 6 ? "Email" : i8 == 7 ? "Password" : i8 == 8 ? "NumberPassword" : i8 == 9 ? "Decimal" : "Invalid";
    }

    /* renamed from: r0 */
    public static final C6510s m6480r0(C6510s c6510s) {
        C4503d c4503d = c6510s.f26283j;
        String name = ConstraintTrackingWorker.class.getName();
        String str = c6510s.f26276c;
        if (AbstractC5444k.m9023c(str, name) || !(c4503d.f17440e || c4503d.f17441f)) {
            return c6510s;
        }
        C4486B c4486b = new C4486B();
        C4508i c4508i = c6510s.f26278e;
        AbstractC5444k.m9028h(c4508i, "data");
        c4486b.m7544c(c4508i.f17453a);
        ((LinkedHashMap) c4486b.f17374a).put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
        return C6510s.m11392b(c6510s, null, null, ConstraintTrackingWorker.class.getName(), c4486b.m7542a(), 0, 0L, 0, 0, 0L, 0, 16777195);
    }

    /* renamed from: s */
    public static void m6481s(StringBuilder sb, Object obj, InterfaceC5042c interfaceC5042c) {
        if (interfaceC5042c != null) {
            sb.append((CharSequence) interfaceC5042c.mo350c(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    /* renamed from: s0 */
    public static final C6510s m6482s0(List list, C6510s c6510s) {
        C6510s c6510s2;
        AbstractC5444k.m9028h(list, "schedulers");
        AbstractC5444k.m9028h(c6510s, "workSpec");
        boolean m7562d = c6510s.f26278e.m7562d("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean m7562d2 = c6510s.f26278e.m7562d("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean m7562d3 = c6510s.f26278e.m7562d("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (!m7562d && m7562d2 && m7562d3) {
            C4486B c4486b = new C4486B();
            C4508i c4508i = c6510s.f26278e;
            AbstractC5444k.m9028h(c4508i, "data");
            c4486b.m7544c(c4508i.f17453a);
            ((LinkedHashMap) c4486b.f17374a).put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", c6510s.f26276c);
            c6510s2 = C6510s.m11392b(c6510s, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", c4486b.m7542a(), 0, 0L, 0, 0, 0L, 0, 16777195);
        } else {
            c6510s2 = c6510s;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (23 <= i8 && i8 < 26) {
            return m6480r0(c6510s2);
        }
        if (i8 <= 22) {
            try {
                Class<?> cls = Class.forName("androidx.work.impl.background.gcm.GcmScheduler");
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (cls.isAssignableFrom(((InterfaceC4745g) it.next()).getClass())) {
                            return m6480r0(c6510s2);
                        }
                    }
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        return c6510s2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6483t(InterfaceC8960r interfaceC8960r, InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        C8958p c8958p;
        int i8;
        try {
            if (abstractC3097c instanceof C8958p) {
                c8958p = (C8958p) abstractC3097c;
                int i9 = c8958p.f37522r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c8958p.f37522r = i9 - Integer.MIN_VALUE;
                    Object obj = c8958p.f37521q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c8958p.f37522r;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        InterfaceC2723j interfaceC2723j = c8958p.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j);
                        if (interfaceC2723j.mo3363z(C7625A.f31439n) != interfaceC8960r) {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                        }
                        c8958p.f37520p = interfaceC5040a;
                        c8958p.f37522r = 1;
                        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c8958p));
                        c7691l.m13310u();
                        ((C8959q) interfaceC8960r).m14960q0(new C0109A(23, c7691l));
                        if (c7691l.m13309t() == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC5040a = c8958p.f37520p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    interfaceC5040a.mo15a();
                    return C0900B.f3255a;
                }
            }
            if (i8 != 0) {
            }
            interfaceC5040a.mo15a();
            return C0900B.f3255a;
        } catch (Throwable th) {
            interfaceC5040a.mo15a();
            throw th;
        }
        c8958p = new C8958p(abstractC3097c);
        Object obj2 = c8958p.f37521q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c8958p.f37522r;
    }

    /* renamed from: u */
    public static final int m6484u(int i8) {
        if (i8 < 8191) {
            return 13;
        }
        if (i8 < 32767) {
            return 15;
        }
        if (i8 < 65535) {
            return 16;
        }
        return i8 < 262143 ? 18 : 255;
    }

    /* renamed from: v */
    public static final int m6485v(Double d8, List list) {
        AbstractC5444k.m9028h(list, "blocks");
        if (d8 == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i8 = 0;
        loop0: while (true) {
            if (!it.hasNext()) {
                i8 = -1;
                break;
            }
            List list2 = ((C3934p1) it.next()).f14394b;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC5444k.m9021a(((EpisodeItem) it2.next()).getNumber(), d8)) {
                        break loop0;
                    }
                }
            }
            i8++;
        }
        if (i8 < 0) {
            return 0;
        }
        return i8;
    }

    /* renamed from: w */
    public static final int m6486w(List list, EpisodeItem episodeItem) {
        AbstractC5444k.m9028h(list, "blocks");
        if (episodeItem == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i8 = 0;
        loop0: while (true) {
            if (!it.hasNext()) {
                i8 = -1;
                break;
            }
            List list2 = ((C3934p1) it.next()).f14394b;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC5444k.m9023c(((EpisodeItem) it2.next()).getPipeId(), episodeItem.getPipeId())) {
                        break loop0;
                    }
                }
            }
            i8++;
        }
        if (i8 < 0) {
            return 0;
        }
        return i8;
    }

    /* renamed from: x */
    public static long m6487x(boolean z8, int i8, int i9, long j8, long j9, int i10, boolean z9, long j10, long j11, long j12, long j13) {
        AbstractC5147m.m8455z(i9, "backoffPolicy");
        if (j13 != Long.MAX_VALUE && z9) {
            if (i10 != 0) {
                long j14 = j9 + 900000;
                if (j13 < j14) {
                    return j14;
                }
            }
            return j13;
        }
        if (z8) {
            long scalb = i9 == 2 ? j8 * i8 : (long) Math.scalb(j8, i8 - 1);
            if (scalb > 18000000) {
                scalb = 18000000;
            }
            return j9 + scalb;
        }
        if (z9) {
            long j15 = i10 == 0 ? j9 + j10 : j9 + j12;
            return (j11 == j12 || i10 != 0) ? j15 : (j12 - j11) + j15;
        }
        if (j9 == -1) {
            return Long.MAX_VALUE;
        }
        return j9 + j10;
    }

    /* renamed from: y */
    public static void m6488y(Object obj, boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: z */
    public static void m6489z(boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: p0 */
    public abstract void mo6490p0(C6789M c6789m, C6789M c6789m2, Window window, View view, boolean z8, boolean z9);

    /* renamed from: r */
    public void mo6491r(Window window) {
    }
}
