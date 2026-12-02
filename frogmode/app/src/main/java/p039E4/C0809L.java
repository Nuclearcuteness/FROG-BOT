package p039E4;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p414v7.C11561E;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: E4.L */
/* loaded from: classes3.dex */
public final class C0809L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f2896q;

    /* renamed from: r */
    public Object f2897r;

    /* renamed from: s */
    public ArrayList f2898s;

    /* renamed from: t */
    public int f2899t;

    /* renamed from: u */
    public /* synthetic */ Object f2900u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f2901v;

    /* renamed from: w */
    public final /* synthetic */ ArrayList f2902w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0809L(EnumC12436d enumC12436d, ArrayList arrayList, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2901v = enumC12436d;
        this.f2902w = arrayList;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0809L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0809L c0809l = new C0809L(this.f2901v, this.f2902w, interfaceC2717d);
        c0809l.f2900u = obj;
        return c0809l;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(1:(10:(1:(1:6)(2:32|33))(1:34)|7|8|9|10|(1:12)|13|(3:15|(1:17)(1:25)|18)|26|27)(1:35))(3:61|(1:63)|46)|36|37|38|(1:(2:41|(3:43|(2:45|46)|47)(2:48|49))(2:50|51))(2:52|(1:54)(2:56|57))|9|10|(0)|13|(0)|26|27|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b5, code lost:
    
        if (r4.m19425c0(r1, r10) == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0097, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0091, code lost:
    
        r4 = r1;
        r1 = r11;
        r11 = r0;
        r0 = r4;
        r4 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c6 A[Catch: all -> 0x00d9, TryCatch #2 {all -> 0x00d9, blocks: (B:10:0x00c2, B:12:0x00c6, B:13:0x00db, B:15:0x00e1, B:18:0x0104, B:25:0x00f7, B:31:0x00be), top: B:30:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e1 A[Catch: all -> 0x00d9, TryCatch #2 {all -> 0x00d9, blocks: (B:10:0x00c2, B:12:0x00c6, B:13:0x00db, B:15:0x00e1, B:18:0x0104, B:25:0x00f7, B:31:0x00be), top: B:30:0x00be }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC12436d enumC12436d;
        InterfaceC10723a interfaceC10723a;
        ArrayList arrayList;
        EnumC12436d enumC12436d2;
        List list;
        InterfaceC10723a interfaceC10723a2;
        Object m7903z;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2899t;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f2900u;
            C10725c c10725c = C0812O.f2918f;
            this.f2900u = interfaceC7631D;
            this.f2896q = c10725c;
            enumC12436d = this.f2901v;
            this.f2897r = enumC12436d;
            ArrayList arrayList2 = this.f2902w;
            this.f2898s = arrayList2;
            this.f2899t = 1;
            if (c10725c.m17199d(this) != enumC2975a) {
                interfaceC10723a = c10725c;
                arrayList = arrayList2;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 == 2) {
                list = (List) this.f2897r;
                enumC12436d2 = (EnumC12436d) this.f2896q;
                interfaceC10723a2 = (InterfaceC10723a) this.f2900u;
            } else {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f2897r;
                enumC12436d2 = (EnumC12436d) this.f2896q;
                interfaceC10723a2 = (InterfaceC10723a) this.f2900u;
            }
            try {
                AbstractC4759u.m7881Y(obj);
                m7903z = c0900b;
            } catch (Throwable th) {
                Throwable th2 = th;
                try {
                    m7903z = AbstractC4759u.m7903z(th2);
                    if (!(m7903z instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    ((C10725c) interfaceC10723a2).m17201f(null);
                    return c0900b;
                } catch (Throwable th3) {
                    ((C10725c) interfaceC10723a2).m17201f(null);
                    throw th3;
                }
            }
            if (!(m7903z instanceof C0913l)) {
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1845a(AbstractC1147p.m2337w1(list));
                c0812o.m1868q(true);
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C0812O c0812o2 = C0812O.f2913a;
                LinkedHashSet m2242U = AbstractC1130L.m2242U(C0812O.f2930r, list);
                if (!m2242U.equals(C0812O.f2930r)) {
                    C0812O.f2930r = m2242U;
                    C0812O.m1858n("pending_saved_sync", AbstractC1147p.m2332r1(m2242U), C11561E.f49173a);
                }
                C3057n0.f11008a.m5419t(enumC12436d2.f52431m + " watchlist sync failed (" + list.size() + " titles)", m1988a);
            }
            ((C10725c) interfaceC10723a2).m17201f(null);
            return c0900b;
        }
        arrayList = this.f2898s;
        EnumC12436d enumC12436d3 = (EnumC12436d) this.f2897r;
        interfaceC10723a = (InterfaceC10723a) this.f2896q;
        AbstractC4759u.m7881Y(obj);
        enumC12436d = enumC12436d3;
        int ordinal = enumC12436d.ordinal();
        if (ordinal == 0) {
            C12221l1 c12221l1 = AbstractC10102f.f43269a;
            if (c12221l1 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            this.f2900u = interfaceC10723a;
            this.f2896q = enumC12436d;
            this.f2897r = arrayList;
            this.f2898s = null;
            this.f2899t = 2;
        } else {
            if (ordinal != 1) {
                throw new C0907f();
            }
            C12221l1 c12221l12 = AbstractC10102f.f43269a;
            if (c12221l12 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            this.f2900u = interfaceC10723a;
            this.f2896q = enumC12436d;
            this.f2897r = arrayList;
            this.f2898s = null;
            this.f2899t = 3;
            if (c12221l12.m19403A(arrayList, this) == enumC2975a) {
                return enumC2975a;
            }
            list = arrayList;
            interfaceC10723a2 = interfaceC10723a;
            enumC12436d2 = enumC12436d;
        }
        m7903z = c0900b;
        if (!(m7903z instanceof C0913l)) {
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        ((C10725c) interfaceC10723a2).m17201f(null);
        return c0900b;
    }
}
