package p004A3;

import android.view.KeyEvent;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import org.chromium.net.UrlRequest;
import p003A2.RunnableC0045N;
import p026D.C0488K;
import p026D.C0507o;
import p026D.C0508p;
import p035E.C0666X;
import p035E.C0698o0;
import p041E6.C0900B;
import p041E6.C0907f;
import p062H0.AbstractC1364U;
import p062H0.C1351G;
import p062H0.C1363T;
import p062H0.C1403q0;
import p070I0.C1556L;
import p070I0.C1590b1;
import p070I0.C1596d1;
import p070I0.C1655x0;
import p070I0.C1660z;
import p070I0.InterfaceC1599e1;
import p078J.C1825P0;
import p078J.C1832T0;
import p078J.C1860h0;
import p078J.C1882s0;
import p078J.EnumC1835V;
import p112N.AbstractC3120Q;
import p112N.C3117N;
import p121O0.C3221i;
import p121O0.C3228p;
import p129P.AbstractC3487a;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3622c;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p162T.C4221B2;
import p162T.C4391m1;
import p162T.EnumC4226C2;
import p174U3.AbstractC4748j;
import p174U3.C4757s;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5083F;
import p188W.InterfaceC5122Z;
import p189W0.C5176B;
import p189W0.C5199m;
import p189W0.C5200n;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p241b7.C6434f;
import p244c1.C6457l;
import p269f1.AbstractC7080g;
import p277g0.C7365r;
import p293h7.AbstractC7635F;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p342n0.C10257p;
import p350o0.C10333c;
import p401u1.C11212g;
import p445z3.C12391m;

/* renamed from: A3.k */
/* loaded from: classes3.dex */
public final class C0137k extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f513n;

    /* renamed from: o */
    public final /* synthetic */ Object f514o;

    /* renamed from: p */
    public final /* synthetic */ Object f515p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0137k(InterfaceC5042c interfaceC5042c, WorkDatabase workDatabase) {
        super(0);
        this.f513n = 13;
        this.f514o = (AbstractC5445l) interfaceC5042c;
        this.f515p = workDatabase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c6, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r6.f20869c, ((p189W0.C5176B) r5.getValue()).f20869c) == false) goto L82;
     */
    /* JADX WARN: Type inference failed for: r0v12, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r0v15, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r2v13, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r6v18, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r8v2, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        boolean dispatchKeyEvent;
        C3228p c3228p;
        C1351G c1351g;
        C3625f m6743f;
        long j8;
        long j9;
        C1825P0 m3921d;
        C1860h0 c1860h0;
        C3625f c3625f;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f515p;
        Object obj2 = this.f514o;
        switch (this.f513n) {
            case 0:
                ((C0148v) obj2).mo364e((C12391m) obj, false);
                return c0900b;
            case 1:
                C0507o c0507o = (C0507o) ((C5083F) obj2).getValue();
                C0488K c0488k = (C0488K) obj;
                return new C0508p(c0488k, c0507o, new C0698o0((C6434f) ((C0666X) c0488k.f1735b.f1702e).getValue(), c0507o));
            case 2:
                InterfaceC5042c mo973n = ((C1403q0) obj2).f4910m.mo973n();
                if (mo973n != null) {
                    AbstractC1364U abstractC1364U = (AbstractC1364U) obj;
                    abstractC1364U.getClass();
                    mo973n.mo350c(new C1363T(abstractC1364U));
                }
                return c0900b;
            case 3:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj);
                return Boolean.valueOf(dispatchKeyEvent);
            case 4:
                C1660z c1660z = (C1660z) obj2;
                AbstractC7080g abstractC7080g = (AbstractC7080g) obj;
                c1660z.getAndroidViewsHandler$ui_release().removeViewInLayout(abstractC7080g);
                AbstractC5433A.m9009c(c1660z.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(c1660z.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(abstractC7080g));
                abstractC7080g.setImportantForAccessibility(0);
                return c0900b;
            case 5:
                C1590b1 c1590b1 = (C1590b1) obj2;
                C3221i c3221i = c1590b1.f5609q;
                C3221i c3221i2 = c1590b1.f5610r;
                Float f8 = c1590b1.f5607o;
                Float f9 = c1590b1.f5608p;
                float floatValue = (c3221i == null || f8 == null) ? 0.0f : ((Number) c3221i.f11592a.mo15a()).floatValue() - f8.floatValue();
                float floatValue2 = (c3221i2 == null || f9 == null) ? 0.0f : ((Number) c3221i2.f11592a.mo15a()).floatValue() - f9.floatValue();
                if (floatValue != 0.0f || floatValue2 != 0.0f) {
                    C1556L c1556l = (C1556L) obj;
                    int m3299D = c1556l.m3299D(c1590b1.f5605m);
                    C1596d1 c1596d1 = (C1596d1) c1556l.m3321t().m17424f(c1556l.f5481n);
                    if (c1596d1 != null) {
                        try {
                            C11212g c11212g = c1556l.f5482o;
                            if (c11212g != null) {
                                c11212g.f47666a.setBoundsInScreen(c1556l.m3312k(c1596d1));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    c1556l.f5471d.invalidate();
                    C1596d1 c1596d12 = (C1596d1) c1556l.m3321t().m17424f(m3299D);
                    if (c1596d12 != null && (c3228p = c1596d12.f5629a) != null && (c1351g = c3228p.f11630c) != null) {
                        if (c3221i != null) {
                            c1556l.f5484q.m17427i(m3299D, c3221i);
                        }
                        if (c3221i2 != null) {
                            c1556l.f5485r.m17427i(m3299D, c3221i2);
                        }
                        c1556l.m3325z(c1351g);
                    }
                }
                if (c3221i != null) {
                    c1590b1.f5607o = (Float) c3221i.f11592a.mo15a();
                }
                if (c3221i2 != null) {
                    c1590b1.f5608p = (Float) c3221i2.f11592a.mo15a();
                }
                return c0900b;
            case 6:
                C5176B c5176b = (C5176B) obj2;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj;
                if (C3616L.m6716a(c5176b.f20868b, ((C5176B) interfaceC5122Z.getValue()).f20868b)) {
                    break;
                }
                interfaceC5122Z.setValue(c5176b);
                return c0900b;
            case 7:
                C1832T0 c1832t0 = (C1832T0) obj2;
                if (c1832t0 != null) {
                    C7365r c7365r = c1832t0.f6561d;
                    if (c7365r.isEmpty()) {
                        m6743f = c1832t0.f6560c;
                    } else {
                        C3622c c3622c = new C3622c();
                        c3622c.m6739b(c1832t0.f6558a);
                        C1882s0 c1882s0 = new C1882s0(c3622c);
                        int size = c7365r.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            ((InterfaceC5042c) c7365r.get(i8)).mo350c(c1882s0);
                        }
                        m6743f = c3622c.m6743f();
                    }
                    c1832t0.f6560c = m6743f;
                    if (m6743f != null) {
                        return m6743f;
                    }
                }
                return (C3625f) obj;
            case 8:
                ((C1860h0) obj2).f6662u.mo350c(new C5199m(((C5200n) obj).f20945e));
                return Boolean.TRUE;
            case 9:
                C1860h0 c1860h02 = (C1860h0) obj2;
                if (c1860h02.m3919b()) {
                    InterfaceC1599e1 interfaceC1599e1 = c1860h02.f6644c;
                    if (interfaceC1599e1 != null) {
                        ((C1655x0) interfaceC1599e1).m3564b();
                    }
                } else {
                    ((C10257p) obj).m16366b();
                }
                return Boolean.TRUE;
            case 10:
                long j10 = ((C6457l) ((InterfaceC5122Z) obj).getValue()).f25998a;
                C3117N c3117n = (C3117N) obj2;
                C10333c m5517g = c3117n.m5517g();
                if (m5517g != null) {
                    C1860h0 c1860h03 = c3117n.f11163d;
                    C3625f c3625f2 = c1860h03 != null ? c1860h03.f6642a.f6786a : null;
                    if (c3625f2 != null && c3625f2.f13147m.length() != 0) {
                        EnumC1835V enumC1835V = (EnumC1835V) c3117n.f11175p.getValue();
                        int i9 = enumC1835V == null ? -1 : AbstractC3120Q.f11187a[enumC1835V.ordinal()];
                        if (i9 != -1) {
                            if (i9 == 1 || i9 == 2) {
                                long j11 = c3117n.m5520j().f20868b;
                                int i10 = C3616L.f13120c;
                                j9 = j11 >> 32;
                            } else {
                                if (i9 != 3) {
                                    throw new C0907f();
                                }
                                long j12 = c3117n.m5520j().f20868b;
                                int i11 = C3616L.f13120c;
                                j9 = j12 & 4294967295L;
                            }
                            int i12 = (int) j9;
                            C1860h0 c1860h04 = c3117n.f11163d;
                            if (c1860h04 != null && (m3921d = c1860h04.m3921d()) != null && (c1860h0 = c3117n.f11163d) != null && (c3625f = c1860h0.f6642a.f6786a) != null) {
                                int m6301E = AbstractC3487a.m6301E(c3117n.f11161b.mo3886e(i12), 0, c3625f.f13147m.length());
                                float m16533f = C10333c.m16533f(m3921d.m3876d(m5517g.f44133a));
                                C3613I c3613i = m3921d.f6542a;
                                int m6703f = c3613i.m6703f(m6301E);
                                float m6704g = c3613i.m6704g(m6703f);
                                float m6705h = c3613i.m6705h(m6703f);
                                float m6300D = AbstractC3487a.m6300D(m16533f, Math.min(m6704g, m6705h), Math.max(m6704g, m6705h));
                                if (C6457l.m11147a(j10, 0L) || Math.abs(m16533f - m6300D) <= ((int) (j10 >> 32)) / 2) {
                                    C3634o c3634o = c3613i.f13106b;
                                    float m6757d = c3634o.m6757d(m6703f);
                                    j8 = AbstractC10102f.m16042I(m6300D, ((c3634o.m6755b(m6703f) - m6757d) / 2) + m6757d);
                                    return new C10333c(j8);
                                }
                            }
                        }
                    }
                }
                j8 = 9205357640488583168L;
                return new C10333c(j8);
            case 11:
                C4221B2 c4221b2 = (C4221B2) obj2;
                if (((Boolean) c4221b2.f15815b.f17952d.mo350c(EnumC4226C2.f15832o)).booleanValue()) {
                    AbstractC7635F.m13243x((C10207e) obj, null, null, new C4391m1(c4221b2, null), 3);
                }
                return Boolean.TRUE;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C4757s c4757s = (C4757s) obj2;
                WorkDatabase workDatabase = c4757s.f18820c;
                AbstractC5444k.m9027g(workDatabase, "workManagerImpl.workDatabase");
                workDatabase.m10826p(new RunnableC0045N(c4757s, 21, (UUID) obj));
                AbstractC4748j.m7845b(c4757s.f18819b, c4757s.f18820c, c4757s.f18822e);
                return c0900b;
            default:
                return ((AbstractC5445l) obj2).mo350c((WorkDatabase) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0137k(Object obj, int i8, Object obj2) {
        super(0);
        this.f513n = i8;
        this.f514o = obj;
        this.f515p = obj2;
    }
}
