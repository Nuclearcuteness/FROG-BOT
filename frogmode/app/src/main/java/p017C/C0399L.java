package p017C;

import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.List;
import org.chromium.net.UrlRequest;
import p035E.C0649F;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p061H.C1344d;
import p062H0.AbstractC1382g;
import p062H0.C1388j;
import p070I0.C1592c0;
import p078J.C1821N0;
import p078J.C1860h0;
import p095L.C2743C;
import p095L.C2770w;
import p132P3.C3494b;
import p137Q0.C3625f;
import p154S.C4008a;
import p162T.C4312V2;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p224a1.C5865b;
import p235b1.InterfaceC6311m;
import p244c1.C6454i;
import p244c1.C6455j;
import p244c1.InterfaceC6447b;
import p251d.AbstractActivityC6803m;
import p251d.C6786J;
import p278g1.C7392s;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p338m5.C10158a;
import p342n0.C10263v;
import p350o0.C10333c;
import p350o0.C10336f;
import p407v.AbstractC11365d;
import p407v.C11383m;
import p424x.C11878i;
import p424x.C11881l;
import p432y.EnumC11999d0;
import p442z0.AbstractC12295c;

/* renamed from: C.L */
/* loaded from: classes3.dex */
public final class C0399L extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f1365n;

    /* renamed from: o */
    public final /* synthetic */ Object f1366o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0399L(int i8, Object obj) {
        super(0);
        this.f1365n = i8;
        this.f1366o = obj;
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        InterfaceC5040a interfaceC5040a;
        InterfaceC1041r parentLayoutCoordinates;
        switch (this.f1365n) {
            case 0:
                return new C0396I(0, 0, (C0401a) this.f1366o);
            case 1:
                C0649F c0649f = ((C6080a) this.f1366o).f24432j;
                if (c0649f != null) {
                    AbstractC1382g.m3009j(c0649f);
                }
                return C0900B.f3255a;
            case 2:
                ((C1344d) this.f1366o).f4631U.mo350c(Boolean.valueOf(!r0.f4630T));
                return C0900B.f3255a;
            case 3:
                AbstractC7635F.m13228i(((C1592c0) this.f1366o).f5618o, null);
                return C0900B.f3255a;
            case 4:
                return (C3625f) this.f1366o;
            case 5:
                ((C11881l) this.f1366o).f50217a.setValue(C11878i.f50215a);
                return C0900B.f3255a;
            case 6:
                return ((C1860h0) this.f1366o).m3921d();
            case 7:
                return new C1821N0((EnumC11999d0) this.f1366o, 0.0f);
            case 8:
                return new C6454i(((C6455j) this.f1366o).m11113b());
            case 9:
                Object systemService = ((View) ((C2770w) this.f1366o).f9798n).getContext().getSystemService("input_method");
                AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 10:
                return new BaseInputConnection(((C2743C) this.f1366o).f9729a, false);
            case 11:
                return new C10333c(((C10333c) ((C11383m) this.f1366o).f48299n.getValue()).f44133a);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((C4008a) this.f1366o).f14728v.setValue(Boolean.valueOf(!((Boolean) r0.f14728v.getValue()).booleanValue()));
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return Float.valueOf(((InterfaceC6447b) this.f1366o).mo627y(125));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C4312V2 c4312v2 = (C4312V2) this.f1366o;
                if (!((Boolean) c4312v2.f16361w.getValue()).booleanValue() && (interfaceC5040a = c4312v2.f16352n) != null) {
                    interfaceC5040a.mo15a();
                }
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                ((AbstractC5445l) this.f1366o).mo15a();
                return C0900B.f3255a;
            case 16:
                C5865b c5865b = (C5865b) this.f1366o;
                if (((C10336f) c5865b.f23109c.getValue()).f44147a != 9205357640488583168L) {
                    C5136g0 c5136g0 = c5865b.f23109c;
                    if (!C10336f.m16556f(((C10336f) c5136g0.getValue()).f44147a)) {
                        return c5865b.f23107a.mo16870b(((C10336f) c5136g0.getValue()).f44147a);
                    }
                }
                return null;
            case 17:
                return Float.valueOf(((InterfaceC6311m) this.f1366o).mo10871a());
            case 18:
                ((AbstractActivityC6803m) this.f1366o).reportFullyDrawn();
                return C0900B.f3255a;
            case 19:
                ((C6786J) this.f1366o).m12113c();
                return C0900B.f3255a;
            case 20:
                C7392s c7392s = (C7392s) this.f1366o;
                parentLayoutCoordinates = c7392s.getParentLayoutCoordinates();
                if (parentLayoutCoordinates == null || !parentLayoutCoordinates.mo2095u()) {
                    parentLayoutCoordinates = null;
                }
                return Boolean.valueOf((parentLayoutCoordinates == null || c7392s.m19801getPopupContentSizebOM6tXw() == null) ? false : true);
            case 21:
                return ((C1388j) this.f1366o).mo15a();
            case 22:
                return new C3494b(2, (C10158a) this.f1366o);
            case 23:
                return Integer.valueOf(((C10263v) this.f1366o).f43735C);
            case 24:
                return Float.valueOf(AbstractC11365d.m18583n(((InterfaceC7631D) this.f1366o).mo3532l()));
            default:
                return (List) this.f1366o;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0399L(InterfaceC5040a interfaceC5040a) {
        super(0);
        this.f1365n = 15;
        this.f1366o = (AbstractC5445l) interfaceC5040a;
    }
}
