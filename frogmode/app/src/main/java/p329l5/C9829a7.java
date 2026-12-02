package p329l5;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import p041E6.C0900B;
import p070I0.C1603g;
import p070I0.C1628o0;
import p070I0.InterfaceC1600f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: l5.a7 */
/* loaded from: classes3.dex */
public final class C9829a7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41749q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC1600f f41750r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41751s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9829a7(InterfaceC1600f interfaceC1600f, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41750r = interfaceC1600f;
        this.f41751s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9829a7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9829a7(this.f41750r, this.f41751s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if (r8.isTouchExplorationEnabled() != false) goto L20;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41749q;
        InterfaceC5122Z interfaceC5122Z = this.f41751s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                long j8 = 6000;
                InterfaceC1600f interfaceC1600f = this.f41750r;
                if (interfaceC1600f != null) {
                    int i9 = Build.VERSION.SDK_INT;
                    AccessibilityManager accessibilityManager = ((C1603g) interfaceC1600f).f5633a;
                    if (i9 >= 29) {
                        int m3554a = C1628o0.f5690a.m3554a(accessibilityManager, (int) 6000, 5);
                        if (m3554a != Integer.MAX_VALUE) {
                            j8 = m3554a;
                        }
                        j8 = Long.MAX_VALUE;
                    }
                }
                this.f41749q = 1;
                if (AbstractC7635F.m13231l(j8, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
