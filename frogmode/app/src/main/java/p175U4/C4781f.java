package p175U4;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5927D0;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;
import p396t3.C11122w;

/* renamed from: U4.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4781f implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f18950m;

    /* renamed from: n */
    public final /* synthetic */ String f18951n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f18952o;

    public /* synthetic */ C4781f(InterfaceC5122Z interfaceC5122Z, String str, int i8) {
        this.f18950m = i8;
        this.f18952o = interfaceC5122Z;
        this.f18951n = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        String str = this.f18951n;
        InterfaceC5122Z interfaceC5122Z = this.f18952o;
        switch (this.f18950m) {
            case 0:
                interfaceC5122Z.setValue(str);
                break;
            case 1:
                int i8 = AbstractC5343e2.f21676c;
                if (AbstractC5444k.m9023c((String) interfaceC5122Z.getValue(), str)) {
                    str = null;
                }
                interfaceC5122Z.setValue(str);
                break;
            case 2:
                List list = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(AbstractC5927D0.m9809P((String) interfaceC5122Z.getValue(), str));
                break;
            case 3:
                interfaceC5122Z.setValue(str);
                break;
            case 4:
                Set set = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                AbstractC8276x5.m13832g0(str, false);
                break;
            case 5:
                Set set2 = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                AbstractC8276x5.m13832g0(str, true);
                break;
            case 6:
                C11122w c11122w = (C11122w) interfaceC5122Z.getValue();
                if (c11122w != null && AbstractC6577C.m11717e(str, c11122w)) {
                    long mo5670L0 = c11122w.mo5670L0() - 15000;
                    c11122w.mo5720l(mo5670L0 >= 0 ? mo5670L0 : 0L);
                    break;
                }
                break;
            default:
                C11122w c11122w2 = (C11122w) interfaceC5122Z.getValue();
                if (c11122w2 != null && AbstractC6577C.m11717e(str, c11122w2) && c11122w2.mo5731q0() > 0) {
                    long mo5670L02 = c11122w2.mo5670L0() + 30000;
                    long mo5731q0 = c11122w2.mo5731q0();
                    if (mo5670L02 > mo5731q0) {
                        mo5670L02 = mo5731q0;
                    }
                    c11122w2.mo5720l(mo5670L02);
                    break;
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C4781f(String str, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f18950m = i8;
        this.f18951n = str;
        this.f18952o = interfaceC5122Z;
    }
}
