package p273f5;

import android.content.SharedPreferences;
import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import com.frogmode.skeleton.ListeningService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.UrlRequest;
import p039E4.C0799B;
import p039E4.C0803F;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p091K4.C2491k1;
import p093K6.InterfaceC2717d;
import p100L4.C2866Z;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p100L4.EnumC2896g2;
import p100L4.EnumC2900h2;
import p100L4.EnumC2908j2;
import p109M4.C3057n0;
import p125O4.AbstractC3305N2;
import p133P4.C3531v;
import p141Q4.C3702z;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p300i5.C8003V7;
import p300i5.C8269w8;
import p300i5.C8299z8;
import p300i5.EnumC7880I5;
import p320k5.C9040F0;
import p320k5.C9058H0;
import p320k5.C9301h3;
import p320k5.C9402s0;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p437y4.C12251v1;
import p442z0.AbstractC12295c;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: f5.q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7290q extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ int f29864u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7290q(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f29864u = i10;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C7851F6 c7851f6;
        C7851F6 c7851f62;
        EnumC7880I5 enumC7880I5;
        C7851F6 c7851f63;
        C7851F6 c7851f64;
        C7851F6 c7851f65;
        C7851F6 c7851f66;
        switch (this.f29864u) {
            case 0:
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m0 = C2880c2.f10212a1;
                EnumC2896g2 enumC2896g2 = EnumC2896g2.f10422q;
                c9528m0.getClass();
                c9528m0.m15773k(null, enumC2896g2);
                C9528m0 c9528m02 = C2880c2.f10224c1;
                EnumC2892f2 enumC2892f2 = EnumC2892f2.f10395q;
                c9528m02.getClass();
                c9528m02.m15773k(null, enumC2892f2);
                C9528m0 c9528m03 = C2880c2.f10236e1;
                EnumC2908j2 enumC2908j2 = EnumC2908j2.f10477q;
                c9528m03.getClass();
                c9528m03.m15773k(null, enumC2908j2);
                C9528m0 c9528m04 = C2880c2.f10248g1;
                EnumC2900h2 enumC2900h2 = EnumC2900h2.f10436r;
                c9528m04.getClass();
                c9528m04.m15773k(null, enumC2900h2);
                C9528m0 c9528m05 = C2880c2.f10272k1;
                Boolean bool = Boolean.FALSE;
                c9528m05.getClass();
                c9528m05.m15773k(null, bool);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2866Z(2, null), 3);
                return C0900B.f3255a;
            case 1:
                ((C0812O) this.f22094n).getClass();
                EnumC12436d.f52427n.getClass();
                EnumC12436d m19628b = C12387i.m19628b();
                C9528m0 c9528m06 = C0812O.f2921i;
                if (m19628b != null) {
                    Iterable iterable = (Iterable) c9528m06.getValue();
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((C0799B) it.next()).f2861a));
                    }
                    C0812O.m1850f(arrayList);
                }
                C1157z c1157z = C1157z.f3959m;
                c9528m06.getClass();
                c9528m06.m15773k(null, c1157z);
                SharedPreferences sharedPreferences = C0812O.f2915c;
                if (sharedPreferences == null) {
                    AbstractC5444k.m9032l("prefs");
                    throw null;
                }
                sharedPreferences.edit().remove("history").apply();
                AbstractC7635F.m13243x(C0812O.f2917e, null, null, new C0803F(2, null), 3);
                return C0900B.f3255a;
            case 2:
                C7893J8 c7893j8 = (C7893J8) this.f22094n;
                c7893j8.getClass();
                AbstractC10980c.m17938t("Watch retry requested episode=", C7893J8.m13486N(c7893j8.f32561D), C3057n0.f11008a);
                c7893j8.f32572O.clear();
                c7893j8.f32573P.clear();
                c7893j8.f32574Q.clear();
                AbstractC1154w.m2365z0(c7893j8.f32575R, new C8003V7(c7893j8, 1));
                c7893j8.m13514P(c7893j8.f32561D, new C2491k1(c7893j8, (InterfaceC2717d) null, 6));
                return C0900B.f3255a;
            case 3:
                C7893J8 c7893j82 = (C7893J8) this.f22094n;
                c7893j82.getClass();
                C3057n0.f11008a.m5415e("Watch prev requested");
                Object value = c7893j82.f32587c.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
                    C7893J8.m13487U(c7893j82, c7851f6.f32264b - 1, false, false, 6);
                }
                return C0900B.f3255a;
            case 4:
                ((C7893J8) this.f22094n).m13511K();
                return C0900B.f3255a;
            case 5:
                C7893J8 c7893j83 = (C7893J8) this.f22094n;
                C9528m0 c9528m07 = c7893j83.f32587c;
                Object value2 = c9528m07.getValue();
                C3531v c3531v2 = value2 instanceof C3531v ? (C3531v) value2 : null;
                if (c3531v2 != null && (c7851f62 = (C7851F6) c3531v2.f12820a) != null && c7851f62.f32273k != (enumC7880I5 = EnumC7880I5.f32461p)) {
                    SkipTimes skip = c7851f62.f32270h.getSkip();
                    List<C0911j> aniSkipSegmentIds = skip != null ? PipeModelsKt.aniSkipSegmentIds(skip) : null;
                    if (aniSkipSegmentIds == null) {
                        aniSkipSegmentIds = C1157z.f3959m;
                    }
                    List<C0911j> list = aniSkipSegmentIds;
                    if (!list.isEmpty()) {
                        double number = c7851f62.m13462g().getNumber();
                        c9528m07.m15773k(null, new C3531v(C7851F6.m13456b(c7851f62, null, 0, null, null, null, null, enumC7880I5, 0L, null, 0, null, false, false, false, null, null, 268434431)));
                        AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j83), null, null, new C8269w8(c7893j83, number, list, null), 3);
                    }
                }
                return C0900B.f3255a;
            case 6:
                C7893J8 c7893j84 = (C7893J8) this.f22094n;
                c7893j84.getClass();
                C3057n0.f11008a.m5415e("Watch next requested");
                Object value3 = c7893j84.f32587c.getValue();
                C3531v c3531v3 = value3 instanceof C3531v ? (C3531v) value3 : null;
                if (c3531v3 != null && (c7851f63 = (C7851F6) c3531v3.f12820a) != null) {
                    if (c7851f63.m13464i() || !c7851f63.m13461f()) {
                        c7893j84.m13516R(c7851f63, false, ((Boolean) ((C9528m0) C2880c2.f10085B.f40064m).getValue()).booleanValue());
                    } else {
                        c7893j84.m13521X(c7851f63, false);
                    }
                }
                return C0900B.f3255a;
            case 7:
                C7893J8 c7893j85 = (C7893J8) this.f22094n;
                c7893j85.getClass();
                C3057n0.f11008a.m5415e("Watch auto-advance requested");
                if (!AbstractC3305N2.m5861b()) {
                    Object value4 = c7893j85.f32587c.getValue();
                    C3531v c3531v4 = value4 instanceof C3531v ? (C3531v) value4 : null;
                    if (c3531v4 != null && (c7851f64 = (C7851F6) c3531v4.f12820a) != null) {
                        if (c7851f64.m13464i() || !c7851f64.m13461f()) {
                            c7893j85.m13516R(c7851f64, true, ((Boolean) ((C9528m0) C2880c2.f10085B.f40064m).getValue()).booleanValue());
                        } else {
                            c7893j85.m13521X(c7851f64, true);
                        }
                    }
                }
                return C0900B.f3255a;
            case 8:
                C7893J8 c7893j86 = (C7893J8) this.f22094n;
                Object value5 = c7893j86.f32587c.getValue();
                C3531v c3531v5 = value5 instanceof C3531v ? (C3531v) value5 : null;
                if (c3531v5 != null && (c7851f65 = (C7851F6) c3531v5.f12820a) != null) {
                    C3057n0.f11008a.m5415e("Watch skip filler requested episode=" + C7893J8.m13486N(c7851f65.m13462g().getNumber()));
                    if (c7851f65.m13459d()) {
                        c7893j86.m13516R(c7851f65, false, true);
                    }
                }
                return C0900B.f3255a;
            case 9:
                C7893J8 c7893j87 = (C7893J8) this.f22094n;
                Object value6 = c7893j87.f32587c.getValue();
                C3531v c3531v6 = value6 instanceof C3531v ? (C3531v) value6 : null;
                if (c3531v6 != null && (c7851f66 = (C7851F6) c3531v6.f12820a) != null && !c7851f66.f32285w) {
                    c7893j87.m13515Q(c7851f66.m13462g().getNumber(), true);
                }
                return C0900B.f3255a;
            case 10:
                C7893J8 c7893j88 = (C7893J8) this.f22094n;
                int i8 = c7893j88.f32595g;
                if (i8 > 0) {
                    AbstractC10303E.m16439C("Watch miruro retry requested id=", i8, C3057n0.f11008a);
                    C7636F0 c7636f0 = c7893j88.f32588c0;
                    if (c7636f0 != null) {
                        c7636f0.mo13203c(null);
                    }
                    c7893j88.f32590d0 = true;
                    c7893j88.m13523Z(true);
                    c7893j88.f32588c0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j88), null, null, new C8299z8(i8, null, c7893j88), 3);
                }
                return C0900B.f3255a;
            case 11:
                ((C9058H0) this.f22094n).getClass();
                AbstractC7635F.m13243x(C9058H0.f37913b, null, null, new C9040F0(2, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((C9301h3) this.f22094n).getClass();
                ListeningService listeningService = ListeningService.f26595z;
                if (listeningService != null) {
                    C7402D c7402d = listeningService.f26596s;
                    if (c7402d == null) {
                        AbstractC5444k.m9032l("player");
                        throw null;
                    }
                    if (c7402d.mo5700b() == 4) {
                        c7402d.mo5691W();
                        c7402d.mo5728p(true);
                    } else if (c7402d.mo5653D()) {
                        c7402d.mo5728p(false);
                    } else {
                        c7402d.mo5728p(true);
                    }
                }
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C9402s0 c9402s0 = (C9402s0) this.f22094n;
                c9402s0.f39691j.setValue(Boolean.TRUE);
                c9402s0.f39682a.edit().putBoolean("adultAccessAccepted", true).apply();
                c9402s0.m15642l(350L);
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C9402s0) this.f22094n).m15639i();
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5147m.m8423B(((C3702z) this.f22094n).f13429a, 1);
                return C0900B.f3255a;
            case 16:
                AbstractC5147m.m8423B(((C3702z) this.f22094n).f13429a, 1);
                return C0900B.f3255a;
            default:
                ((C12251v1) this.f22094n).getClass();
                return C12251v1.m19468b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7290q(int i8, Object obj) {
        super(0, 0, C3702z.class, obj, "request", "request()V");
        this.f29864u = i8;
        switch (i8) {
            case 16:
                super(0, 0, C3702z.class, obj, "request", "request()V");
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7290q(C7893J8 c7893j8) {
        super(0, 0, C7893J8.class, c7893j8, "retry", "retry()V");
        this.f29864u = 2;
    }
}
