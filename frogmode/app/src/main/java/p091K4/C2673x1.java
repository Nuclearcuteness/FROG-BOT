package p091K4;

import com.anilili.data.model.StreamItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.C0064d0;
import p008B.C0199J;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p069I.AbstractC1523g;
import p100L4.EnumC2904i2;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p150R4.AbstractC3783H0;
import p150R4.C3954t1;
import p174U3.AbstractC4759u;
import p184V4.C4902B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5128c0;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p249c7.InterfaceC6566e;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;
import p359p0.C10505M;
import p359p0.C10516Y;
import p377r0.InterfaceC10742d;
import p445z3.C12363D;
import p445z3.C12367H;

/* renamed from: K4.x1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2673x1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f9566m;

    /* renamed from: n */
    public final /* synthetic */ boolean f9567n;

    /* renamed from: o */
    public final /* synthetic */ Object f9568o;

    public /* synthetic */ C2673x1(Object obj, boolean z8, int i8) {
        this.f9566m = i8;
        this.f9568o = obj;
        this.f9567n = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        ?? m7903z;
        StreamItem copy;
        switch (this.f9566m) {
            case 0:
                C2631u1 c2631u1 = (C2631u1) obj;
                AbstractC5444k.m9028h(c2631u1, "embed");
                String str = c2631u1.f9446a;
                C0064d0 c0064d0 = (C0064d0) this.f9568o;
                c0064d0.getClass();
                C1157z c1157z = C1157z.f3959m;
                String str2 = this.f9567n ? "Spanish" : null;
                try {
                    int m4890a = AbstractC2659w1.m4890a(str);
                    String str3 = c2631u1.f9447b;
                    if (m4890a == 0) {
                        m7903z = AbstractC1148q.m2347j0(c0064d0.m203K(str3, str2));
                    } else if (m4890a == 1) {
                        m7903z = AbstractC1148q.m2347j0(c0064d0.m204L(str3, str2));
                    } else if (m4890a != 2) {
                        m7903z = c1157z;
                    } else {
                        List m4191j = ((C2021C) ((C0916o) c0064d0.f166q).getValue()).m4191j(str3, "", str2 == null ? "" : str2);
                        m7903z = new ArrayList(AbstractC1149r.m2354q0(m4191j, 10));
                        Iterator it = m4191j.iterator();
                        while (it.hasNext()) {
                            copy = r6.copy((r32 & 1) != 0 ? r6.url : null, (r32 & 2) != 0 ? r6.type : null, (r32 & 4) != 0 ? r6.quality : "MP4Upload", (r32 & 8) != 0 ? r6.audio : str2, (r32 & 16) != 0 ? r6.referer : null, (r32 & 32) != 0 ? r6.isActive : false, (r32 & 64) != 0 ? r6.width : null, (r32 & 128) != 0 ? r6.height : null, (r32 & 256) != 0 ? r6.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r6.headers : null, (r32 & 1024) != 0 ? r6.avoidCronet : false, (r32 & 2048) != 0 ? r6.clipStartMs : 0L, (r32 & 4096) != 0 ? r6.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) it.next()).verifiedFile : null);
                            m7903z.add(copy);
                        }
                    }
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("AnimeAV1 " + str + " unresolved", m1988a);
                }
                if (!(m7903z instanceof C0913l)) {
                    c1157z = m7903z;
                }
                break;
            case 1:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                C10505M c10505m = AbstractC3783H0.f13691a;
                if (this.f9567n) {
                    AbstractC10303E.m16457k(interfaceC10742d, c10505m, 0L, 0L, 1.0f - (((Number) ((InterfaceC5113U0) this.f9568o).getValue()).floatValue() * 0.6f), null, null, 118);
                } else {
                    AbstractC10303E.m16457k(interfaceC10742d, c10505m, 0L, 0L, 0.0f, null, null, 126);
                }
                break;
            case 2:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                boolean z8 = this.f9567n;
                c10516y.m16937u(z8 ? ((C5128c0) this.f9568o).m8386f() : 0.0f);
                c10516y.m16932n(z8 ? 12.0f : 0.0f);
                break;
            case 3:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                boolean z9 = this.f9567n;
                c10516y2.m16937u(z9 ? ((C4902B) this.f9568o).m8163f() : 0.0f);
                float f8 = z9 ? 1.02f : 1.0f;
                c10516y2.m16930l(f8);
                c10516y2.m16931m(f8);
                c10516y2.m16932n(z9 ? c10516y2.f44640E.mo615b() * 18 : 0.0f);
                c10516y2.m16933o(AbstractC1523g.m3266b(20));
                c10516y2.m16924f(false);
                break;
            case 4:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, ((EnumC2904i2) this.f9568o).f10458m + " theme");
                C3235w c3235w = C3231s.f11649A;
                InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[19];
                c3235w.m5642a(c3223k, Boolean.valueOf(this.f9567n));
                break;
            case 5:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                boolean z10 = this.f9567n;
                AbstractC3234v.m5635f(c3223k2, z10 ? "Remove from list" : "Add to list");
                AbstractC3234v.m5634e(c3223k2, z10 ? "Remove from list" : "Add to list", new C3954t1(11, (InterfaceC5040a) this.f9568o));
                break;
            case 6:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                boolean z11 = this.f9567n;
                Boolean valueOf = Boolean.valueOf(z11);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f9568o;
                interfaceC5042c.mo350c(valueOf);
                break;
            case 7:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, AbstractC5147m.m8427F(this.f9567n ? "Collapse " : "Expand ", (String) this.f9568o));
                break;
            case 8:
                C3223k c3223k4 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k4, "$this$semantics");
                boolean z12 = this.f9567n;
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) this.f9568o;
                AbstractC3234v.m5635f(c3223k4, z12 ? AbstractC5147m.m8443n("Current mode ", enumC9062H4.m15198a(), ". Close switcher") : "Switch to mode ".concat(enumC9062H4.m15198a()));
                break;
            default:
                C12367H c12367h = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h, "$this$navigate");
                c12367h.f52241d = ((C12363D) this.f9568o).m19588i().f52187w;
                c12367h.f52243f = false;
                C0199J c0199j = new C0199J();
                boolean z13 = this.f9567n;
                c0199j.f695b = z13;
                c12367h.f52243f = c0199j.m491a();
                c12367h.f52244g = c0199j.m492b();
                c12367h.f52239b = true;
                c12367h.f52240c = z13;
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C2673x1(boolean z8, Object obj, int i8) {
        this.f9566m = i8;
        this.f9567n = z8;
        this.f9568o = obj;
    }
}
