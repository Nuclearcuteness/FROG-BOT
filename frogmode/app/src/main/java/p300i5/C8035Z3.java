package p300i5;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.C1120B;
import p100L4.C2880c2;
import p109M4.C3057n0;
import p125O4.AbstractC3265D2;
import p125O4.C3420n1;
import p125O4.C3440r1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.C5411w;
import p322k7.C9528m0;
import p342n0.C10257p;
import p395t2.AbstractC10980c;
import p396t3.C11122w;

/* renamed from: i5.Z3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8035Z3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f33789m = 2;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f33790n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f33791o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f33792p;

    /* renamed from: q */
    public final /* synthetic */ Object f33793q;

    /* renamed from: r */
    public final /* synthetic */ Object f33794r;

    /* renamed from: s */
    public final /* synthetic */ Object f33795s;

    /* renamed from: t */
    public final /* synthetic */ Object f33796t;

    /* renamed from: u */
    public final /* synthetic */ Object f33797u;

    /* renamed from: v */
    public final /* synthetic */ Object f33798v;

    public /* synthetic */ C8035Z3(C5411w c5411w, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d0, C5130d0 c5130d02) {
        this.f33793q = c5411w;
        this.f33791o = interfaceC5122Z;
        this.f33794r = interfaceC5122Z2;
        this.f33790n = interfaceC5122Z3;
        this.f33792p = interfaceC5122Z4;
        this.f33795s = interfaceC5122Z5;
        this.f33796t = interfaceC5122Z6;
        this.f33797u = c5130d0;
        this.f33798v = c5130d02;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = true;
        C3440r1 c3440r1 = null;
        Object obj = this.f33798v;
        Object obj2 = this.f33797u;
        Object obj3 = this.f33796t;
        Object obj4 = this.f33795s;
        InterfaceC5122Z interfaceC5122Z = this.f33792p;
        InterfaceC5122Z interfaceC5122Z2 = this.f33790n;
        Object obj5 = this.f33794r;
        Object obj6 = this.f33793q;
        InterfaceC5122Z interfaceC5122Z3 = this.f33791o;
        switch (this.f33789m) {
            case 0:
                C10257p c10257p = (C10257p) obj;
                switch (((EnumC8067c6) obj6).ordinal()) {
                    case 0:
                        interfaceC5122Z3.setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj5).mo15a();
                        return Boolean.valueOf(z8);
                    case 1:
                        ((C5136g0) interfaceC5122Z2).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj5).mo15a();
                        return Boolean.valueOf(z8);
                    case 2:
                        ((C5136g0) interfaceC5122Z).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj5).mo15a();
                        return Boolean.valueOf(z8);
                    case 3:
                        ((C5136g0) obj4).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj5).mo15a();
                        return Boolean.valueOf(z8);
                    case 4:
                        ((C5136g0) obj3).setValue(Boolean.FALSE);
                        ((InterfaceC5040a) obj5).mo15a();
                        return Boolean.valueOf(z8);
                    case 5:
                        C3057n0.f11008a.m5415e("PlayerSurface TV controls closed back");
                        ((C5136g0) obj2).setValue(Boolean.FALSE);
                        try {
                            c10257p.m16366b();
                        } catch (Throwable th) {
                            AbstractC4759u.m7903z(th);
                        }
                        return Boolean.valueOf(z8);
                    case 6:
                        z8 = false;
                        return Boolean.valueOf(z8);
                    default:
                        throw new C0907f();
                }
            case 1:
                List list = AbstractC8276x5.f35673a;
                ((C5136g0) interfaceC5122Z2).setValue(Boolean.FALSE);
                C11122w c11122w = (C11122w) obj6;
                long mo5670L0 = c11122w.mo5670L0();
                long j8 = mo5670L0 < 0 ? 0L : mo5670L0;
                c11122w.mo5716j();
                InterfaceC5045f interfaceC5045f = (InterfaceC5045f) interfaceC5122Z3.getValue();
                C5136g0 c5136g0 = (C5136g0) interfaceC5122Z;
                if (interfaceC5045f != null) {
                    String url = ((StreamItem) c5136g0.getValue()).getUrl();
                    Long valueOf = Long.valueOf(j8);
                    long mo5731q0 = c11122w.mo5731q0();
                    if (mo5731q0 < 0) {
                        mo5731q0 = 0;
                    }
                    interfaceC5045f.mo360e(url, valueOf, Long.valueOf(mo5731q0));
                }
                C3420n1 m5831w = AbstractC3265D2.m5831w((StreamItem) c5136g0.getValue(), (String) obj4, (String) obj3, j8, (List) obj2);
                String str = (String) ((C9528m0) C2880c2.f10276l.f40064m).getValue();
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj;
                if (interfaceC5042c != null) {
                    long mo5731q02 = c11122w.mo5731q0();
                    c3440r1 = (C3440r1) interfaceC5042c.mo350c(Long.valueOf(mo5731q02 >= 0 ? mo5731q02 : 0L));
                }
                AbstractC3265D2.m5776G((Context) obj5, m5831w, str, c3440r1);
                return c0900b;
            default:
                interfaceC5122Z3.setValue(null);
                if (((C5411w) obj6) == null) {
                    ((InterfaceC5122Z) obj5).setValue(C1120B.f3914m);
                    interfaceC5122Z2.setValue(null);
                    interfaceC5122Z.setValue(null);
                    ((InterfaceC5122Z) obj4).setValue(null);
                    AbstractC6689e.m11979w((InterfaceC5122Z) obj3, true);
                    AbstractC10980c.m17936r((C5130d0) obj2, 1);
                } else {
                    AbstractC10980c.m17936r((C5130d0) obj, 1);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C8035Z3(EnumC8067c6 enumC8067c6, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C10257p c10257p) {
        this.f33793q = enumC8067c6;
        this.f33794r = interfaceC5040a;
        this.f33791o = interfaceC5122Z;
        this.f33790n = c5136g0;
        this.f33792p = c5136g02;
        this.f33795s = c5136g03;
        this.f33796t = c5136g04;
        this.f33797u = c5136g05;
        this.f33798v = c10257p;
    }

    public /* synthetic */ C8035Z3(C11122w c11122w, Context context, String str, String str2, List list, InterfaceC5042c interfaceC5042c, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g02) {
        this.f33793q = c11122w;
        this.f33794r = context;
        this.f33795s = str;
        this.f33796t = str2;
        this.f33797u = list;
        this.f33798v = interfaceC5042c;
        this.f33790n = c5136g0;
        this.f33791o = interfaceC5122Z;
        this.f33792p = c5136g02;
    }
}
