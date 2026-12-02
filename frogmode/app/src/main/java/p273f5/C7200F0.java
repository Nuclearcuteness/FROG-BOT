package p273f5;

import android.content.SharedPreferences;
import com.anilili.data.model.Category;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.UrlRequest;
import p005A4.AbstractC0165m;
import p019C1.C0436f;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p070I0.C1616k0;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p109M4.C3057n0;
import p133P4.C3531v;
import p172U1.C4720w0;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7686i0;
import p300i5.AbstractC7913L8;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p300i5.C7994U7;
import p320k5.C9071I4;
import p320k5.C9115N3;
import p320k5.C9117N5;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9352m4;
import p320k5.EnumC9062H4;
import p322k7.C9528m0;
import p437y4.C12144J1;
import p442z0.AbstractC12295c;
import p449z7.C12476J;

/* renamed from: f5.F0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7200F0 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f28994u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7200F0(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f28994u = i10;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C7851F6 c7851f6;
        String str;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        SharedPreferences.Editor putStringSet;
        switch (this.f28994u) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10083A2, booleanValue, C2880c2.f10344y);
                return C0900B.f3255a;
            case 1:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10088B2, booleanValue2, C2880c2.f10080A);
                return C0900B.f3255a;
            case 2:
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                C2880c2 c2880c2 = (C2880c2) this.f22094n;
                C9528m0 c9528m0 = C2880c2.f10271k0;
                C0436f c0436f = C2880c2.f10158P2;
                c2880c2.getClass();
                C2880c2.m5159d0(c0436f, booleanValue3, c9528m0);
                return C0900B.f3255a;
            case 3:
                boolean booleanValue4 = ((Boolean) obj).booleanValue();
                C2880c2 c2880c22 = (C2880c2) this.f22094n;
                C9528m0 c9528m02 = C2880c2.f10247g0;
                C0436f c0436f2 = C2880c2.f10148N2;
                c2880c22.getClass();
                C2880c2.m5159d0(c0436f2, booleanValue4, c9528m02);
                return C0900B.f3255a;
            case 4:
                boolean booleanValue5 = ((Boolean) obj).booleanValue();
                C2880c2 c2880c23 = (C2880c2) this.f22094n;
                C9528m0 c9528m03 = C2880c2.f10304q;
                C0436f c0436f3 = C2880c2.f10337w2;
                c2880c23.getClass();
                C2880c2.m5159d0(c0436f3, booleanValue5, c9528m03);
                return C0900B.f3255a;
            case 5:
                boolean booleanValue6 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10183U2, booleanValue6, C2880c2.f10325u0);
                return C0900B.f3255a;
            case 6:
                ((InterfaceC7686i0) this.f22094n).mo13259c((Throwable) obj);
                return C0900B.f3255a;
            case 7:
                boolean booleanValue7 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10307q2, booleanValue7, C2880c2.f10234e);
                return C0900B.f3255a;
            case 8:
                boolean booleanValue8 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10083A2, booleanValue8, C2880c2.f10344y);
                return C0900B.f3255a;
            case 9:
                boolean booleanValue9 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10088B2, booleanValue9, C2880c2.f10080A);
                return C0900B.f3255a;
            case 10:
                boolean booleanValue10 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10307q2, booleanValue10, C2880c2.f10234e);
                return C0900B.f3255a;
            case 11:
                boolean booleanValue11 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10083A2, booleanValue11, C2880c2.f10344y);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                boolean booleanValue12 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10088B2, booleanValue12, C2880c2.f10080A);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return Boolean.valueOf(((C4720w0) this.f22094n).m7821d(((Number) obj).intValue(), false));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "p0");
                C7893J8 c7893j8 = (C7893J8) this.f22094n;
                c7893j8.getClass();
                Object value = c7893j8.f32587c.getValue();
                Object obj2 = null;
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
                    Category from = Category.Companion.from(str2);
                    Iterator it = AbstractC7913L8.m13530b(c7893j8.f32610n0, c7851f6.m13462g().getNumber(), (List) ((C9528m0) C2880c2.f10213a2.f40064m).getValue()).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        str = c7851f6.f32265c;
                        if (hasNext) {
                            Object next = it.next();
                            C7994U7 c7994u7 = (C7994U7) next;
                            if (AbstractC5444k.m9023c(c7994u7.f33519a, str) && c7994u7.f33520b == from) {
                                obj2 = next;
                            }
                        }
                    }
                    C7994U7 c7994u72 = (C7994U7) obj2;
                    if (c7994u72 != null) {
                        AbstractC0165m.m381D("Watch changeCategory requested provider=", str, " category=", str2, C3057n0.f11008a);
                        c7893j8.m13525b0(str, c7994u72.f33523e.getRoute());
                    }
                }
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "p0");
                ((C12144J1) this.f22094n).getClass();
                return Double.valueOf(C12144J1.m19373f(str3));
            case 16:
                boolean booleanValue13 = ((Boolean) obj).booleanValue();
                synchronized (((C9117N5) this.f22094n)) {
                    try {
                        if (C9117N5.f38292b != booleanValue13) {
                            C9117N5.f38292b = booleanValue13;
                            if (!booleanValue13) {
                                List m2345h0 = AbstractC1148q.m2345h0(EnumC9062H4.f37939t, EnumC9062H4.f37940u);
                                if (!(m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                                    Iterator it2 = m2345h0.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            EnumC9062H4 enumC9062H4 = (EnumC9062H4) it2.next();
                                            C9117N5 c9117n5 = C9117N5.f38291a;
                                            if (C9117N5.m15260d(enumC9062H4).isEmpty()) {
                                                C9117N5.f38299i = AbstractC1130L.m2240S(C9117N5.f38299i, "vidrock");
                                            }
                                        }
                                    }
                                }
                            }
                            SharedPreferences sharedPreferences = C9117N5.f38295e;
                            if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putBoolean = edit.putBoolean("1tube-hosted", booleanValue13)) != null && (putStringSet = putBoolean.putStringSet("disabled", C9117N5.f38299i)) != null) {
                                putStringSet.apply();
                            }
                            C5130d0 c5130d0 = C9117N5.f38300j;
                            c5130d0.m8390g(c5130d0.m8389f() + 1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C0900B.f3255a;
            case 17:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "p0");
                ((C9115N3) this.f22094n).getClass();
                return Boolean.valueOf(C9115N3.m15245q(str4));
            case 18:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "p0");
                C9352m4 c9352m4 = (C9352m4) this.f22094n;
                C9352m4 c9352m42 = C9352m4.f39410a;
                c9352m4.getClass();
                return C9352m4.m15550C(c12476j);
            case 19:
                return (C9132P2) ((C9071I4) this.f22094n).f38006n.get(Integer.valueOf(((Number) obj).intValue()));
            case 20:
                return ((C9193W1) this.f22094n).m15345m(((Number) obj).intValue());
            case 21:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "p0");
                ((C9181U7) this.f22094n).m15306c(str5);
                return C0900B.f3255a;
            case 22:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "p0");
                ((C9181U7) this.f22094n).m15326w(str6);
                return C0900B.f3255a;
            case 23:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "p0");
                ((C9181U7) this.f22094n).m15326w(str7);
                return C0900B.f3255a;
            case 24:
                EnumC2941u enumC2941u = (EnumC2941u) obj;
                AbstractC5444k.m9028h(enumC2941u, "p0");
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5170j0(enumC2941u);
                return C0900B.f3255a;
            case 25:
                EnumC2941u enumC2941u2 = (EnumC2941u) obj;
                AbstractC5444k.m9028h(enumC2941u2, "p0");
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5180o0(enumC2941u2);
                return C0900B.f3255a;
            case 26:
                boolean booleanValue14 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10312r2, booleanValue14, C2880c2.f10246g);
                return C0900B.f3255a;
            case 27:
                boolean booleanValue15 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5159d0(C2880c2.f10307q2, booleanValue15, C2880c2.f10234e);
                return C0900B.f3255a;
            case 28:
                boolean booleanValue16 = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5190t0(booleanValue16);
                return C0900B.f3255a;
            default:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "p0");
                ((C1616k0) this.f22094n).m3549a(str8);
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7200F0(int i8) {
        super(1, 0, C2880c2.class, C2880c2.f10210a, "setAutoplay", "setAutoplay(Z)V");
        this.f28994u = i8;
        switch (i8) {
            case 11:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setAutoSkipIntroOutro", "setAutoSkipIntroOutro(Z)V");
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setAutoSkipFiller", "setAutoSkipFiller(Z)V");
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7200F0(InterfaceC7686i0 interfaceC7686i0) {
        super(1, 0, InterfaceC7686i0.class, interfaceC7686i0, "invoke", "invoke(Ljava/lang/Throwable;)V");
        this.f28994u = 6;
    }
}
