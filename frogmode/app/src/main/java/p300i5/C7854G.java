package p300i5;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.anilili.data.model.SourceVariant;
import com.anilili.playback.PlaybackService;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p019C1.C0431a;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p068H7.C1497g;
import p091K4.C2240R9;
import p091K4.C2254S9;
import p125O4.AbstractC3305N2;
import p125O4.AbstractC3452u1;
import p125O4.C3356a2;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p260e.C6922j;
import p266e7.AbstractC7049p;
import p268f0.C7066h;
import p293h7.C7703r;
import p320k5.C9002A7;
import p320k5.C9047F7;
import p320k5.C9089K4;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9162S6;
import p320k5.C9167T2;
import p320k5.C9181U7;
import p320k5.C9261d3;
import p320k5.C9295g7;
import p320k5.C9402s0;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p320k5.EnumC9336k8;
import p320k5.InterfaceC9110M7;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.C10257p;
import p395t2.AbstractC10980c;
import p396t3.C11122w;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11869z;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: i5.G */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7854G implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f32297m;

    /* renamed from: n */
    public final /* synthetic */ Object f32298n;

    /* renamed from: o */
    public final /* synthetic */ Object f32299o;

    /* renamed from: p */
    public final /* synthetic */ Object f32300p;

    public /* synthetic */ C7854G(C3679c c3679c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5122Z interfaceC5122Z) {
        this.f32297m = 7;
        this.f32298n = c3679c;
        this.f32299o = interfaceC5040a;
        this.f32300p = interfaceC5122Z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x02e9, code lost:
    
        r2 = r2.m19742b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02ed, code lost:
    
        r4 = p125O4.AbstractC3452u1.m6245d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02f1, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02f4, code lost:
    
        r5.close();
        r0 = p125O4.AbstractC3452u1.m6246e(r8, r0, r15);
        r14 = r6.f8120b;
        p152R6.AbstractC4000l.m7140B0(r0, p125O4.AbstractC3452u1.m6242a(r14, r4), p266e7.AbstractC7034a.f28352a);
        r12 = android.net.Uri.fromFile(r0).toString();
        p195W6.AbstractC5444k.m9027g(r12, "toString(...)");
        r0 = r14.toUpperCase(java.util.Locale.ROOT);
        p195W6.AbstractC5444k.m9027g(r0, "toUpperCase(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0346, code lost:
    
        return new p125O4.C3363c(new com.anilili.data.model.SubtitleItem(r12, "OpenSubtitles · " + r0 + " · " + r6.f8121c, r14, r15, (java.lang.String) null, (java.util.Map) null, 48, (p195W6.AbstractC5439f) null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0347, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cc, code lost:
    
        if (r2 == null) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.lang.String] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        C3356a2 c3356a2;
        String m19048e;
        String str;
        InterfaceC9110M7 c9101l7;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f32300p;
        Object obj2 = this.f32299o;
        Object obj3 = this.f32298n;
        switch (this.f32297m) {
            case 0:
                if (!AbstractC3305N2.m5861b() && ((Boolean) ((InterfaceC5122Z) obj).getValue()).booleanValue() && (c3356a2 = (C3356a2) obj3) != null) {
                    ((InterfaceC5042c) obj2).mo350c(c3356a2);
                }
                return c0900b;
            case 1:
                Context context = (Context) obj3;
                AbstractC5444k.m9025e(context);
                Set set = AbstractC3452u1.f12464a;
                C2254S9 c2254s9 = (C2254S9) obj2;
                AbstractC5444k.m9028h(c2254s9, "openSubtitles");
                C2240R9 c2240r9 = (C2240R9) obj;
                AbstractC5444k.m9028h(c2240r9, "result");
                if (AbstractC7049p.m12354c1("")) {
                    throw new IllegalStateException("OpenSubtitles is not configured in this build. Add a free API consumer key first.");
                }
                long j8 = c2240r9.f8119a;
                if (j8 <= 0) {
                    throw new IllegalArgumentException("Invalid OpenSubtitles file.");
                }
                C11837A c11837a = new C11837A();
                AbstractC10108l.m16138q0(c11837a, "file_id", Long.valueOf(j8));
                C12473G m19748d = C12481b.m19748d(c11837a.m19033a().toString(), C2254S9.f8181e);
                C12472F m4410d = c2254s9.m4410d(c2254s9.f8184c.concat("/download"));
                m4410d.m19717g("POST", m19748d);
                C11869z m4407a = c2254s9.m4407a(m4410d.m19712b());
                AbstractC11857n abstractC11857n = (AbstractC11857n) m4407a.get("link");
                if (abstractC11857n != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n))) != null) {
                    if (AbstractC7049p.m12354c1(m19048e)) {
                        m19048e = null;
                    }
                    if (m19048e != null) {
                        AbstractC11857n abstractC11857n2 = (AbstractC11857n) m4407a.get("file_name");
                        String m19048e2 = abstractC11857n2 != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n2)) : null;
                        String str2 = m19048e2 != null ? m19048e2 : "";
                        AbstractC11857n abstractC11857n3 = (AbstractC11857n) m4407a.get("remaining");
                        Integer m19051h = abstractC11857n3 != null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n3)) : null;
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = c2240r9.f8122d;
                        }
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = "subtitle.srt";
                        }
                        String m6248g = AbstractC3452u1.m6248g(str2, null);
                        if (m6248g == null) {
                            m6248g = "application/x-subrip";
                        }
                        String str3 = m6248g;
                        C12472F c12472f = new C12472F();
                        c12472f.m19719i(m19048e);
                        c12472f.m19714d();
                        C1497g m19712b = c12472f.m19712b();
                        C12470D c12470d = AbstractC10102f.f43270b;
                        if (c12470d == null) {
                            AbstractC5444k.m9032l("httpClient");
                            throw null;
                        }
                        C12476J m2010f = c12470d.m19710b(m19712b).m2010f();
                        try {
                            if (!m2010f.m19739e()) {
                                throw new IOException("Subtitle download HTTP " + m2010f.f52603p);
                            }
                            AbstractC12477K abstractC12477K = m2010f.f52606s;
                            if (abstractC12477K != null) {
                                long mo2382e = abstractC12477K.mo2382e();
                                Long valueOf = Long.valueOf(mo2382e);
                                if (mo2382e >= 0) {
                                    r4 = valueOf;
                                }
                            }
                            if (r4 != null && r4.longValue() > 8388608) {
                                throw new IOException("The subtitle download is larger than 8 MB.");
                            }
                            throw new IOException("OpenSubtitles returned an empty file.");
                        } finally {
                        }
                    }
                }
                throw new IOException("OpenSubtitles did not return a download link.");
            case 2:
                AbstractC8276x5.m13804L((Context) obj3, (C11122w) obj2, null);
                AbstractC8276x5.m13832g0((String) obj, false);
                return c0900b;
            case 3:
                List list = AbstractC8276x5.f35673a;
                ((C5136g0) obj3).setValue(Boolean.FALSE);
                ((C5136g0) obj2).setValue(Boolean.TRUE);
                AbstractC5147m.m8423B((C5130d0) obj, 1);
                return c0900b;
            case 4:
                ?? r62 = (String) obj;
                ((InterfaceC5042c) obj2).mo350c(AbstractC5444k.m9023c((String) obj3, r62) ? null : r62);
                return c0900b;
            case 5:
                ((InterfaceC5122Z) obj).setValue(Boolean.valueOf(((C10257p) obj3) != null));
                ((InterfaceC5040a) obj2).mo15a();
                return c0900b;
            case 6:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) ((InterfaceC5122Z) obj).getValue();
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                ((C7893J8) obj3).m13511K();
                C0431a c0431a = PlaybackService.f26556M;
                AbstractC4759u.m7879W();
                ((InterfaceC5040a) ((InterfaceC5122Z) obj2).getValue()).mo15a();
                return c0900b;
            case 7:
                if (((C3679c) obj3).m6847i()) {
                    ((InterfaceC5040a) obj2).mo15a();
                } else {
                    ((InterfaceC5122Z) obj).setValue(Boolean.FALSE);
                }
                return c0900b;
            case 8:
                C7994U7 c7994u7 = (C7994U7) obj3;
                C7851F6 c7851f6 = (C7851F6) obj2;
                boolean m9023c = AbstractC5444k.m9023c(c7994u7.f33519a, c7851f6.f32265c);
                SourceVariant sourceVariant = c7994u7.f33523e;
                if (!m9023c || sourceVariant != c7851f6.f32267e) {
                    ((InterfaceC5044e) obj).mo3i(c7994u7.f33519a, sourceVariant.getRoute());
                }
                return c0900b;
            case 9:
                if (((List) obj3).size() > 1 && ((C7703r) obj2).m13342a0() && ((C9089K4) ((C9528m0) obj).getValue()).f38141a.isEmpty()) {
                    r2 = true;
                }
                return Boolean.valueOf(r2);
            case 10:
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj;
                ((C9261d3) obj3).m15404a((String) interfaceC5122Z.getValue(), null);
                interfaceC5122Z.setValue("");
                ((InterfaceC5122Z) obj2).setValue(Boolean.FALSE);
                return c0900b;
            case 11:
                Boolean bool = Boolean.FALSE;
                ((InterfaceC5042c) obj2).mo350c(bool);
                ((InterfaceC5122Z) obj).setValue(bool);
                AbstractC10980c.m17936r((C5130d0) obj3, 1);
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                Integer num = (Integer) obj3;
                if (num != null) {
                    ((C9181U7) obj2).m15318o(new C9101L7(((C9132P2) obj).f38350a, num.intValue()));
                }
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C9181U7 c9181u7 = (C9181U7) obj3;
                c9181u7.m15305b();
                c9181u7.m15325v(EnumC9336k8.f39328o);
                c9181u7.m15324u(null);
                C9162S6 c9162s6 = (C9162S6) obj2;
                C9132P2 c9132p2 = ((C9462y6) obj).f39948b;
                if (c9162s6 != null && (str = c9162s6.f38524h) != null) {
                    if (AbstractC7049p.m12354c1(str)) {
                        str = c9132p2.f38352c;
                        break;
                    }
                }
                str = c9132p2.f38352c;
                c9181u7.m15326w(str);
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C9181U7 c9181u72 = (C9181U7) obj2;
                ((C9402s0) obj3).m15644n(c9181u72.f38639a);
                C9167T2 c9167t2 = (C9167T2) obj;
                c9181u72.m15318o(new C9047F7(c9167t2.f38554a, null, c9167t2.f38557d));
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                C9181U7 c9181u73 = (C9181U7) obj3;
                EnumC9336k8 enumC9336k8 = (EnumC9336k8) obj2;
                if (c9181u73.m15317n() != enumC9336k8) {
                    ((C11885b) ((InterfaceC11884a) obj)).m19065a(9);
                    if (enumC9336k8 == EnumC9336k8.f39328o) {
                        c9181u73.m15324u(null);
                    }
                }
                c9181u73.m15325v(enumC9336k8);
                return c0900b;
            case 16:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Set set2 = (Set) obj3;
                Iterator it = AbstractC1130L.m2241T(set2, linkedHashSet).iterator();
                while (it.hasNext()) {
                    ((C7066h) obj).mo1557e(it.next());
                }
                set2.retainAll(linkedHashSet);
                set2.addAll(linkedHashSet);
                return c0900b;
            case 17:
                C9181U7 c9181u74 = (C9181U7) obj3;
                c9181u74.m15321r(null);
                C9132P2 c9132p22 = (C9132P2) obj;
                if (((C9295g7) obj2) != null) {
                    if (c9181u74.f38639a != EnumC9062H4.f37941v) {
                        c9101l7 = new C9002A7(c9132p22.f38350a);
                        c9181u74.m15318o(c9101l7);
                        return c0900b;
                    }
                }
                c9101l7 = new C9101L7(c9132p22.f38350a, 1);
                c9181u74.m15318o(c9101l7);
                return c0900b;
            default:
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj;
                try {
                    ((C6922j) obj3).m12217t0((Intent) obj2);
                } catch (ActivityNotFoundException unused) {
                    interfaceC5122Z2.setValue(Boolean.FALSE);
                } catch (SecurityException unused2) {
                    interfaceC5122Z2.setValue(Boolean.FALSE);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C7854G(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0) {
        this.f32297m = 11;
        this.f32299o = interfaceC5042c;
        this.f32300p = interfaceC5122Z;
        this.f32298n = c5130d0;
    }

    public /* synthetic */ C7854G(InterfaceC5042c interfaceC5042c, String str, String str2) {
        this.f32297m = 4;
        this.f32299o = interfaceC5042c;
        this.f32298n = str;
        this.f32300p = str2;
    }

    public /* synthetic */ C7854G(Object obj, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f32297m = i8;
        this.f32298n = obj;
        this.f32300p = interfaceC5122Z;
        this.f32299o = interfaceC5122Z2;
    }

    public /* synthetic */ C7854G(Object obj, Object obj2, Object obj3, int i8) {
        this.f32297m = i8;
        this.f32298n = obj;
        this.f32299o = obj2;
        this.f32300p = obj3;
    }
}
