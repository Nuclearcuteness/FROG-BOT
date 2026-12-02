package p175U4;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.EnumC5375m2;
import p228a5.AbstractC5927D0;
import p228a5.AbstractC5944M;
import p359p0.C10505M;
import p442z0.AbstractC12295c;

/* renamed from: U4.F */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4770F implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f18882m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f18883n;

    public /* synthetic */ C4770F(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f18882m = i8;
        this.f18883n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f18883n;
        switch (this.f18882m) {
            case 0:
                float f8 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 1:
                float f9 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 2:
                interfaceC5122Z.setValue(null);
                break;
            case 3:
                interfaceC5122Z.setValue(null);
                break;
            case 4:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 5:
                C10505M c10505m = AbstractC4912E0.f19679a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 6:
                interfaceC5122Z.setValue(null);
                break;
            case 7:
                interfaceC5122Z.setValue(null);
                break;
            case 8:
                interfaceC5122Z.setValue(null);
                break;
            case 9:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 10:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 11:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z.setValue(null);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                int i8 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 16:
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(null);
                break;
            case 17:
                EnumC5375m2 enumC5375m2 = EnumC5375m2.f21816r;
                int i10 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(enumC5375m2);
                break;
            case 18:
                EnumC5375m2 enumC5375m22 = EnumC5375m2.f21812n;
                int i11 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(enumC5375m22);
                break;
            case 19:
                EnumC5375m2 enumC5375m23 = EnumC5375m2.f21817s;
                int i12 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(enumC5375m23);
                break;
            case 20:
                int i13 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 21:
                int i14 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(null);
                break;
            case 22:
                AbstractC5944M.m9843d(interfaceC5122Z, false);
                break;
            case 23:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 24:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 25:
                interfaceC5122Z.setValue(null);
                break;
            case 26:
                interfaceC5122Z.setValue(null);
                break;
            case 27:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 28:
                interfaceC5122Z.setValue(null);
                break;
            default:
                AbstractC5927D0.m9831u(interfaceC5122Z, false);
                break;
        }
        return c0900b;
    }
}
