package p095L;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p026D.C0513u;
import p044F0.InterfaceC1041r;
import p057G4.AbstractC1243A;
import p070I0.InterfaceC1614j1;
import p078J.C1825P0;
import p078J.C1860h0;
import p078J.EnumC1837W;
import p112N.C3117N;
import p129P.AbstractC3489c;
import p137Q0.C3611G;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p186V6.InterfaceC5042c;
import p189W0.C5175A;
import p189W0.C5187a;
import p189W0.C5194h;
import p189W0.InterfaceC5196j;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p266e7.C7047n;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: L.u */
/* loaded from: classes3.dex */
public final class C2768u {

    /* renamed from: a */
    public static final C2768u f9795a = new C2768u();

    /* renamed from: C */
    private final void m4997C(C1860h0 c1860h0, SelectGesture selectGesture, C3117N c3117n) {
        RectF selectionArea;
        int granularity;
        if (c3117n != null) {
            selectionArea = selectGesture.getSelectionArea();
            C10334d m11707T = AbstractC6577C.m11707T(selectionArea);
            granularity = selectGesture.getGranularity();
            long m13607v = AbstractC7972S3.m13607v(c1860h0, m11707T, m5001G(granularity));
            C1860h0 c1860h02 = c3117n.f11163d;
            if (c1860h02 != null) {
                c1860h02.m3923f(m13607v);
            }
            C1860h0 c1860h03 = c3117n.f11163d;
            if (c1860h03 != null) {
                c1860h03.m3922e(C3616L.f13119b);
            }
            if (C3616L.m6717b(m13607v)) {
                return;
            }
            c3117n.m5526p(false);
            c3117n.m5524n(EnumC1837W.f6573m);
        }
    }

    /* renamed from: D */
    private final void m4998D(AbstractC2747G abstractC2747G, SelectGesture selectGesture, AbstractC2746F abstractC2746F) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        AbstractC6577C.m11707T(selectionArea);
        granularity = selectGesture.getGranularity();
        m5001G(granularity);
        throw null;
    }

    /* renamed from: E */
    private final void m4999E(C1860h0 c1860h0, SelectRangeGesture selectRangeGesture, C3117N c3117n) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        if (c3117n != null) {
            selectionStartArea = selectRangeGesture.getSelectionStartArea();
            C10334d m11707T = AbstractC6577C.m11707T(selectionStartArea);
            selectionEndArea = selectRangeGesture.getSelectionEndArea();
            C10334d m11707T2 = AbstractC6577C.m11707T(selectionEndArea);
            granularity = selectRangeGesture.getGranularity();
            long m13594i = AbstractC7972S3.m13594i(c1860h0, m11707T, m11707T2, m5001G(granularity));
            C1860h0 c1860h02 = c3117n.f11163d;
            if (c1860h02 != null) {
                c1860h02.m3923f(m13594i);
            }
            C1860h0 c1860h03 = c3117n.f11163d;
            if (c1860h03 != null) {
                c1860h03.m3922e(C3616L.f13119b);
            }
            if (C3616L.m6717b(m13594i)) {
                return;
            }
            c3117n.m5526p(false);
            c3117n.m5524n(EnumC1837W.f6573m);
        }
    }

    /* renamed from: F */
    private final void m5000F(AbstractC2747G abstractC2747G, SelectRangeGesture selectRangeGesture, AbstractC2746F abstractC2746F) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        AbstractC6577C.m11707T(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        AbstractC6577C.m11707T(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        m5001G(granularity);
        throw null;
    }

    /* renamed from: G */
    private final int m5001G(int i8) {
        return i8 != 1 ? 0 : 1;
    }

    /* renamed from: a */
    private final int m5002a(AbstractC2747G abstractC2747G, HandwritingGesture handwritingGesture) {
        throw null;
    }

    /* renamed from: b */
    private final int m5003b(HandwritingGesture handwritingGesture, InterfaceC5042c interfaceC5042c) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        interfaceC5042c.mo350c(new C5187a(fallbackText, 1));
        return 5;
    }

    /* renamed from: c */
    private final int m5004c(C1860h0 c1860h0, DeleteGesture deleteGesture, C3625f c3625f, InterfaceC5042c interfaceC5042c) {
        int granularity;
        RectF deletionArea;
        granularity = deleteGesture.getGranularity();
        int m5001G = m5001G(granularity);
        deletionArea = deleteGesture.getDeletionArea();
        long m13607v = AbstractC7972S3.m13607v(c1860h0, AbstractC6577C.m11707T(deletionArea), m5001G);
        if (C3616L.m6717b(m13607v)) {
            return f9795a.m5003b(AbstractC2765r.m4985o(deleteGesture), interfaceC5042c);
        }
        m5009h(m13607v, c3625f, m5001G == 1, interfaceC5042c);
        return 1;
    }

    /* renamed from: d */
    private final int m5005d(AbstractC2747G abstractC2747G, DeleteGesture deleteGesture, AbstractC2746F abstractC2746F) {
        int granularity;
        RectF deletionArea;
        granularity = deleteGesture.getGranularity();
        m5001G(granularity);
        deletionArea = deleteGesture.getDeletionArea();
        AbstractC6577C.m11707T(deletionArea);
        throw null;
    }

    /* renamed from: e */
    private final int m5006e(C1860h0 c1860h0, DeleteRangeGesture deleteRangeGesture, C3625f c3625f, InterfaceC5042c interfaceC5042c) {
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        granularity = deleteRangeGesture.getGranularity();
        int m5001G = m5001G(granularity);
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        C10334d m11707T = AbstractC6577C.m11707T(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        long m13594i = AbstractC7972S3.m13594i(c1860h0, m11707T, AbstractC6577C.m11707T(deletionEndArea), m5001G);
        if (C3616L.m6717b(m13594i)) {
            return f9795a.m5003b(AbstractC2765r.m4985o(deleteRangeGesture), interfaceC5042c);
        }
        m5009h(m13594i, c3625f, m5001G == 1, interfaceC5042c);
        return 1;
    }

    /* renamed from: f */
    private final int m5007f(AbstractC2747G abstractC2747G, DeleteRangeGesture deleteRangeGesture, AbstractC2746F abstractC2746F) {
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        granularity = deleteRangeGesture.getGranularity();
        m5001G(granularity);
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        AbstractC6577C.m11707T(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        AbstractC6577C.m11707T(deletionEndArea);
        throw null;
    }

    /* renamed from: g */
    private final void m5008g(AbstractC2747G abstractC2747G, long j8, boolean z8) {
        if (!z8) {
            throw null;
        }
        throw null;
    }

    /* renamed from: h */
    private final void m5009h(long j8, C3625f c3625f, boolean z8, InterfaceC5042c interfaceC5042c) {
        if (z8) {
            int i8 = C3616L.f13120c;
            int i9 = (int) (j8 >> 32);
            int i10 = (int) (j8 & 4294967295L);
            int codePointBefore = i9 > 0 ? Character.codePointBefore(c3625f, i9) : 10;
            int codePointAt = i10 < c3625f.f13147m.length() ? Character.codePointAt(c3625f, i10) : 10;
            if (AbstractC7972S3.m13572C(codePointBefore) && (AbstractC7972S3.m13571B(codePointAt) || AbstractC7972S3.m13570A(codePointAt))) {
                do {
                    i9 -= Character.charCount(codePointBefore);
                    if (i9 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(c3625f, i9);
                    }
                } while (AbstractC7972S3.m13572C(codePointBefore));
                j8 = AbstractC3489c.m6471m(i9, i10);
            } else if (AbstractC7972S3.m13572C(codePointAt) && (AbstractC7972S3.m13571B(codePointBefore) || AbstractC7972S3.m13570A(codePointBefore))) {
                do {
                    i10 += Character.charCount(codePointAt);
                    if (i10 == c3625f.f13147m.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(c3625f, i10);
                    }
                } while (AbstractC7972S3.m13572C(codePointAt));
                j8 = AbstractC3489c.m6471m(i9, i10);
            }
        }
        int i11 = (int) (4294967295L & j8);
        interfaceC5042c.mo350c(new C2769v(new InterfaceC5196j[]{new C5175A(i11, i11), new C5194h(C3616L.m6718c(j8), 0)}));
    }

    /* renamed from: k */
    private final int m5010k(C1860h0 c1860h0, InsertGesture insertGesture, InterfaceC1614j1 interfaceC1614j1, InterfaceC5042c interfaceC5042c) {
        PointF insertionPoint;
        int i8;
        C1825P0 m3921d;
        String textToInsert;
        long mo2094s;
        int m13605t;
        if (interfaceC1614j1 == null) {
            return m5003b(AbstractC2765r.m4985o(insertGesture), interfaceC5042c);
        }
        insertionPoint = insertGesture.getInsertionPoint();
        long m16042I = AbstractC10102f.m16042I(insertionPoint.x, insertionPoint.y);
        C1825P0 m3921d2 = c1860h0.m3921d();
        if (m3921d2 != null) {
            C3634o c3634o = m3921d2.f6542a.f13106b;
            InterfaceC1041r m3920c = c1860h0.m3920c();
            if (m3920c != null && (m13605t = AbstractC7972S3.m13605t(c3634o, (mo2094s = m3920c.mo2094s(m16042I)), interfaceC1614j1)) != -1) {
                i8 = c3634o.m6758e(C10333c.m16528a((c3634o.m6755b(m13605t) + c3634o.m6757d(m13605t)) / 2.0f, 1, mo2094s));
                if (i8 != -1 || ((m3921d = c1860h0.m3921d()) != null && AbstractC7972S3.m13595j(m3921d.f6542a, i8))) {
                    return m5003b(AbstractC2765r.m4985o(insertGesture), interfaceC5042c);
                }
                textToInsert = insertGesture.getTextToInsert();
                m5012m(i8, textToInsert, interfaceC5042c);
                return 1;
            }
        }
        i8 = -1;
        if (i8 != -1) {
        }
        return m5003b(AbstractC2765r.m4985o(insertGesture), interfaceC5042c);
    }

    /* renamed from: l */
    private final int m5011l(AbstractC2747G abstractC2747G, InsertGesture insertGesture, AbstractC2746F abstractC2746F, InterfaceC1614j1 interfaceC1614j1) {
        PointF insertionPoint;
        insertionPoint = insertGesture.getInsertionPoint();
        AbstractC10102f.m16042I(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    /* renamed from: m */
    private final void m5012m(int i8, String str, InterfaceC5042c interfaceC5042c) {
        interfaceC5042c.mo350c(new C2769v(new InterfaceC5196j[]{new C5175A(i8, i8), new C5187a(str, 1)}));
    }

    /* renamed from: n */
    private final int m5013n(C1860h0 c1860h0, JoinOrSplitGesture joinOrSplitGesture, C3625f c3625f, InterfaceC1614j1 interfaceC1614j1, InterfaceC5042c interfaceC5042c) {
        PointF joinOrSplitPoint;
        int i8;
        C1825P0 m3921d;
        long mo2094s;
        int m13605t;
        if (interfaceC1614j1 == null) {
            return m5003b(AbstractC2765r.m4985o(joinOrSplitGesture), interfaceC5042c);
        }
        joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long m16042I = AbstractC10102f.m16042I(joinOrSplitPoint.x, joinOrSplitPoint.y);
        C1825P0 m3921d2 = c1860h0.m3921d();
        if (m3921d2 != null) {
            C3634o c3634o = m3921d2.f6542a.f13106b;
            InterfaceC1041r m3920c = c1860h0.m3920c();
            if (m3920c != null && (m13605t = AbstractC7972S3.m13605t(c3634o, (mo2094s = m3920c.mo2094s(m16042I)), interfaceC1614j1)) != -1) {
                i8 = c3634o.m6758e(C10333c.m16528a((c3634o.m6755b(m13605t) + c3634o.m6757d(m13605t)) / 2.0f, 1, mo2094s));
                if (i8 != -1 || ((m3921d = c1860h0.m3921d()) != null && AbstractC7972S3.m13595j(m3921d.f6542a, i8))) {
                    return m5003b(AbstractC2765r.m4985o(joinOrSplitGesture), interfaceC5042c);
                }
                int i9 = i8;
                while (i9 > 0) {
                    int codePointBefore = Character.codePointBefore(c3625f, i9);
                    if (!AbstractC7972S3.m13571B(codePointBefore)) {
                        break;
                    }
                    i9 -= Character.charCount(codePointBefore);
                }
                while (i8 < c3625f.f13147m.length()) {
                    int codePointAt = Character.codePointAt(c3625f, i8);
                    if (!AbstractC7972S3.m13571B(codePointAt)) {
                        break;
                    }
                    i8 += Character.charCount(codePointAt);
                }
                long m6471m = AbstractC3489c.m6471m(i9, i8);
                if (C3616L.m6717b(m6471m)) {
                    m5012m((int) (m6471m >> 32), " ", interfaceC5042c);
                    return 1;
                }
                m5009h(m6471m, c3625f, false, interfaceC5042c);
                return 1;
            }
        }
        i8 = -1;
        if (i8 != -1) {
        }
        return m5003b(AbstractC2765r.m4985o(joinOrSplitGesture), interfaceC5042c);
    }

    /* renamed from: o */
    private final int m5014o(AbstractC2747G abstractC2747G, JoinOrSplitGesture joinOrSplitGesture, AbstractC2746F abstractC2746F, InterfaceC1614j1 interfaceC1614j1) {
        throw null;
    }

    /* renamed from: p */
    private final int m5015p(C1860h0 c1860h0, RemoveSpaceGesture removeSpaceGesture, C3625f c3625f, InterfaceC1614j1 interfaceC1614j1, InterfaceC5042c interfaceC5042c) {
        PointF startPoint;
        PointF endPoint;
        long j8;
        int i8;
        C1825P0 m3921d = c1860h0.m3921d();
        C3613I c3613i = m3921d != null ? m3921d.f6542a : null;
        startPoint = removeSpaceGesture.getStartPoint();
        long m16042I = AbstractC10102f.m16042I(startPoint.x, startPoint.y);
        endPoint = removeSpaceGesture.getEndPoint();
        long m16042I2 = AbstractC10102f.m16042I(endPoint.x, endPoint.y);
        InterfaceC1041r m3920c = c1860h0.m3920c();
        if (c3613i == null || m3920c == null) {
            j8 = C3616L.f13119b;
        } else {
            long mo2094s = m3920c.mo2094s(m16042I);
            long mo2094s2 = m3920c.mo2094s(m16042I2);
            C3634o c3634o = c3613i.f13106b;
            int m13605t = AbstractC7972S3.m13605t(c3634o, mo2094s, interfaceC1614j1);
            int m13605t2 = AbstractC7972S3.m13605t(c3634o, mo2094s2, interfaceC1614j1);
            if (m13605t != -1) {
                if (m13605t2 != -1) {
                    m13605t = Math.min(m13605t, m13605t2);
                }
                m13605t2 = m13605t;
            } else if (m13605t2 == -1) {
                j8 = C3616L.f13119b;
            }
            float m6755b = (c3634o.m6755b(m13605t2) + c3634o.m6757d(m13605t2)) / 2;
            j8 = c3634o.m6759f(new C10334d(Math.min(C10333c.m16533f(mo2094s), C10333c.m16533f(mo2094s2)), m6755b - 0.1f, Math.max(C10333c.m16533f(mo2094s), C10333c.m16533f(mo2094s2)), m6755b + 0.1f), 0, C3611G.f13093a);
        }
        if (C3616L.m6717b(j8)) {
            return f9795a.m5003b(AbstractC2765r.m4985o(removeSpaceGesture), interfaceC5042c);
        }
        C5455v c5455v = new C5455v();
        c5455v.f22111m = -1;
        C5455v c5455v2 = new C5455v();
        c5455v2.f22111m = -1;
        String m12326f = new C7047n("\\s+").m12326f(new C0513u(c5455v, 11, c5455v2), c3625f.subSequence(C3616L.m6720e(j8), C3616L.m6719d(j8)).f13147m);
        int i9 = c5455v.f22111m;
        if (i9 == -1 || (i8 = c5455v2.f22111m) == -1) {
            return m5003b(AbstractC2765r.m4985o(removeSpaceGesture), interfaceC5042c);
        }
        int i10 = (int) (j8 >> 32);
        String substring = m12326f.substring(i9, m12326f.length() - (C3616L.m6718c(j8) - c5455v2.f22111m));
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        interfaceC5042c.mo350c(new C2769v(new InterfaceC5196j[]{new C5175A(i10 + i9, i10 + i8), new C5187a(substring, 1)}));
        return 1;
    }

    /* renamed from: q */
    private final int m5016q(AbstractC2747G abstractC2747G, RemoveSpaceGesture removeSpaceGesture, AbstractC2746F abstractC2746F, InterfaceC1614j1 interfaceC1614j1) {
        throw null;
    }

    /* renamed from: r */
    private final int m5017r(C1860h0 c1860h0, SelectGesture selectGesture, C3117N c3117n, InterfaceC5042c interfaceC5042c) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        C10334d m11707T = AbstractC6577C.m11707T(selectionArea);
        granularity = selectGesture.getGranularity();
        long m13607v = AbstractC7972S3.m13607v(c1860h0, m11707T, m5001G(granularity));
        if (C3616L.m6717b(m13607v)) {
            return f9795a.m5003b(AbstractC2765r.m4985o(selectGesture), interfaceC5042c);
        }
        m5021v(m13607v, c3117n, interfaceC5042c);
        return 1;
    }

    /* renamed from: s */
    private final int m5018s(AbstractC2747G abstractC2747G, SelectGesture selectGesture, AbstractC2746F abstractC2746F) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        AbstractC6577C.m11707T(selectionArea);
        granularity = selectGesture.getGranularity();
        m5001G(granularity);
        throw null;
    }

    /* renamed from: t */
    private final int m5019t(C1860h0 c1860h0, SelectRangeGesture selectRangeGesture, C3117N c3117n, InterfaceC5042c interfaceC5042c) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        C10334d m11707T = AbstractC6577C.m11707T(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        C10334d m11707T2 = AbstractC6577C.m11707T(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        long m13594i = AbstractC7972S3.m13594i(c1860h0, m11707T, m11707T2, m5001G(granularity));
        if (C3616L.m6717b(m13594i)) {
            return f9795a.m5003b(AbstractC2765r.m4985o(selectRangeGesture), interfaceC5042c);
        }
        m5021v(m13594i, c3117n, interfaceC5042c);
        return 1;
    }

    /* renamed from: u */
    private final int m5020u(AbstractC2747G abstractC2747G, SelectRangeGesture selectRangeGesture, AbstractC2746F abstractC2746F) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        AbstractC6577C.m11707T(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        AbstractC6577C.m11707T(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        m5001G(granularity);
        throw null;
    }

    /* renamed from: v */
    private final void m5021v(long j8, C3117N c3117n, InterfaceC5042c interfaceC5042c) {
        int i8 = C3616L.f13120c;
        interfaceC5042c.mo350c(new C5175A((int) (j8 >> 32), (int) (j8 & 4294967295L)));
        if (c3117n != null) {
            c3117n.m5516f(true);
        }
    }

    /* renamed from: w */
    private final void m5022w(C1860h0 c1860h0, DeleteGesture deleteGesture, C3117N c3117n) {
        RectF deletionArea;
        int granularity;
        if (c3117n != null) {
            deletionArea = deleteGesture.getDeletionArea();
            C10334d m11707T = AbstractC6577C.m11707T(deletionArea);
            granularity = deleteGesture.getGranularity();
            long m13607v = AbstractC7972S3.m13607v(c1860h0, m11707T, m5001G(granularity));
            C1860h0 c1860h02 = c3117n.f11163d;
            if (c1860h02 != null) {
                c1860h02.m3922e(m13607v);
            }
            C1860h0 c1860h03 = c3117n.f11163d;
            if (c1860h03 != null) {
                c1860h03.m3923f(C3616L.f13119b);
            }
            if (C3616L.m6717b(m13607v)) {
                return;
            }
            c3117n.m5526p(false);
            c3117n.m5524n(EnumC1837W.f6573m);
        }
    }

    /* renamed from: x */
    private final void m5023x(AbstractC2747G abstractC2747G, DeleteGesture deleteGesture, AbstractC2746F abstractC2746F) {
        RectF deletionArea;
        int granularity;
        deletionArea = deleteGesture.getDeletionArea();
        AbstractC6577C.m11707T(deletionArea);
        granularity = deleteGesture.getGranularity();
        m5001G(granularity);
        throw null;
    }

    /* renamed from: y */
    private final void m5024y(C1860h0 c1860h0, DeleteRangeGesture deleteRangeGesture, C3117N c3117n) {
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        if (c3117n != null) {
            deletionStartArea = deleteRangeGesture.getDeletionStartArea();
            C10334d m11707T = AbstractC6577C.m11707T(deletionStartArea);
            deletionEndArea = deleteRangeGesture.getDeletionEndArea();
            C10334d m11707T2 = AbstractC6577C.m11707T(deletionEndArea);
            granularity = deleteRangeGesture.getGranularity();
            long m13594i = AbstractC7972S3.m13594i(c1860h0, m11707T, m11707T2, m5001G(granularity));
            C1860h0 c1860h02 = c3117n.f11163d;
            if (c1860h02 != null) {
                c1860h02.m3922e(m13594i);
            }
            C1860h0 c1860h03 = c3117n.f11163d;
            if (c1860h03 != null) {
                c1860h03.m3923f(C3616L.f13119b);
            }
            if (C3616L.m6717b(m13594i)) {
                return;
            }
            c3117n.m5526p(false);
            c3117n.m5524n(EnumC1837W.f6573m);
        }
    }

    /* renamed from: z */
    private final void m5025z(AbstractC2747G abstractC2747G, DeleteRangeGesture deleteRangeGesture, AbstractC2746F abstractC2746F) {
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        AbstractC6577C.m11707T(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        AbstractC6577C.m11707T(deletionEndArea);
        granularity = deleteRangeGesture.getGranularity();
        m5001G(granularity);
        throw null;
    }

    /* renamed from: A */
    public final boolean m5026A(C1860h0 c1860h0, PreviewableHandwritingGesture previewableHandwritingGesture, C3117N c3117n, CancellationSignal cancellationSignal) {
        C3612H c3612h;
        C3625f c3625f = c1860h0.f6651j;
        if (c3625f == null) {
            return false;
        }
        C1825P0 m3921d = c1860h0.m3921d();
        if (!c3625f.equals((m3921d == null || (c3612h = m3921d.f6542a.f13105a) == null) ? null : c3612h.f13095a)) {
            return false;
        }
        if (AbstractC2765r.m4991u(previewableHandwritingGesture)) {
            m4997C(c1860h0, AbstractC2765r.m4986p(previewableHandwritingGesture), c3117n);
        } else if (AbstractC1243A.m2649q(previewableHandwritingGesture)) {
            m5022w(c1860h0, AbstractC1243A.m2638f(previewableHandwritingGesture), c3117n);
        } else if (AbstractC1243A.m2653u(previewableHandwritingGesture)) {
            m4999E(c1860h0, AbstractC1243A.m2643k(previewableHandwritingGesture), c3117n);
        } else {
            if (!AbstractC1243A.m2655w(previewableHandwritingGesture)) {
                return false;
            }
            m5024y(c1860h0, AbstractC1243A.m2639g(previewableHandwritingGesture), c3117n);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new C2766s(0, c3117n));
        return true;
    }

    /* renamed from: B */
    public final boolean m5027B(AbstractC2747G abstractC2747G, PreviewableHandwritingGesture previewableHandwritingGesture, AbstractC2746F abstractC2746F, CancellationSignal cancellationSignal) {
        if (AbstractC2765r.m4991u(previewableHandwritingGesture)) {
            m4998D(abstractC2747G, AbstractC2765r.m4986p(previewableHandwritingGesture), abstractC2746F);
        } else if (AbstractC1243A.m2649q(previewableHandwritingGesture)) {
            m5023x(abstractC2747G, AbstractC1243A.m2638f(previewableHandwritingGesture), abstractC2746F);
        } else if (AbstractC1243A.m2653u(previewableHandwritingGesture)) {
            m5000F(abstractC2747G, AbstractC1243A.m2643k(previewableHandwritingGesture), abstractC2746F);
        } else {
            if (!AbstractC1243A.m2655w(previewableHandwritingGesture)) {
                return false;
            }
            m5025z(abstractC2747G, AbstractC1243A.m2639g(previewableHandwritingGesture), abstractC2746F);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new C2767t());
        return true;
    }

    /* renamed from: i */
    public final int m5028i(C1860h0 c1860h0, HandwritingGesture handwritingGesture, C3117N c3117n, InterfaceC1614j1 interfaceC1614j1, InterfaceC5042c interfaceC5042c) {
        C3612H c3612h;
        C3625f c3625f = c1860h0.f6651j;
        if (c3625f == null) {
            return 3;
        }
        C1825P0 m3921d = c1860h0.m3921d();
        if (!c3625f.equals((m3921d == null || (c3612h = m3921d.f6542a.f13105a) == null) ? null : c3612h.f13095a)) {
            return 3;
        }
        if (AbstractC2765r.m4991u(handwritingGesture)) {
            return m5017r(c1860h0, AbstractC2765r.m4986p(handwritingGesture), c3117n, interfaceC5042c);
        }
        if (AbstractC1243A.m2649q(handwritingGesture)) {
            return m5004c(c1860h0, AbstractC1243A.m2638f(handwritingGesture), c3625f, interfaceC5042c);
        }
        if (AbstractC1243A.m2653u(handwritingGesture)) {
            return m5019t(c1860h0, AbstractC1243A.m2643k(handwritingGesture), c3117n, interfaceC5042c);
        }
        if (AbstractC1243A.m2655w(handwritingGesture)) {
            return m5006e(c1860h0, AbstractC1243A.m2639g(handwritingGesture), c3625f, interfaceC5042c);
        }
        if (AbstractC1243A.m2631C(handwritingGesture)) {
            return m5013n(c1860h0, AbstractC1243A.m2641i(handwritingGesture), c3625f, interfaceC1614j1, interfaceC5042c);
        }
        if (AbstractC1243A.m2657y(handwritingGesture)) {
            return m5010k(c1860h0, AbstractC1243A.m2640h(handwritingGesture), interfaceC1614j1, interfaceC5042c);
        }
        if (AbstractC1243A.m2629A(handwritingGesture)) {
            return m5015p(c1860h0, AbstractC1243A.m2642j(handwritingGesture), c3625f, interfaceC1614j1, interfaceC5042c);
        }
        return 2;
    }

    /* renamed from: j */
    public final int m5029j(AbstractC2747G abstractC2747G, HandwritingGesture handwritingGesture, AbstractC2746F abstractC2746F, InterfaceC1614j1 interfaceC1614j1) {
        if (AbstractC2765r.m4991u(handwritingGesture)) {
            return m5018s(abstractC2747G, AbstractC2765r.m4986p(handwritingGesture), abstractC2746F);
        }
        if (AbstractC1243A.m2649q(handwritingGesture)) {
            return m5005d(abstractC2747G, AbstractC1243A.m2638f(handwritingGesture), abstractC2746F);
        }
        if (AbstractC1243A.m2653u(handwritingGesture)) {
            return m5020u(abstractC2747G, AbstractC1243A.m2643k(handwritingGesture), abstractC2746F);
        }
        if (AbstractC1243A.m2655w(handwritingGesture)) {
            return m5007f(abstractC2747G, AbstractC1243A.m2639g(handwritingGesture), abstractC2746F);
        }
        if (AbstractC1243A.m2631C(handwritingGesture)) {
            return m5014o(abstractC2747G, AbstractC1243A.m2641i(handwritingGesture), abstractC2746F, interfaceC1614j1);
        }
        if (AbstractC1243A.m2657y(handwritingGesture)) {
            return m5011l(abstractC2747G, AbstractC1243A.m2640h(handwritingGesture), abstractC2746F, interfaceC1614j1);
        }
        if (AbstractC1243A.m2629A(handwritingGesture)) {
            return m5016q(abstractC2747G, AbstractC1243A.m2642j(handwritingGesture), abstractC2746F, interfaceC1614j1);
        }
        return 2;
    }
}
