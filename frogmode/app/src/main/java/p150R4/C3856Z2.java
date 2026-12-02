package p150R4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;
import p009B0.C0283N;
import p017C.InterfaceC0425y;
import p026D.C0513u;
import p041E6.C0900B;
import p044F0.C1012Z;
import p070I0.C1660z;
import p093K6.C2715b;
import p109M4.C3057n0;
import p159S4.C4108S;
import p159S4.C4158j0;
import p174U3.AbstractC4759u;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p273f5.C7264h0;
import p273f5.C7292q1;
import p273f5.C7295r1;
import p293h7.AbstractC7635F;
import p300i5.AbstractC8197p6;
import p300i5.AbstractC8276x5;
import p320k5.C9132P2;
import p329l5.C9832b0;
import p340m7.C10207e;
import p342n0.C10257p;
import p433y0.C12056c;
import p433y0.InterfaceC12055b;

/* renamed from: R4.Z2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3856Z2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14025m = 2;

    /* renamed from: n */
    public final /* synthetic */ boolean f14026n;

    /* renamed from: o */
    public final /* synthetic */ Object f14027o;

    /* renamed from: p */
    public final /* synthetic */ Object f14028p;

    /* renamed from: q */
    public final /* synthetic */ Object f14029q;

    /* renamed from: r */
    public final /* synthetic */ Object f14030r;

    public /* synthetic */ C3856Z2(C0283N c0283n, boolean z8, InterfaceC12055b interfaceC12055b, C5130d0 c5130d0, C5136g0 c5136g0, C10257p c10257p) {
        this.f14026n = z8;
        this.f14028p = interfaceC12055b;
        this.f14027o = c5130d0;
        this.f14030r = c5136g0;
        this.f14029q = c10257p;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2 = null;
        boolean z8 = this.f14026n;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f14028p;
        Object obj4 = this.f14030r;
        Object obj5 = this.f14027o;
        Object obj6 = this.f14029q;
        switch (this.f14025m) {
            case 0:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C2715b c2715b = new C2715b(8);
                ArrayList arrayList = (ArrayList) obj3;
                int size = arrayList.size();
                C0513u c0513u = new C0513u(c2715b, 14, arrayList);
                C1012Z c1012z = new C1012Z(3, arrayList, false);
                boolean z9 = this.f14026n;
                C10257p c10257p = (C10257p) obj6;
                interfaceC0425y.mo988c(size, c0513u, c1012z, new C6928a(new C3896h3(arrayList, z9, c10257p, (InterfaceC5042c) obj5), true, -1091073711));
                AbstractC0203L.m501b(interfaceC0425y, "new-list", new C6928a(new C3947s(z9, arrayList, c10257p, (InterfaceC5040a) obj4, 1), true, -1163056830), 2);
                break;
            case 1:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyColumn");
                List list = (List) obj3;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj4;
                interfaceC0425y2.mo988c(list.size(), new C5000n1(new C7264h0(16), 23, list), new C4108S(29, list, false), new C6928a(new C7292q1(list, z8, interfaceC5122Z), true, -632812321));
                List list2 = (List) obj6;
                interfaceC0425y2.mo988c(list2.size(), new C5000n1(new C7264h0(17), 24, list2), new C7295r1(0, list2, false), new C6928a(new C4158j0(list2, (InterfaceC5042c) obj5, (Object) interfaceC5122Z, 4), true, -632812321));
                break;
            case 2:
                C10257p c10257p2 = (C10257p) obj6;
                List list3 = AbstractC8276x5.f35673a;
                AbstractC5147m.m8423B((C5130d0) obj5, 1);
                C5136g0 c5136g0 = (C5136g0) obj4;
                if (!((Boolean) c5136g0.getValue()).booleanValue()) {
                    float f8 = AbstractC8197p6.f35031a;
                    if (!z8) {
                        C1660z c1660z = ((C12056c) ((InterfaceC12055b) obj3)).f50849a.f5684o;
                        obj2 = Boolean.valueOf(c1660z.isInTouchMode() ? c1660z.requestFocusFromTouch() : true);
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    if (obj2 == null) {
                        obj2 = "screen-reader";
                    }
                    c3057n0.m5415e("PlayerSurface TV controls opened pointer keyboardMode=" + obj2);
                    c5136g0.setValue(Boolean.TRUE);
                    break;
                } else {
                    C3057n0.f11008a.m5415e("PlayerSurface TV controls closed pointer");
                    c5136g0.setValue(Boolean.FALSE);
                    try {
                        c10257p2.m16366b();
                        break;
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                        break;
                    }
                }
            default:
                ((Integer) obj).getClass();
                if (!z8) {
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj6;
                    if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                        interfaceC5122Z2.setValue(Boolean.TRUE);
                        AbstractC7635F.m13243x((C10207e) obj3, null, null, new C9832b0(null, (Context) obj4, (C9132P2) obj5), 3);
                        break;
                    }
                }
                break;
        }
        return c0900b;
        return c0900b;
    }

    public /* synthetic */ C3856Z2(ArrayList arrayList, boolean z8, C10257p c10257p, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f14028p = arrayList;
        this.f14026n = z8;
        this.f14029q = c10257p;
        this.f14027o = interfaceC5042c;
        this.f14030r = interfaceC5040a;
    }

    public /* synthetic */ C3856Z2(List list, List list2, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5042c interfaceC5042c) {
        this.f14028p = list;
        this.f14029q = list2;
        this.f14026n = z8;
        this.f14030r = interfaceC5122Z;
        this.f14027o = interfaceC5042c;
    }

    public /* synthetic */ C3856Z2(boolean z8, C10207e c10207e, InterfaceC5122Z interfaceC5122Z, C9132P2 c9132p2, Context context) {
        this.f14026n = z8;
        this.f14028p = c10207e;
        this.f14029q = interfaceC5122Z;
        this.f14027o = c9132p2;
        this.f14030r = context;
    }
}
