package p300i5;

import android.hardware.SensorManager;
import androidx.lifecycle.InterfaceC6230w;
import java.util.List;
import p109M4.C3057n0;
import p172U1.C4662M;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5087H;
import p188W.InterfaceC5122Z;
import p276g.C7332c;
import p329l5.C9603B5;
import p396t3.C11122w;

/* renamed from: i5.e5 */
/* loaded from: classes3.dex */
public final class C8086e5 implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f34199a;

    /* renamed from: b */
    public final /* synthetic */ Object f34200b;

    /* renamed from: c */
    public final /* synthetic */ Object f34201c;

    /* renamed from: d */
    public final /* synthetic */ Object f34202d;

    /* renamed from: e */
    public final /* synthetic */ Object f34203e;

    public /* synthetic */ C8086e5(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f34199a = i8;
        this.f34200b = obj;
        this.f34201c = obj2;
        this.f34202d = obj3;
        this.f34203e = obj4;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        String str;
        Object obj = this.f34203e;
        Object obj2 = this.f34202d;
        Object obj3 = this.f34201c;
        Object obj4 = this.f34200b;
        switch (this.f34199a) {
            case 0:
                C11122w c11122w = (C11122w) obj4;
                C4662M mo5676O0 = c11122w.mo5676O0();
                if (mo5676O0 != null && (str = mo5676O0.f18120a) != null) {
                    long mo5670L0 = c11122w.mo5670L0();
                    if (mo5670L0 < 0) {
                        mo5670L0 = 0;
                    }
                    long mo5731q0 = c11122w.mo5731q0();
                    long j8 = mo5731q0 >= 0 ? mo5731q0 : 0L;
                    List list = AbstractC8276x5.f35673a;
                    InterfaceC5045f interfaceC5045f = (InterfaceC5045f) ((InterfaceC5122Z) obj2).getValue();
                    if (interfaceC5045f != null) {
                        interfaceC5045f.mo360e(str, Long.valueOf(mo5670L0), Long.valueOf(j8));
                    }
                    InterfaceC5045f interfaceC5045f2 = (InterfaceC5045f) ((InterfaceC5122Z) obj).getValue();
                    if (interfaceC5045f2 != null) {
                        interfaceC5045f2.mo360e(str, Long.valueOf(mo5670L0), Long.valueOf(j8));
                    }
                }
                c11122w.mo5738u((C8027Y4) obj3);
                C3057n0.f11008a.m5415e("PlayerSurface listener removed");
                break;
            default:
                ((InterfaceC6230w) obj4).mo3697h().mo5286e((C7332c) obj3);
                ((SensorManager) obj2).unregisterListener((C9603B5) obj);
                break;
        }
    }
}
