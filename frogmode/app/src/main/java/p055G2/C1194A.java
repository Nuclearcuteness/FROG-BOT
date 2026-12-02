package p055G2;

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.InterfaceC4645B0;
import p172U1.InterfaceC4651E0;
import p172U1.InterfaceC4653F0;
import p172U1.InterfaceC4655G0;
import p270f2.C7113Z;
import p270f2.C7154x;

/* renamed from: G2.A */
/* loaded from: classes3.dex */
public final class C1194A implements InterfaceC4651E0 {

    /* renamed from: a */
    public final /* synthetic */ int f4076a;

    /* renamed from: b */
    public final InterfaceC4645B0 f4077b;

    public C1194A(C7154x c7154x) {
        this.f4076a = 1;
        this.f4077b = c7154x;
    }

    @Override // p172U1.InterfaceC4651E0
    /* renamed from: a */
    public final InterfaceC4655G0 mo2431a(Context context, C4689h c4689h, C4693j c4693j, InterfaceC4653F0 interfaceC4653F0, Executor executor, long j8, boolean z8) {
        InterfaceC4645B0 interfaceC4645B0 = this.f4077b;
        switch (this.f4076a) {
            case 0:
                try {
                    return ((InterfaceC4651E0) SingleInputVideoGraph$Factory.class.getConstructor(InterfaceC4645B0.class).newInstance((C1241z) interfaceC4645B0)).mo2431a(context, c4689h, c4693j, interfaceC4653F0, executor, j8, z8);
                } catch (Exception e3) {
                    throw new IllegalStateException(e3);
                }
            default:
                return new C7113Z(context, (C7154x) interfaceC4645B0, c4689h, c4693j, interfaceC4653F0, executor, z8);
        }
    }

    public C1194A() {
        this.f4076a = 0;
        this.f4077b = new C1241z();
    }
}
