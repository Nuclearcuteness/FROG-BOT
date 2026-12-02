package p125O4;

import android.content.Context;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p236b2.C6319e;
import p293h7.InterfaceC7631D;
import p361p2.AbstractC10575p;
import p361p2.C10571l;

/* renamed from: O4.n3 */
/* loaded from: classes3.dex */
public final class C3422n3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C3392h3 f12370q;

    /* renamed from: r */
    public C10571l f12371r;

    /* renamed from: s */
    public int f12372s;

    /* renamed from: t */
    public final /* synthetic */ String f12373t;

    /* renamed from: u */
    public final /* synthetic */ Map f12374u;

    /* renamed from: v */
    public final /* synthetic */ Context f12375v;

    /* renamed from: w */
    public final /* synthetic */ long f12376w;

    /* renamed from: x */
    public final /* synthetic */ C6319e f12377x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3422n3(String str, Map map, Context context, long j8, C6319e c6319e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12373t = str;
        this.f12374u = map;
        this.f12375v = context;
        this.f12376w = j8;
        this.f12377x = c6319e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3422n3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3422n3(this.f12373t, this.f12374u, this.f12375v, this.f12376w, this.f12377x, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008c A[RETURN] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m6230d;
        C3392h3 c3392h3;
        C10571l c10571l;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12372s;
        C0900B c0900b = C0900B.f3255a;
        try {
        } catch (IOException unused) {
        } catch (CancellationException e3) {
            throw e3;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3437q3 c3437q3 = C3437q3.f12417a;
            String str = this.f12373t;
            Map map = this.f12374u;
            this.f12372s = 1;
            m6230d = C3437q3.m6230d(str, map, this);
            if (m6230d == enumC2975a) {
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                c10571l = this.f12371r;
                c3392h3 = this.f12370q;
                AbstractC4759u.m7881Y(obj);
                C3437q3 c3437q32 = C3437q3.f12417a;
                C10571l c10571l2 = c10571l;
                C3392h3 c3392h32 = c3392h3;
                long j8 = this.f12376w;
                C6319e c6319e = this.f12377x;
                this.f12370q = null;
                this.f12371r = null;
                this.f12372s = 3;
                return C3437q3.m6228b(c3392h32, c10571l2, j8, c6319e, 262144L, this) != enumC2975a ? enumC2975a : c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            m6230d = obj;
        }
        C3392h3 c3392h33 = (C3392h3) m6230d;
        if (c3392h33 != null) {
            AbstractC10575p abstractC10575p = c3392h33.f12259d;
            C10571l c10571l3 = abstractC10575p instanceof C10571l ? (C10571l) abstractC10575p : null;
            if (c10571l3 != null && c10571l3.f44836o && !c10571l3.f44839r.isEmpty()) {
                C3437q3 c3437q33 = C3437q3.f12417a;
                Context context = this.f12375v;
                this.f12370q = c3392h33;
                this.f12371r = c10571l3;
                this.f12372s = 2;
                if (C3437q3.m6231e(context, c3392h33, this) != enumC2975a) {
                    c3392h3 = c3392h33;
                    c10571l = c10571l3;
                    C3437q3 c3437q322 = C3437q3.f12417a;
                    C10571l c10571l22 = c10571l;
                    C3392h3 c3392h322 = c3392h3;
                    long j82 = this.f12376w;
                    C6319e c6319e2 = this.f12377x;
                    this.f12370q = null;
                    this.f12371r = null;
                    this.f12372s = 3;
                    if (C3437q3.m6228b(c3392h322, c10571l22, j82, c6319e2, 262144L, this) != enumC2975a) {
                    }
                }
            }
        }
    }
}
