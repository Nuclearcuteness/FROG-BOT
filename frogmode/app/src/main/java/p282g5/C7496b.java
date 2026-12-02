package p282g5;

import android.content.Context;
import android.view.View;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2869a;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5115V0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p359p0.C10532h;

/* renamed from: g5.b */
/* loaded from: classes3.dex */
public final class C7496b extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f30918q;

    /* renamed from: r */
    public int f30919r;

    /* renamed from: s */
    public final /* synthetic */ String f30920s;

    /* renamed from: t */
    public final /* synthetic */ View f30921t;

    /* renamed from: u */
    public final /* synthetic */ Context f30922u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f30923v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f30924w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f30925x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7496b(String str, View view, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30920s = str;
        this.f30921t = view;
        this.f30922u = context;
        this.f30923v = interfaceC5122Z;
        this.f30924w = interfaceC5122Z2;
        this.f30925x = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7496b) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f30924w;
        InterfaceC5122Z interfaceC5122Z2 = this.f30925x;
        return new C7496b(this.f30920s, this.f30921t, this.f30922u, this.f30923v, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
    
        if (r0 == r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a9, code lost:
    
        if (p302i7.AbstractC8384f.m14014c(r15) != r7) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0043, code lost:
    
        if (p302i7.AbstractC8384f.m14014c(r15) == r7) goto L35;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a9 -> B:16:0x00ac). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long m6332g;
        Object m13018g;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30919r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f30923v;
        View view = this.f30921t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f30920s == null) {
                C5115V0 c5115v0 = AbstractC7501g.f30946a;
                interfaceC5122Z.setValue(null);
                return c0900b;
            }
            this.f30919r = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5122Z = this.f30918q;
                    AbstractC4759u.m7881Y(obj);
                    m13018g = obj;
                    C10532h c10532h = (C10532h) m13018g;
                    C7495a c7495a = c10532h != null ? new C7495a(c10532h) : null;
                    C5115V0 c5115v02 = AbstractC7501g.f30946a;
                    interfaceC5122Z.setValue(c7495a);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                m6332g = AbstractC3487a.m6332g(view.getRootView().getWidth(), view.getRootView().getHeight());
                if (((int) (m6332g >> 32)) > 0 || ((int) (4294967295L & m6332g)) <= 0) {
                    this.f30919r = 2;
                } else {
                    C5115V0 c5115v03 = AbstractC7501g.f30946a;
                    float f8 = ((EnumC2869a) this.f30924w.getValue()).f10050p;
                    boolean booleanValue = ((Boolean) this.f30925x.getValue()).booleanValue();
                    this.f30918q = interfaceC5122Z;
                    this.f30919r = 3;
                    m13018g = AbstractC7501g.m13018g(this.f30922u, this.f30920s, m6332g, f8, booleanValue, this);
                }
                return enumC2975a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        m6332g = AbstractC3487a.m6332g(view.getRootView().getWidth(), view.getRootView().getHeight());
        if (((int) (m6332g >> 32)) > 0) {
        }
        this.f30919r = 2;
    }
}
