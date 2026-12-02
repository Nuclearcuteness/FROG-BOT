package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.Z5 */
/* loaded from: classes3.dex */
public final class C8037Z5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33806q;

    /* renamed from: r */
    public final /* synthetic */ boolean f33807r;

    /* renamed from: s */
    public final /* synthetic */ long[] f33808s;

    /* renamed from: t */
    public final /* synthetic */ boolean f33809t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f33810u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8037Z5(boolean z8, long[] jArr, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33807r = z8;
        this.f33808s = jArr;
        this.f33809t = z9;
        this.f33810u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8037Z5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8037Z5(this.f33807r, this.f33808s, this.f33809t, this.f33810u, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0041 -> B:5:0x0044). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33806q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f33810u;
        long[] jArr = this.f33808s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f33807r) {
                jArr[0] = 10000;
                interfaceC5122Z.setValue(Boolean.TRUE);
                return c0900b;
            }
            if (this.f33809t) {
            }
            if (jArr[0] <= 0) {
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        jArr[0] = jArr[0] - 250;
        if (this.f33809t || jArr[0] <= 0) {
            if (jArr[0] <= 0) {
                interfaceC5122Z.setValue(Boolean.FALSE);
            }
            return c0900b;
        }
        this.f33806q = 1;
        if (AbstractC7635F.m13231l(250L, this) == enumC2975a) {
            return enumC2975a;
        }
        jArr[0] = jArr[0] - 250;
        if (this.f33809t) {
        }
        if (jArr[0] <= 0) {
        }
        return c0900b;
    }
}
